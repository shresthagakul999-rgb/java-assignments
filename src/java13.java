// 13. Loan Processing System
// java13.java, QN-13
class InvalidLoanException extends Exception {
    public InvalidLoanException(String msg) {
        super(msg);
    }
}

abstract class Loan {
    private double amount;
    private double rate;
    private int years;

    Loan(double amount, double rate, int years) throws InvalidLoanException {
        if (amount <= 0) {
            throw new InvalidLoanException("Loan amount must be positive");
        }
        this.amount = amount;
        this.rate = rate;
        this.years = years;
    }

    public double getAmount() {
        return amount;
    }

    public double getRate() {
        return rate;
    }

    public int getYears() {
        return years;
    }

    public abstract double calculateInterest();
}

class HomeLoan extends Loan {
    HomeLoan(double amt, double rate, int yrs) throws InvalidLoanException {
        super(amt, rate, yrs);
    }

    public double calculateInterest() {
        return getAmount() * getRate() * getYears();
    }
}

class CarLoan extends Loan {
    CarLoan(double amt, double rate, int yrs) throws InvalidLoanException {
        super(amt, rate, yrs);
    }

    public double calculateInterest() {
        return getAmount() * getRate() * getYears() * 0.9;
    }
}

class EducationLoan extends Loan {
    EducationLoan(double amt, double rate, int yrs) throws InvalidLoanException {
        super(amt, rate, yrs);
    }

    public double calculateInterest() {
        return getAmount() * getRate() * getYears() * 0.5;
    }
}

public class java13 {
    public static void main(String[] args) {
        try {
            Loan l1 = new HomeLoan(500000, 0.08, 10);
            Loan l2 = new CarLoan(300000, 0.09, 6);
            Loan l3 = new EducationLoan(100000, 0.07, 4);

            System.out.println("Home Loan Interest: " + l1.calculateInterest());
            System.out.println("Car Loan Interest: " + l2.calculateInterest());
            System.out.println("Education Loan Interest: " + l3.calculateInterest());
            
            // This will throw an exception
            Loan l4 = new HomeLoan(-100000, 0.05, 5);
        } catch (InvalidLoanException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}