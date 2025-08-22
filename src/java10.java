// 10. Online Payment Gateway
// java10.java, QN 10
class PaymentException extends Exception {
    public PaymentException(String msg) {
        super(msg);
    }
}

abstract class Payment {
    private double amount;

    public Payment(double amount) throws PaymentException {
        if (amount <= 0) {
            throw new PaymentException("Invalid amount.");
        }
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public abstract void processPayment() throws PaymentException;
}

class CreditCard extends Payment {
    private String cardNumber;

    public CreditCard(double amount, String cardNumber) throws PaymentException {
        super(amount);
        if (cardNumber == null || cardNumber.length() < 16) {
            throw new PaymentException("Invalid credit card number!");
        }
        this.cardNumber = cardNumber;
    }

    public void processPayment() {
        System.out.println("Processing Credit Card Payment of Rs." + getAmount());
    }
}

class UPI extends Payment {
    private String UPIId;

    public UPI(double amount, String UPIId) throws PaymentException {
        super(amount);
        if (UPIId == null || !UPIId.contains("@")) {
            throw new PaymentException("Invalid UPI ID!");
        }
        this.UPIId = UPIId;
    }

    public void processPayment() {
        System.out.println("Processing UPI Payment of Rs." + getAmount());
    }
}

class NetBanking extends Payment {
    private String username;

    public NetBanking(double amount, String username) throws PaymentException {
        super(amount);
        if (username == null || username.trim().isEmpty()) {
            throw new PaymentException("Invalid username!");
        }
        this.username = username;
    }

    public void processPayment() {
        System.out.println("Processing NetBanking payment of Rs." + getAmount());
    }
}

public class java10 {
    public static void main(String[] args) {
        try {
            Payment[] payments = {
                new CreditCard(1000, "1234567890123456"),
                new UPI(500, "user@upi"),
                new NetBanking(2000, "bankuser")
            };
            
            for (Payment p : payments) {
                p.processPayment();
            }
        } catch (PaymentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}