// 19. Account Login System
// java19.java,  QN-19
class InvalidLoginException extends Exception {
    public InvalidLoginException(String msg) {
        super(msg);
    }
}

abstract class Account {
    private String username;
    private String password;
    
    Account(String u, String p) throws InvalidLoginException {
        if (u == null || p == null || u.trim().isEmpty() || p.trim().isEmpty()) {
            throw new InvalidLoginException("Invalid credentials");
        }
        username = u;
        password = p;
    }
    
    String getUsername() { return username; }
    String getPassword() { return password; }
    
    abstract void login() throws InvalidLoginException;
}

class GoogleAccount extends Account {
    GoogleAccount(String u, String p) throws InvalidLoginException {
        super(u, p);
    }
    
    void login() throws InvalidLoginException {
        if (getUsername().equals("google") && getPassword().equals("123")) {
            System.out.println("Google login success");
        } else {
            throw new InvalidLoginException("Google login failed");
        }
    }
}

class FacebookAccount extends Account {
    FacebookAccount(String u, String p) throws InvalidLoginException {
        super(u, p);
    }
    
    void login() throws InvalidLoginException {
        if (getUsername().equals("fb") && getPassword().equals("456")) {
            System.out.println("Facebook login success");
        } else {
            throw new InvalidLoginException("Facebook login failed");
        }
    }
}

class TwitterAccount extends Account {
    TwitterAccount(String u, String p) throws InvalidLoginException {
        super(u, p);
    }
    
    void login() throws InvalidLoginException {
        if (getUsername().equals("tw") && getPassword().equals("789")) {
            System.out.println("Twitter login success");
        } else {
            throw new InvalidLoginException("Twitter login failed");
        }
    }
}

public class java19 {
    public static void main(String[] args) {
        try {
            Account[] accounts = {
                new GoogleAccount("google", "123"),
                new FacebookAccount("fb", "456"),
                new TwitterAccount("tw", "789")
            };
            
            for (Account acc : accounts) {
                acc.login();
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}