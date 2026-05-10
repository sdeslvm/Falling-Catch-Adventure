#!/usr/bin/env python3
from PIL import Image, ImageDraw
import math

# icon_lives - сердце (50x50)
img = Image.new('RGBA', (50, 50), (0, 0, 0, 0))
draw = ImageDraw.Draw(img)

# Рисуем сердце
# Два круга сверху + треугольник снизу
center_x, center_y = 25, 25

# Левый круг сердца
left_circle_x, left_circle_y = 17, 17
radius = 8
draw.ellipse([left_circle_x - radius, left_circle_y - radius,
              left_circle_x + radius, left_circle_y + radius],
             fill=(255, 50, 50, 255), outline=(200, 0, 0, 255), width=2)

# Правый круг сердца
right_circle_x, right_circle_y = 33, 17
draw.ellipse([right_circle_x - radius, right_circle_y - radius,
              right_circle_x + radius, right_circle_y + radius],
             fill=(255, 50, 50, 255), outline=(200, 0, 0, 255), width=2)

# Нижняя часть сердца (треугольник)
bottom_points = [
    (17, 17),    # левый верх
    (33, 17),    # правый верх
    (25, 38)     # нижняя точка
]
draw.polygon(bottom_points, fill=(255, 50, 50, 255), outline=(200, 0, 0, 255))

# Блик света на сердце (маленький белый круг)
draw.ellipse([20, 14, 26, 20], fill=(255, 150, 150, 200))

img.save('/Users/alex/LocalDoc/alexey/mini-games/catch-falling/app/src/main/res/drawable/icon_lives.png')
print("✓ icon_lives.png создан (красное сердце)")

print("Готово!")
