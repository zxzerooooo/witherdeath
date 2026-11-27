function witherdeath:remove_anchor
tag @s remove wd.dead
tag @s remove wd.anchored
scoreboard players set @s wd.timer 0
gamemode survival @s
title @s actionbar {"text":"Ты снова в игре","color":"green"}
