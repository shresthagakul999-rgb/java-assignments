// 14. User Login System14. User Login System
// java14.java, QN-14
class InvalidCredentialsException extends Exception {
    public InvalidCredentialsException(String msg) {
        super(msg);
    }
}

abstract class User {
    private String username;
    private String password;

    User(String u, String p) throws InvalidCredentialsException {
        if (u == null || p == null || u.trim().isEmpty() || p.trim().isEmpty()) {
            throw new InvalidCredentialsException("Invalid credentials");
        }
        username = u;
        password = p;
    }

    String getUsername() {
        return username;
    }

    String getPassword() {
        return password;
    }

    abstract void login() throws InvalidCredentialsException;
}

class Admin extends User {
    Admin(String u, String p) throws InvalidCredentialsException {
        super(u, p);
    }

    void login() throws InvalidCredentialsException {
        if (getUsername().equals("admin") && getPassword().equals("123")) {
            System.out.println("Admin logged in");
        } else {
            throw new InvalidCredentialsException("Admin login failed");
        }
    }
}

class Editor extends User {
    Editor(String u, String p) throws InvalidCredentialsException {
        super(u, p);
    }

    void login() throws InvalidCredentialsException {
        if (getUsername().equals("editor") && getPassword().equals("456")) {
            System.out.println("Editor logged in");
        } else {
            throw new InvalidCredentialsException("Editor login failed");
        }
    }
}

class Viewer extends User {
    Viewer(String u, String p) throws InvalidCredentialsException {
        super(u, p);
    }

    void login() throws InvalidCredentialsException {
        if (getUsername().equals("viewer") && getPassword().equals("789")) {
            System.out.println("Viewer logged in");
        } else {
            throw new InvalidCredentialsException("Viewer login failed");
        }
    }
}

public class java14 {
    public static void main(String[] args) {
        try {
            User u1 = new Admin("admin", "123");
            User u2 = new Editor("editor", "456");
            User u3 = new Viewer("viewer", "789");

            u1.login();
            u2.login();
            u3.login();

            // This will throw an exception
            User u4 = new Admin("admin", "wrong");
            u4.login();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}