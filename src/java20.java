// 20. Game Character System
// java20.java, QN-20
class InvalidCharacterException extends Exception {
    public InvalidCharacterException(String msg) {
        super(msg);
    }
}

abstract class Character {
    private String weapon;
    private int health;

    Character(String w, int h) throws InvalidCharacterException {
        if (h <= 0 || w == null || w.trim().isEmpty()) {
            throw new InvalidCharacterException("Invalid weapon or health");
        }
        weapon = w;
        health = h;
    }

    String getWeapon() {
        return weapon;
    }

    int getHealth() {
        return health;
    }

    abstract void attack();
}

class Warrior extends Character {
    Warrior(String w, int h) throws InvalidCharacterException {
        super(w, h);
    }

    void attack() {
        System.out.println("Warrior attacks with " + getWeapon());
    }
}

class Mage extends Character {
    Mage(String w, int h) throws InvalidCharacterException {
        super(w, h);
    }

    void attack() {
        System.out.println("Mage casts spell using " + getWeapon());
    }
}

class Archer extends Character {
    Archer(String w, int h) throws InvalidCharacterException {
        super(w, h);
    }

    void attack() {
        System.out.println("Archer shoots with " + getWeapon());
    }
}

public class java20 {
    public static void main(String[] args) {
        try {
            Character[] chars = {
                    new Warrior("Sword", 100),
                    new Mage("Staff", 80),
                    new Archer("Bow", 90)
            };

            for (Character c : chars) {
                c.attack();
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}