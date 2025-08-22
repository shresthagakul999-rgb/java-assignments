// 6. Animal Sound Simulator
// java6.java  ,QN-6
class InvalidAnimalDataException extends Exception {
    public InvalidAnimalDataException(String msg) {
        super(msg);
    }
}

abstract class Animal {
    private String name;

    public Animal(String name) throws InvalidAnimalDataException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidAnimalDataException("Name cannot be empty");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void makeSound();
}

class Dog extends Animal {
    public Dog(String name) throws InvalidAnimalDataException {
        super(name);
    }

    public void makeSound() {
        System.out.println(getName() + " says: Woof!");
    }
}

class Cat extends Animal {
    public Cat(String name) throws InvalidAnimalDataException {
        super(name);
    }

    public void makeSound() {
        System.out.println(getName() + " says: Meow!");
    }
}

class Cow extends Animal {
    public Cow(String name) throws InvalidAnimalDataException {
        super(name);
    }

    public void makeSound() {
        System.out.println(getName() + " says: Moo!");
    }
}

public class java6 {
    public static void playSound(Animal a) {
        a.makeSound();
    }

    public static void main(String[] args) {
        try {
            Animal dog = new Dog("Buddy");
            Animal cat = new Cat("Whiskers");
            Animal cow = new Cow("Bessie");

            playSound(dog);
            playSound(cat);
            playSound(cow);
        } catch (InvalidAnimalDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}