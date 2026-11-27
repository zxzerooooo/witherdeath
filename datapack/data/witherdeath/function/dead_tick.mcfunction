# Время вышло — отпускаем
execute if score @s wd.timer matches ..0 run return run function witherdeath:release
# Первый тик после возрождения
execute unless entity @s[tag=wd.anchored] run function witherdeath:first_respawn
gamemode spectator @s[gamemode=!spectator]
function witherdeath:hold
