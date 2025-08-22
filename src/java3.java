// 3. Abstract Shape Class
// java3.java, QN-3
class InvalidShapesException extends Exception {
    public InvalidShapesException(String msg) {
        super(msg);
    }
}

abstract class Shapes {
    private String name;
    
    public Shapes(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
    
    public abstract double calculateArea();
}

class Circles extends Shapes {
    private double radius;

    public Circles(double radius) throws InvalidShapesException {
        super("Circles");
        if (radius <= 0) {
            throw new InvalidShapesException("Radius must be positive");
        }
        this.radius = radius;
    }
    
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shapes {
    private double length, width;

    public Rectangle(double length, double width) throws InvalidShapesException {
        super("Rectangle");
        if (length <= 0 || width <= 0) {
            throw new InvalidShapesException("Length and width must be positive");
        }
        this.length = length;
        this.width = width;
    }
    
    public double calculateArea() {
        return length * width;
    }
}

public class java3 {
    public static void main(String[] args) {
        try {
            Shapes s1 = new Circles(5);
            Shapes s2 = new Rectangle(4, 6);
            
            System.out.println(s1.getName() + " Area: " + s1.calculateArea());
            System.out.println(s2.getName() + " Area: " + s2.calculateArea());
        } catch (InvalidShapesException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}