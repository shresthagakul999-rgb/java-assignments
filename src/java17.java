// 17. Transport Fare Calculator
// java17.java, QN-17
class InvalidFareException extends Exception {
    public InvalidFareException(String msg) {
        super(msg);
    }
}

class Transport {
    private double distance;
    private double rate;
    
    Transport(double d, double r) throws InvalidFareException {
        if (d <= 0 || r <= 0) {
            throw new InvalidFareException("Invalid distance or rate");
        }
        distance = d;
        rate = r;
    }
    
    double getDistance() { return distance; }
    double getRate() { return rate; }
    
    double calculateFare() {
        return distance * rate;
    }
}

class Bus extends Transport {
    Bus(double d, double r) throws InvalidFareException {
        super(d, r);
    }
    
    double calculateFare() {
        return getDistance() * getRate() * 0.9;
    }
}

class Train extends Transport {
    Train(double d, double r) throws InvalidFareException {
        super(d, r);
    }
    
    double calculateFare() {
        return getDistance() * getRate() * 0.8;
    }
}

class Taxi extends Transport {
    Taxi(double d, double r) throws InvalidFareException {
        super(d, r);
    }
    
    double calculateFare() {
        return getDistance() * getRate() * 1.2;
    }
}

public class java17 {
    public static void main(String[] args) {
        try {
            Transport t1 = new Bus(50, 10);
            Transport t2 = new Train(100, 8);
            Transport t3 = new Taxi(20, 15);
            
            System.out.println("Bus Fare: " + t1.calculateFare());
            System.out.println("Train Fare: " + t2.calculateFare());
            System.out.println("Taxi Fare: " + t3.calculateFare());
            
            // This will throw an exception
            Transport t4 = new Bus(-10, 10);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}