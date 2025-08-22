// 4. Hospital Management System
// java4.java,  QN-4
class InvalidPersonDataException extends Exception {
    public InvalidPersonDataException(String msg) {
        super(msg);
    }
}

abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age) throws InvalidPersonDataException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidPersonDataException("Name can't be empty!");
        }
        if (age <= 0) {
            throw new InvalidPersonDataException("Age must be positive!");
        }
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public abstract void displayInfo();
}

class Doctor extends Person {
    private String specialization;

    public Doctor(String name, int age, String specialization) throws InvalidPersonDataException {
        super(name, age);
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new InvalidPersonDataException("Specialization cannot be empty!");
        }
        this.specialization = specialization;
    }

    public void displayInfo() {
        System.out.println("Doctor: " + getName() + ", Age: " + 
                          getAge() + ", Specialization: " + specialization);
    }
}

class Patient extends Person {
    private String disease;

    public Patient(String name, int age, String disease) throws InvalidPersonDataException {
        super(name, age);
        if (disease == null || disease.trim().isEmpty()) {
            throw new InvalidPersonDataException("Disease cannot be empty!");
        }
        this.disease = disease;
    }

    public void displayInfo() {
        System.out.println("Patient: " + getName() + ", Age: " + 
                          getAge() + ", Disease: " + disease);
    }
}

public class java4 {
    public static void main(String[] args) {
        try {
            Person d1 = new Doctor("Dr. Smith", 45, "Cardiology");
            Person p1 = new Patient("John Doe", 35, "Hypertension");
            
            d1.displayInfo();
            p1.displayInfo();
        } catch (InvalidPersonDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}