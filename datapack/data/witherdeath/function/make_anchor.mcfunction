execute at @s run summon minecraft:marker ~ ~ ~ {Tags:["wd.anchor","wd.new"]}
scoreboard players operation @e[type=marker,tag=wd.new] wd.id = @s wd.id
tag @e[type=marker,tag=wd.new] remove wd.new
