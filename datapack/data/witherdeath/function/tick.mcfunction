# @a видит и мёртвых игроков (на экране смерти) — ловим момент смерти
execute as @a[scores={wd.deaths=1..}] at @s run function witherdeath:on_death
# Таймер идёт, пока игрок онлайн (в том числе на экране смерти)
scoreboard players remove @a[tag=wd.dead,scores={wd.timer=1..}] wd.timer 1
# @e видит только живых — обрабатываем уже возродившихся
execute as @e[type=player,tag=wd.dead] run function witherdeath:dead_tick
