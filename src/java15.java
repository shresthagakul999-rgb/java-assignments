// 16. Library Member System
// java15.java, QN-15
class InvalidIncomeException extends Exception {
    public InvalidIncomeException(String msg) {
        super(msg);
    }
}

abstract class TaxPayer {
    private double income;

    TaxPayer(double inc) throws InvalidIncomeException {
        if (inc < 0) {
            throw new InvalidIncomeException("Income cannot be negative");
        }
        income = inc;
    }

    double getIncome() {
        return income;
    }

    abstract double calculateTax();
}

class Individual extends TaxPayer {
    Individual(double inc) throws InvalidIncomeException {
        super(inc);
    }

    double calculateTax() {
        return getIncome() * 0.1;
    }
}

class Business extends TaxPayer {
    Business(double inc) throws InvalidIncomeException {
        super(inc);
    }

    double calculateTax() {
        return getIncome() * 0.2;
    }
}

public class java15 {
    public static void main(String[] args) {
        try {
            TaxPayer t1 = new Individual(50000);
            TaxPayer t2 = new Business(100000);

            System.out.println("Individual tax: " + t1.calculateTax());
            System.out.println("Business Tax: " + t2.calculateTax());
            
            // This will throw an exception
            TaxPayer t3 = new Individual(-50000);
        } catch (InvalidIncomeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}