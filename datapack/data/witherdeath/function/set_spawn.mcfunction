# Админ: встань на нужное место и выполни /function witherdeath:set_spawn
kill @e[type=marker,tag=wd.spawn]
execute at @s run summon minecraft:marker ~ ~ ~ {Tags:["wd.spawn"]}
tellraw @s {"text":"[Wither Death] Точка для умерших установлена здесь.","color":"green"}
