import java.applet.Applet;
import java.awt.Graphics;

// Base class Shape with a virtual method to calculate area
class Shape {
    public double area() {
        return 0.0; // Default implementation
    }
}

// Derived class Rectangle
class Rectangle extends Shape {
    double length, width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width; // Area of Rectangle = length * width
    }
}

// Derived class Circle
class Circle extends Shape {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius; // Area of Circle = π * radius²
    }
}

// Derived class Square
class Square extends Shape {
    double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double area() {
        return side * side; // Area of Square = side²
    }
}

public class ShapeAreaApplet extends Applet {

    @Override
    public void paint(Graphics g) {
        // Create objects for each shape
        Rectangle rectangle = new Rectangle(5, 10);
        Circle circle = new Circle(7);
        Square square = new Square(4);

        // Display the area for each shape
        g.drawString("Area of Rectangle (5x10): " + rectangle.area(), 20, 20);
        g.drawString("Area of Circle (radius 7): " + circle.area(), 20, 40);
        g.drawString("Area of Square (side 4): " + square.area(), 20, 60);
    }
}

