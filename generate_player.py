#!/usr/bin/env python3
from PIL import Image, ImageDraw

# Размеры: 100x150 (ширина x высота)
WIDTH, HEIGHT = 100, 150

# Создаем основное изображение персонажа
img = Image.new('RGBA', (WIDTH, HEIGHT), (0, 0, 0, 0))
draw = ImageDraw.Draw(img)

# Рисуем простого человечка (палочка фигурка)
# Тело
body_top = 40
body_bottom = 100
body_left = 30
body_right = 70

# Голова (круг)
head_radius = 12
head_x = 50
head_y = 25
draw.ellipse([head_x - head_radius, head_y - head_radius,
              head_x + head_radius, head_y + head_radius],
             fill=(255, 200, 100, 255), outline=(200, 150, 50, 255), width=2)

# Туловище
draw.rectangle([body_left, body_top, body_right, body_bottom],
               fill=(100, 150, 255, 255), outline=(50, 100, 200, 255), width=2)

# Руки
arm_y = body_top + 15
draw.line([(body_left, arm_y), (15, arm_y)], fill=(255, 200, 100, 255), width=3)  # левая рука
draw.line([(body_right, arm_y), (85, arm_y)], fill=(255, 200, 100, 255), width=3)  # правая рука

# Ноги
leg_x_left = body_left + 5
leg_x_right = body_right - 5
draw.line([(leg_x_left, body_bottom), (leg_x_left, HEIGHT)],
          fill=(255, 200, 100, 255), width=3)  # левая нога
draw.line([(leg_x_right, body_bottom), (leg_x_right, HEIGHT)],
          fill=(255, 200, 100, 255), width=3)  # правая нога

# Глаза
draw.ellipse([head_x - 8, head_y - 3, head_x - 3, head_y + 2],
             fill=(0, 0, 0, 255))  # левый глаз
draw.ellipse([head_x + 3, head_y - 3, head_x + 8, head_y + 2],
             fill=(0, 0, 0, 255))  # правый глаз

img.save('/Users/alex/LocalDoc/alexey/mini-games/catch-falling/app/src/main/res/drawable/player.png')
print("✓ player.png создан")

# Вариант слегка наклоненный влево (для движения влево)
img_left = Image.new('RGBA', (WIDTH, HEIGHT), (0, 0, 0, 0))
draw = ImageDraw.Draw(img_left)

# Смещение влево на 5 пикселей
offset_x = -8

# Голова
draw.ellipse([head_x - head_radius + offset_x, head_y - head_radius,
              head_x + head_radius + offset_x, head_y + head_radius],
             fill=(255, 200, 100, 255), outline=(200, 150, 50, 255), width=2)

# Туловище
draw.rectangle([body_left + offset_x, body_top, body_right + offset_x, body_bottom],
               fill=(100, 150, 255, 255), outline=(50, 100, 200, 255), width=2)

# Руки
draw.line([(body_left + offset_x, arm_y), (15 + offset_x, arm_y)], fill=(255, 200, 100, 255), width=3)
draw.line([(body_right + offset_x, arm_y), (85 + offset_x, arm_y)], fill=(255, 200, 100, 255), width=3)

# Ноги
draw.line([(leg_x_left + offset_x, body_bottom), (leg_x_left + offset_x, HEIGHT)],
          fill=(255, 200, 100, 255), width=3)
draw.line([(leg_x_right + offset_x, body_bottom), (leg_x_right + offset_x, HEIGHT)],
          fill=(255, 200, 100, 255), width=3)

# Глаза
draw.ellipse([head_x - 8 + offset_x, head_y - 3, head_x - 3 + offset_x, head_y + 2],
             fill=(0, 0, 0, 255))
draw.ellipse([head_x + 3 + offset_x, head_y - 3, head_x + 8 + offset_x, head_y + 2],
             fill=(0, 0, 0, 255))

img_left.save('/Users/alex/LocalDoc/alexey/mini-games/catch-falling/app/src/main/res/drawable/player_left.png')
print("✓ player_left.png создан")

# Вариант слегка наклоненный вправо (для движения вправо)
img_right = Image.new('RGBA', (WIDTH, HEIGHT), (0, 0, 0, 0))
draw = ImageDraw.Draw(img_right)

# Смещение вправо на 5 пикселей
offset_x = 8

# Голова
draw.ellipse([head_x - head_radius + offset_x, head_y - head_radius,
              head_x + head_radius + offset_x, head_y + head_radius],
             fill=(255, 200, 100, 255), outline=(200, 150, 50, 255), width=2)

# Туловище
draw.rectangle([body_left + offset_x, body_top, body_right + offset_x, body_bottom],
               fill=(100, 150, 255, 255), outline=(50, 100, 200, 255), width=2)

# Руки
draw.line([(body_left + offset_x, arm_y), (15 + offset_x, arm_y)], fill=(255, 200, 100, 255), width=3)
draw.line([(body_right + offset_x, arm_y), (85 + offset_x, arm_y)], fill=(255, 200, 100, 255), width=3)

# Ноги
draw.line([(leg_x_left + offset_x, body_bottom), (leg_x_left + offset_x, HEIGHT)],
          fill=(255, 200, 100, 255), width=3)
draw.line([(leg_x_right + offset_x, body_bottom), (leg_x_right + offset_x, HEIGHT)],
          fill=(255, 200, 100, 255), width=3)

# Глаза
draw.ellipse([head_x - 8 + offset_x, head_y - 3, head_x - 3 + offset_x, head_y + 2],
             fill=(0, 0, 0, 255))
draw.ellipse([head_x + 3 + offset_x, head_y - 3, head_x + 8 + offset_x, head_y + 2],
             fill=(0, 0, 0, 255))

img_right.save('/Users/alex/LocalDoc/alexey/mini-games/catch-falling/app/src/main/res/drawable/player_right.png')
print("✓ player_right.png создан")

print("\nВсе изображения персонажа созданы!")
