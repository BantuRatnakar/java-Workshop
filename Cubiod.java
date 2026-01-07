class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double area() {
return length * width;
    }
}

class Cuboid extends Rectangle {
    private double height;

    public Cuboid(double length, double width, double height) {
        super(length, width);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double volume() {
        return area() * height;
    }
}

public class Cubiod {
        public static void main(String[] args) {
        Cuboid cuboid = new Cuboid(4, 5, 6);
        System.out.println("Area of Rectangle: " + cuboid.area());
        System.out.println("Volume of Cuboid: " + cuboid.volume());
    }
}
