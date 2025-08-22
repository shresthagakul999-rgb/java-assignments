// 12. Notification System
// java12.java, QN-12
class MissingDetailException extends Exception {
    public MissingDetailException(String msg) {
        super(msg);
    }
}

abstract class Notification {
    private String message;

    Notification(String message) throws MissingDetailException {
        if (message == null || message.trim().isEmpty()) {
            throw new MissingDetailException("Message can't be empty");
        }
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public abstract void send();
}

class EmailNotification extends Notification {
    private String email;

    EmailNotification(String email, String msg) throws MissingDetailException {
        super(msg);
        if (email == null || email.trim().isEmpty()) {
            throw new MissingDetailException("Email address missing");
        }
        this.email = email;
    }

    public void send() {
        System.out.println("Email sent to " + email + ": " + getMessage());
    }
}

class SMSNotification extends Notification {
    private String phone;

    SMSNotification(String phone, String msg) throws MissingDetailException {
        super(msg);
        if (phone == null || phone.trim().isEmpty()) {
            throw new MissingDetailException("Phone number is missing");
        }
        this.phone = phone;
    }

    public void send() {
        System.out.println("SMS sent to " + phone + ": " + getMessage());
    }
}

class PushNotification extends Notification {
    private String deviceId;

    PushNotification(String deviceId, String msg) throws MissingDetailException {
        super(msg);
        if (deviceId == null || deviceId.trim().isEmpty()) {
            throw new MissingDetailException("Device ID is missing");
        }
        this.deviceId = deviceId;
    }

    public void send() {
        System.out.println("Push sent to device " + deviceId + ": " + getMessage());
    }
}

public class java12 {
    public static void main(String[] args) {
        try {
            Notification n1 = new EmailNotification("test@example.com", "Welcome!");
            Notification n2 = new SMSNotification("9876543210", "Your OTP is 1234");
            Notification n3 = new PushNotification("device123", "New alert");

            n1.send();
            n2.send();
            n3.send();
            
            // This will throw an exception
            Notification n4 = new EmailNotification("", "Hello");
            n4.send();
        } catch (MissingDetailException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}