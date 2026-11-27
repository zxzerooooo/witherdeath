# Wither Death — данные для страницы на Modrinth

Всё для заполнения формы проекта на Modrinth. Каждый блок копируется в своё поле.

---

## 1. Поля формы

| Поле на Modrinth | Что вписать |
|---|---|
| **Project type** | Data Pack |
| **Name** | Wither Death |
| **URL (slug)** | `wither-death` |
| **Summary** | Each death plays the Wither's roar and locks the player in spectator at spawn for 10 minutes. |
| **Categories** | Game Mechanics, Utility |
| **Environment** | Server-side only (client: unsupported, server: required) |
| **License** | CC0-1.0 |
| **Icon** | `icon.png` (лежит рядом с этим файлом) |

## 2. Поля версии (кнопка «Create version»)

| Поле | Что вписать |
|---|---|
| **File** | `WitherDeath-datapack-1.0.0.zip` |
| **Version name** | Wither Death 1.0.0 |
| **Version number** | 1.0.0 |
| **Release channel** | Release |
| **Loaders** | Datapack |
| **Game versions** | 1.21.11 |
| **Changelog** | First release. |

---

## 3. Description (вставить целиком в поле «Description»)

Всё, что ниже этой линии, — текст описания.

---

# ☠ Wither Death

**Death is no longer a quick respawn.** Every time a player dies, everyone nearby hears the **Wither's spawn roar** — and the fallen player is locked in **spectator mode at spawn for 10 minutes**, unable to move.

Perfect for hardcore-lite servers, SMPs with friends, and anyone who wants death to *mean* something.

## ✦ Features

- 🔊 **Wither roar on death** — everyone within ~64 blocks hears it
- 👻 **10-minute spectator penalty** — the dead player respawns as a spectator
- 🧊 **Frozen at spawn** — they can look around, but cannot fly away or move
- 💀 **"YOU DIED" title** shown once on respawn
- ⏱ **Automatic release** — after 10 minutes the player is back in Survival
- 🖥 **Server-side only** — players don't need to install anything
- ⚙ **Works on any host** that supports data packs (Aternos, etc.)

## ✦ Installation

1. Download the `.zip`
2. Put it into `world/datapacks/` (or upload it via your host's data pack menu)
3. Run `/reload` or restart the server

## ✦ Commands (for operators)

| Command | What it does |
|---|---|
| `/function witherdeath:set_spawn` | Sets the spot where dead players are held (stand there and run it). Without it, they are held where they respawn. |
| `/execute as <player> run function witherdeath:release` | Releases a player early |
| `/scoreboard players set #duration wd.timer <ticks>` | Changes the penalty length (20 ticks = 1 second; default `12000` = 10 min) |

## ✦ Notes

- The timer only runs while the player is **online** — logging out does not skip the penalty.
- Keep the `set_spawn` point in the spawn chunks so it stays loaded.

---

## 🇷🇺 На русском

**Смерть больше не мелочь.** Когда игрок умирает, все вокруг слышат **рёв появления визера**, а сам игрок на **10 минут становится наблюдателем на спавне** и не может сдвинуться с места.

- 🔊 Звук визера при смерти (радиус ~64 блока)
- 👻 10 минут в режиме наблюдателя
- 🧊 Заморожен на спавне: может только смотреть по сторонам
- 💀 Один раз показывается надпись «ТЫ УМЕР»
- ⏱ Через 10 минут игрок автоматически возвращается в выживание
- 🖥 Работает только на сервере, игрокам ничего ставить не нужно

**Установка:** закинуть `.zip` в `world/datapacks/` и выполнить `/reload`.
