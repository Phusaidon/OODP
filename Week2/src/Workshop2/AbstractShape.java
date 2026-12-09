package Workshop2;

abstract class Shape {
    abstract void area();
}

class Circle extends Shape {
    void area() {
        double r = 5;
        System.out.println("Area of Circle: " + (3.14 * r * r));
    }
}

class Rectangle extends Shape {
    void area() {
        int length = 10;
        int width = 4;
        System.out.println("Area of Rectangle: " + (length * width));
    }
}

public class AbstractShape {
    public static void main(String[] args) {
        Circle circle = new Circle();
        Rectangle rectangle = new Rectangle();
        circle.area();
        rectangle.area();
    }
}