// 11. Employee Bonus System
// java11.java, QN-11
class InvalidSalaryExceptions extends Exception {
    public InvalidSalaryExceptions(String msg) {
        super(msg);
    }
}

class Employees {
    private String name;
    private double salary;

    Employees(String n, double s) throws InvalidSalaryExceptions {
        if (s < 0) {
            throw new InvalidSalaryExceptions("Salary cannot be negative");
        }
        name = n;
        salary = s;
    }

    String getName() {
        return name;
    }

    double getSalary() {
        return salary;
    }

    double bonus() {
        return 0;
    }
}

class PermanentEmployees extends Employees {
    PermanentEmployees(String n, double s) throws InvalidSalaryExceptions {
        super(n, s);
    }

    double bonus() {
        return getSalary() * 0.2;
    }
}

class ContractEmployees extends Employees {
    ContractEmployees(String n, double s) throws InvalidSalaryExceptions {
        super(n, s);
    }

    double bonus() {
        return getSalary() * 0.1;
    }
}

public class java11 {
    public static void main(String[] args) {
        try {
            Employees e1 = new PermanentEmployees("Alice", 50000);
            Employees e2 = new ContractEmployees("Bob", 30000);

            System.out.println(e1.getName() + " Bonus: " + e1.bonus());
            System.out.println(e2.getName() + " Bonus: " + e2.bonus());
            
            Employees e3 = new PermanentEmployees("Charlie", 10000);
            System.out.println(e3.getName() + " Bonus: " + e3.bonus());
        } catch (InvalidSalaryExceptions e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}