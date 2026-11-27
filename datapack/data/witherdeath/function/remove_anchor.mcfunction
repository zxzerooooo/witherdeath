scoreboard players operation #cur wd.id = @s wd.id
execute as @e[type=marker,tag=wd.anchor] if score @s wd.id = #cur wd.id run kill @s
