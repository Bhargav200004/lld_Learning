// Abstraction Example - Abstract classes in Java

abstract class Shape {
    abstract double area();

    abstract double perimeter();
}

// Concrete Classes
class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }

    @Override
    double perimeter() {
        return 2 * (width + height);
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;
    }

    @Override
    double perimeter() {
        return 2 * 3.14 * radius;
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle(5, 10);
        System.out.println("Area of rectangle: " + rect1.area());
        System.out.println("Perimeter of rectangle: " + rect1.perimeter());

        Circle circle1 = new Circle(5);
        System.out.println("Area of circle: " + circle1.area());
        System.out.println("Perimeter of circle: " + circle1.perimeter());
    }
}
