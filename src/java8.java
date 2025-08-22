// 8. Shape Drawer
// java8.java, QN-8
class InvalidShapeException extends Exception {
    public InvalidShapeException(String msg) {
        super(msg);
    }
}

abstract class Shape {
    public abstract void draw();
}

class Circle extends Shape {
    private double radius;

    public Circle(double r) throws InvalidShapeException {
        if (r <= 0) {
            throw new InvalidShapeException("Radius must be positive!");
        }
        radius = r;
    }

    public void draw() {
        System.out.println("Drawing Circle, radius: " + radius);
    }
}

class Square extends Shape {
    private double side;

    public Square(double s) throws InvalidShapeException {
        if (s <= 0) {
            throw new InvalidShapeException("Side must be positive!");
        }
        side = s;
    }

    public void draw() {
        System.out.println("Drawing Square, side: " + side);
    }
}

class Triangle extends Shape {
    private double base, height;

    public Triangle(double b, double h) throws InvalidShapeException {
        if (b <= 0 || h <= 0) {
            throw new InvalidShapeException("Base & Height must be positive!");
        }
        base = b;
        height = h;
    }

    public void draw() {
        System.out.println("Drawing Triangle: base: " + base + ", height: " + height);
    }
}

public class java8 {
    public static void main(String[] args) {
        try {
            Shape[] shapes = {
                new Circle(5),
                new Square(4),
                new Triangle(3, 6)
            };
            
            for (Shape shape : shapes) {
                shape.draw();
            }
        } catch (InvalidShapeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}