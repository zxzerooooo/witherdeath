package com.hardcore.witherdeath;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.IpBanListEntry;
import net.minecraft.server.players.UserBanListEntry;

import java.net.InetAddress;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class WitherDeath implements ModInitializer {
	/** Длительность бана. */
	private static final long BAN_MILLIS = 10 * 60 * 1000L;
	/** Задержка перед киком (в тиках), чтобы игрок успел услышать звук и увидеть экран смерти. */
	private static final int KICK_DELAY_TICKS = 60;
	/** Громкость 4.0 = слышно в радиусе ~64 блоков. */
	private static final float SOUND_VOLUME = 4.0f;

	private static boolean isLocalAddress(String ip) {
		try {
			InetAddress a = InetAddress.getByName(ip);
			return a.isLoopbackAddress() || a.isAnyLocalAddress();
		} catch (Exception e) {
			return true;
		}
	}

	private final Map<UUID, Integer> pendingKicks = new ConcurrentHashMap<>();

	@Override
	public void onInitialize() {
		ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
			if (!(entity instanceof ServerPlayer player)) return;

			// Звук появления визера для всех рядом
			player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
					SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, SOUND_VOLUME, 1.0f);

			// Бан на 10 минут
			MinecraftServer server = player.level().getServer();
			Date now = new Date();
			Date expires = new Date(now.getTime() + BAN_MILLIS);
			String reason = "Ты умер. Бан на 10 минут.";
			// Бан по нику (на случай смены IP)
			server.getPlayerList().getBans().add(new UserBanListEntry(
					player.nameAndId(), now, "WitherDeath", expires, reason));
			// Бан по IP. Локальные адреса не баним: через туннель (playit.gg и т.п.)
			// или при игре с этого же ПК у всех игроков один адрес, и забанило бы всех.
			String ip = player.getIpAddress();
			if (!isLocalAddress(ip)) {
				server.getPlayerList().getIpBans().add(new IpBanListEntry(
						ip, now, "WitherDeath", expires, reason));
			}

			pendingKicks.put(player.getUUID(), KICK_DELAY_TICKS);
		});

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			Iterator<Map.Entry<UUID, Integer>> it = pendingKicks.entrySet().iterator();
			while (it.hasNext()) {
				Map.Entry<UUID, Integer> e = it.next();
				int left = e.getValue() - 1;
				if (left > 0) { e.setValue(left); continue; }
				it.remove();
				ServerPlayer p = server.getPlayerList().getPlayer(e.getKey());
				if (p != null) {
					p.connection.disconnect(Component.literal("Ты умер. Бан на 10 минут."));
				}
			}
		});
	}
}
