# Каждый тик возвращаем игрока на его точку (повороты головы не трогаем)
tag @s add wd.cur
scoreboard players operation #cur wd.id = @s wd.id
execute as @e[type=marker,tag=wd.anchor] if score @s wd.id = #cur wd.id at @s run tp @a[tag=wd.cur,limit=1] ~ ~ ~
tag @s remove wd.cur
