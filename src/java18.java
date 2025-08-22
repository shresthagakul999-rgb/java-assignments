// 18. Insurance Policy System
// java18.java, QN-18
class InvalidPolicyException extends Exception {
    public InvalidPolicyException(String msg) {
        super(msg);
    }
}

abstract class InsurancePolicy {
    private int age;
    private double coverage;
    
    InsurancePolicy(int a, double c) throws InvalidPolicyException {
        if (a <= 0 || c <= 0) {
            throw new InvalidPolicyException("Invalid age or coverage");
        }
        age = a;
        coverage = c;
    }
    
    int getAge() { return age; }
    double getCoverage() { return coverage; }
    
    abstract double calculatePremium();
}

class HealthInsurance extends InsurancePolicy {
    HealthInsurance(int a, double c) throws InvalidPolicyException {
        super(a, c);
    }
    
    double calculatePremium() {
        return getCoverage() * 0.05 + getAge() * 10;
    }
}

class LifeInsurance extends InsurancePolicy {
    LifeInsurance(int a, double c) throws InvalidPolicyException {
        super(a, c);
    }
    
    double calculatePremium() {
        return getCoverage() * 0.04 + getAge() * 15;
    }
}

class TravelInsurance extends InsurancePolicy {
    TravelInsurance(int a, double c) throws InvalidPolicyException {
        super(a, c);
    }
    
    double calculatePremium() {
        return getCoverage() * 0.03 + getAge() * 5;
    }
}

public class java18 {
    public static void main(String[] args) {
        try {
            InsurancePolicy p1 = new HealthInsurance(30, 50000);
            InsurancePolicy p2 = new LifeInsurance(40, 80000);
            InsurancePolicy p3 = new TravelInsurance(25, 20000);
            
            System.out.println("Health Premium: " + p1.calculatePremium());
            System.out.println("Life Premium: " + p2.calculatePremium());
            System.out.println("Travel Premium: " + p3.calculatePremium());
            
            // This will throw an exception
            InsurancePolicy p4 = new HealthInsurance(-5, 20000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}