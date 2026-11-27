tag @s add wd.anchored
gamemode spectator @s
# Если админ задал точку через witherdeath:set_spawn — переносим туда
execute if entity @e[type=marker,tag=wd.spawn] run tp @s @e[type=marker,tag=wd.spawn,limit=1]
function witherdeath:make_anchor
title @s times 10 80 30
title @s subtitle {"text":"10 минут ты наблюдаешь со спавна","color":"gray"}
title @s title {"text":"ТЫ УМЕР","color":"dark_red","bold":true}
