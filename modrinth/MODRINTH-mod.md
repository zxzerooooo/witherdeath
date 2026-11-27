# Wither Death (Fabric mod): данные для страницы на Modrinth

Всё для заполнения формы проекта на Modrinth. Каждый блок копируется в своё поле.

---

## 1. Поля формы проекта

| Поле на Modrinth | Что вписать |
|---|---|
| **Project type** | Mod |
| **Name** | Wither Death |
| **URL (slug)** | `wither-death` (если занят датапаком — `wither-death-mod`) |
| **Summary** | Dying plays the Wither's roar for everyone nearby and bans the player (name + IP) for 10 minutes. Tab list hidden. |
| **Categories** | Game Mechanics, Management, Utility |
| **Environment** | Server-side only (client: unsupported, server: required) |
| **License** | CC0-1.0 |
| **Icon** | `icon.png` (лежит рядом с этим файлом) |

## 2. Поля версии (кнопка «Create version»)

| Поле | Что вписать |
|---|---|
| **File** | `witherdeath-1.0.0.jar` (из `E:\hardcore\build\libs\`) |
| **Version name** | Wither Death 1.0.0 |
| **Version number** | 1.0.0 |
| **Release channel** | Release |
| **Loaders** | Fabric |
| **Game versions** | 1.21.11 |
| **Dependencies** | Fabric API — *Required* |
| **Changelog** | First release. |

---

## 3. Description (вставить целиком в поле «Description»)

Всё, что ниже этой линии, — текст описания.

---

# ☠ Wither Death

**Every death is an event.** When a player dies, the **Wither's spawn roar** echoes for everyone nearby, and the player is **banned from the server for 10 minutes**, by name *and* by IP.

Built for hardcore-style SMPs where dying should actually hurt.

## ✦ Features

- 🔊 **Wither roar on death:** every player within ~64 blocks hears it
- ⛔ **10-minute ban:** the dead player is kicked 3 seconds after death (long enough to hear the roar) with the message *"Ты умер. Бан на 10 минут."*
- 🌐 **Name + IP ban:** switching accounts doesn't help, and neither does switching IPs
- ⏱ **Expires on its own:** no admin needed, the ban is lifted after 10 minutes
- 👁 **Hidden tab list:** nobody can see who is online by holding Tab. Players are still visible in the world, with skins and name tags
- 🖥 **Server-side only:** players join with a plain vanilla client

## ✦ Requirements

- Minecraft **1.21.11**
- **Fabric Loader** 0.20.1+
- **Fabric API**

## ✦ Installation

1. Put `witherdeath-1.0.0.jar` and **Fabric API** into the server's `mods/` folder
2. Start the server. There is no config to set up

## ✦ Admin commands (vanilla)

| Command | What it does |
|---|---|
| `/banlist` | See who is currently banned |
| `/pardon <name>` | Lift a name ban early |
| `/pardon-ip <ip>` | Lift an IP ban early |

To unban someone fully, run **both** `pardon` commands.

## ✦ Notes

- **Local IPs are never banned.** If players connect through a tunnel (playit.gg, ngrok…) or from the host machine, they may all share `127.0.0.1`. An IP ban would lock out everyone, so in that case only the name ban is applied.
- The ban only works on a **dedicated server**. In singleplayer or on a LAN host, the host can't ban themselves.
- The tab list may still show a thin empty frame: the Tab key itself is client-side and can't be disabled from the server.

---

## 🇷🇺 На русском

**Каждая смерть — событие.** Когда игрок умирает, все вокруг слышат **рёв появления визера**, а сам игрок получает **бан на 10 минут** по нику и по IP.

- 🔊 Звук визера при смерти (радиус ~64 блока)
- ⛔ Через 3 секунды после смерти игрока кикает с сообщением «Ты умер. Бан на 10 минут.»
- 🌐 Бан по нику и по IP: твинк или смена IP не помогут
- ⏱ Бан снимается сам через 10 минут
- 👁 Список игроков в табе скрыт, но в мире игроков видно
- 🖥 Мод ставится только на сервер, игрокам ничего не нужно

**Нужно:** Minecraft 1.21.11, Fabric Loader 0.20.1+, Fabric API.

**Установка:** положить `witherdeath-1.0.0.jar` и Fabric API в папку `mods/` на сервере.

**Снять бан раньше:** `/pardon <ник>` и `/pardon-ip <ip>`.
