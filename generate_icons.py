#!/usr/bin/env python3
from PIL import Image, ImageDraw

# icon_score - значок для счета (50x50)
img = Image.new('RGBA', (50, 50), (0, 0, 0, 0))
draw = ImageDraw.Draw(img)

# Нарисуем звезду (символ очков)
# Центр в (25, 25)
center_x, center_y = 25, 25
outer_radius = 20
inner_radius = 8

# Рисуем звезду (5 лучей)
points = []
for i in range(10):
    angle = i * 36 - 90  # начинаем с верхнего луча
    if i % 2 == 0:  # внешние точки
        r = outer_radius
    else:  # внутренние точки
        r = inner_radius

    import math
    x = center_x + r * math.cos(math.radians(angle))
    y = center_y + r * math.sin(math.radians(angle))
    points.append((x, y))

draw.polygon(points, fill=(255, 200, 0, 255), outline=(200, 150, 0, 255))
img.save('/Users/alex/LocalDoc/alexey/mini-games/catch-falling/app/src/main/res/drawable/icon_score.png')
print("✓ icon_score.png создан (звезда)")

# gold_coin - золотая монета, отличающаяся от обычной (60x60)
img = Image.new('RGBA', (60, 60), (0, 0, 0, 0))
draw = ImageDraw.Draw(img)

# Внешний круг (золото с блеском)
draw.ellipse([5, 5, 55, 55], fill=(255, 215, 0, 255), outline=(200, 150, 0, 255), width=3)

# Блик сверху (более светлый)
draw.ellipse([10, 10, 30, 30], fill=(255, 255, 100, 200))

# Внутренний темный круг для объема
draw.ellipse([15, 25, 45, 55], fill=(200, 150, 0, 150))

# Звезда в центре (маркер что это бонус)
center_x, center_y = 30, 30
outer_r = 8
inner_r = 3
points = []
for i in range(10):
    angle = i * 36 - 90
    if i % 2 == 0:
        r = outer_r
    else:
        r = inner_r

    import math
    x = center_x + r * math.cos(math.radians(angle))
    y = center_y + r * math.sin(math.radians(angle))
    points.append((x, y))

draw.polygon(points, fill=(255, 100, 0, 255), outline=(255, 150, 0, 255))

img.save('/Users/alex/LocalDoc/alexey/mini-games/catch-falling/app/src/main/res/drawable/gold_coin.png')
print("✓ gold_coin.png обновлена (золото со звездой)")

# coin - обычная монета (60x60)
img = Image.new('RGBA', (60, 60), (0, 0, 0, 0))
draw = ImageDraw.Draw(img)

# Внешний круг (серебро)
draw.ellipse([5, 5, 55, 55], fill=(200, 200, 200, 255), outline=(100, 100, 100, 255), width=3)

# Блик сверху
draw.ellipse([10, 10, 30, 30], fill=(255, 255, 255, 200))

# Внутренний круг для объема
draw.ellipse([15, 25, 45, 55], fill=(150, 150, 150, 150))

img.save('/Users/alex/LocalDoc/alexey/mini-games/catch-falling/app/src/main/res/drawable/coin.png')
print("✓ coin.png создана (серебристая монета)")

print("\nВсе картинки созданы!")
