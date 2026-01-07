
import java.applet.Applet;
import java.awt.*;

public class ShapeApplet extends Applet {
    public void paint(Graphics g) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Rectangle(50, 50, 100, 50);
        shapes[1] = new Circle(100, 100, 50);
        shapes[2] = new Square(150, 150, 50);

        for (Shape shape : shapes) {
            double area = shape.calculateArea();
            g.drawString("Area of " + shape.getName() + ": " + area, shape.getX(), shape.getY());
        }
    }
}

abstract class Shape {
    protected int x, y;

    public Shape(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract double calculateArea();
    public abstract String getName();
    public abstract int getX();
    public abstract int getY();
}

class Rectangle extends Shape {
    private int width, height;

    public Rectangle(int x, int y, int width, int height) {
        super(x, y);
        this.width = width;
        this.height = height;
    }

    public double calculateArea() {
        return width * height;
    }

    public String getName() {
        return "Rectangle";
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y + 20;
    }
}

class Circle extends Shape {
    private int radius;

    public Circle(int x, int y, int radius) {
        super(x, y);
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public String getName() {
        return "Circle";
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y + 20;
    }
}

class Square extends Shape {
    private int side;

    public Square(int x, int y, int side) {
        super(x, y);
        this.side = side;
    }

    public double calculateArea() {
        return side * side;
    }

    public String getName() {
        return "Square";
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y + 20;
    }
}