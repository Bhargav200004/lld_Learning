from abc import ABC, abstractmethod

class Shape(ABC):
    @abstractmethod
    def area(self):
        pass

    @abstractmethod
    def perimeter(self):
        pass


# Concrete Classes
class Rectangle(Shape):
    def __init__(self, width, height):
        self.width = width
        self.height = height

    def area(self):
        return self.width * self.height

    def perimeter(self):
        return 2 * (self.width + self.height)


class Circle(Shape):
    def __init__(self, radius: int):
        self.radius = radius

    def area(self):
        return 3.14 * self.radius * 2

    def perimeter(self):
        pass


rect1 = Rectangle(5,10)
print(f"Area of rectangle: {rect1.area()}")
print(f"Perimeter of rectangle: {rect1.perimeter()}")

circle1 = Circle(5)
print(f"Area of rectangle: {circle1.area()}")
print(f"Perimeter of rectangle: {circle1.perimeter()}")