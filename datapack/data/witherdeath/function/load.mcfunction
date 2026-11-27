# Wither Death — инициализация
scoreboard objectives add wd.deaths deathCount
scoreboard objectives add wd.timer dummy
scoreboard objectives add wd.id dummy
execute unless score #next wd.id matches 1.. run scoreboard players set #next wd.id 1
# Длительность наказания в тиках (20 тиков = 1 секунда). 12000 = 10 минут.
execute unless score #duration wd.timer matches 1.. run scoreboard players set #duration wd.timer 12000
