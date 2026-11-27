scoreboard players set @s wd.deaths 0
# Звук появления визера; громкость 4 = слышно примерно в 64 блоках
playsound minecraft:entity.wither.spawn hostile @a ~ ~ ~ 4 1
execute unless score @s wd.id matches 1.. run function witherdeath:assign_id
function witherdeath:remove_anchor
scoreboard players operation @s wd.timer = #duration wd.timer
tag @s add wd.dead
tag @s remove wd.anchored
