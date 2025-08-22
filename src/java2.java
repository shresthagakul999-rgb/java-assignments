//2. Vehicle Inheritance Example
// java2.java, QN  -2
class InvalidVehicleDataException extends Exception {
    public InvalidVehicleDataException(String msg) {
        super(msg);
    }
}

abstract class Vehicle {
    private String brand;
    private int speed;

    public Vehicle(String brand, int speed) throws InvalidVehicleDataException {
        if (speed < 0) {
            throw new InvalidVehicleDataException("Speed cannot be negative!");
        }
        this.brand = brand;
        this.speed = speed;
    }

    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }

    public abstract void displayInfo();
}

class Car extends Vehicle {
    private int doors;

    public Car(String brand, int speed, int doors) throws InvalidVehicleDataException {
        super(brand, speed);
        if (doors < 1) {
            throw new InvalidVehicleDataException("Car must have at least 1 door!");
        }
        this.doors = doors;
    }

    public void displayInfo() {
        System.out.println("Car Brand: " + getBrand() + ", Speed: " + 
                          getSpeed() + "Km/h, Doors: " + doors);
    }
}

class Bike extends Vehicle {
    private boolean hasGear;

    public Bike(String brand, int speed, boolean hasGear) throws InvalidVehicleDataException {
        super(brand, speed);
        this.hasGear = hasGear;
    }

    public void displayInfo() {
        System.out.println("Bike Brand: " + getBrand() + ", Speed: " + 
                          getSpeed() + "Km/h, Gear: " + (hasGear ? "Yes" : "No"));
    }
}

public class java2 {
    public static void main(String[] args) {
        try {
            Vehicle v1 = new Car("Toyota", 120, 4);
            Vehicle v2 = new Bike("Yamaha", 80, true);
            
            v1.displayInfo();
            v2.displayInfo();
        } catch (InvalidVehicleDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}