// 9. Appliance Control System
// java9.java, QN-9
class InvalidStateException extends Exception {
    public InvalidStateException(String msg) {
        super(msg);
    }
}

abstract class Appliance {
    private String name;

    public Appliance(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void turnOn() throws InvalidStateException;
    public abstract void turnOff() throws InvalidStateException;
}

class Fan extends Appliance {
    private boolean isOn;

    public Fan(String name) {
        super(name);
        isOn = false;
    }

    public void turnOn() throws InvalidStateException {
        if (isOn) {
            throw new InvalidStateException(getName() + " is already on!");
        }
        isOn = true;
        System.out.println(getName() + " is now ON");
    }

    public void turnOff() throws InvalidStateException {
        if (!isOn) {
            throw new InvalidStateException(getName() + " is already off!");
        }
        isOn = false;
        System.out.println(getName() + " is now OFF");
    }
}

class Light extends Appliance {
    private boolean isOn;

    public Light(String name) {
        super(name);
        isOn = false;
    }

    public void turnOn() throws InvalidStateException {
        if (isOn) {
            throw new InvalidStateException(getName() + " is already on!");
        }
        isOn = true;
        System.out.println(getName() + " is now ON");
    }

    public void turnOff() throws InvalidStateException {
        if (!isOn) {
            throw new InvalidStateException(getName() + " is already off!");
        }
        isOn = false;
        System.out.println(getName() + " is now OFF");
    }
}

class AC extends Appliance {
    private boolean isOn;

    public AC(String name) {
        super(name);
        isOn = false;
    }

    public void turnOn() throws InvalidStateException {
        if (isOn) {
            throw new InvalidStateException(getName() + " is already ON!");
        }
        isOn = true;
        System.out.println(getName() + " is now on.");
    }

    public void turnOff() throws InvalidStateException {
        if (!isOn) {
            throw new InvalidStateException(getName() + " is already off!");
        }
        isOn = false;
        System.out.println(getName() + " is now off.");
    }
}

public class java9 {
    public static void main(String[] args) {
        try {
            Appliance[] appliances = {
                new Fan("Ceiling Fan"),
                new Light("LED Light"),
                new AC("Panasonic AC")
            };
            
            for (Appliance a : appliances) {
                a.turnOn();
            }
            
            for (Appliance a : appliances) {
                a.turnOff();
            }
        } catch (InvalidStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}