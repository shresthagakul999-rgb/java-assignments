// 1. Employee Management System
// QN-1
class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String msg) {
        super(msg);
    }
}

// Abstract
abstract class Employee {
    private String name;
    private int age;
    private double salary;

    public Employee(String name, int age, double salary) throws InvalidSalaryException {
        if (salary < 0) {
            throw new InvalidSalaryException("Salary can't be negative");
        }
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }

    public abstract double calculateSalary();

    public void displayInfo() {
        System.out.println("Name: " + name + " | Age: " + age + " | Base Salary: " + salary);
    }
}

// Manager class extending Employee
class Manager extends Employee {
    private double bonus;

    public Manager(String n, int a, double s, double b) throws InvalidSalaryException {
        super(n, a, s);
        if (b < 0) {
            throw new InvalidSalaryException("Bonus can't be negative");
        }
        this.bonus = b;
    }

    @Override
    public double calculateSalary() {
        return getSalary() + bonus;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Position: Manager | Bonus: " + bonus + " | Total Salary: " + calculateSalary());
    }
}

// Developer extending Employee
class Developer extends Employee {
    private double overtime;

    public Developer(String n, int a, double s, double o) throws InvalidSalaryException {
        super(n, a, s);
        if (o < 0) {
            throw new InvalidSalaryException("Overtime can't be negative");
        }
        this.overtime = o;
    }

    @Override
    public double calculateSalary() {
        return getSalary() + overtime;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Position: Developer | Overtime: " + overtime + " | Total Salary: " + calculateSalary());
    }
}

public class java1 {
    public static void main(String[] args) {
        try {
            // Create Manager and Developer objects
            Employee e1 = new Manager("Am", 40, 50000, 10000);
            Employee e2 = new Developer("Bind", 30, 45000, 5000);

            // Display employee information
            e1.displayInfo();
            System.out.println(); // Empty line for readability
            e2.displayInfo();

            // Display calculated salaries
            System.out.println("\nTotal Salary for Manager: " + e1.calculateSalary());
            System.out.println("Total Salary for Developer: " + e2.calculateSalary());

        } catch (InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}