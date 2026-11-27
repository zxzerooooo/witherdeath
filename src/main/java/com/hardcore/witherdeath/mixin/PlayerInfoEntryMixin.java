package com.hardcore.witherdeath.mixin;

import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Каждому игроку, о котором сервер сообщает клиентам, ставим listed = false.
 * Игроки остаются видны в мире (со скинами), но в табе (списке игроков) их нет.
 */
@Mixin(ClientboundPlayerInfoUpdatePacket.Entry.class)
public class PlayerInfoEntryMixin {
	@ModifyVariable(
			method = "<init>(Ljava/util/UUID;Lcom/mojang/authlib/GameProfile;ZILnet/minecraft/world/level/GameType;Lnet/minecraft/network/chat/Component;ZILnet/minecraft/network/chat/RemoteChatSession$Data;)V",
			at = @At("HEAD"), argsOnly = true, ordinal = 0)
	private static boolean witherdeath$hideFromTab(boolean listed) {
		return false;
	}
}
