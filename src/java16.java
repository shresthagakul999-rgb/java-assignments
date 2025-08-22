// 16. Library Member System
// java16.java, QN-16
class BorrowLimitException extends Exception {
    public BorrowLimitException(String msg) {
        super(msg);
    }
}

abstract class LibraryMember {
    private String name;
    private int borrowed;
    private int limit;
    
    LibraryMember(String n, int b, int l) throws BorrowLimitException {
        if (b > l) {
            throw new BorrowLimitException("Limit exceeded");
        }
        name = n;
        borrowed = b;
        limit = l;
    }
    
    String getName() { return name; }
    int getBorrowed() { return borrowed; }
    int getLimit() { return limit; }
    
    abstract void borrowBook() throws BorrowLimitException;
}

class Student extends LibraryMember {
    Student(String n, int b) throws BorrowLimitException {
        super(n, b, 5);
    }
    
    void borrowBook() throws BorrowLimitException {
        if (getBorrowed() >= getLimit()) {
            throw new BorrowLimitException("Student limit reached");
        }
        System.out.println(getName() + " borrowed a book");
    }
}

class Teacher extends LibraryMember {
    Teacher(String n, int b) throws BorrowLimitException {
        super(n, b, 10);
    }
    
    void borrowBook() throws BorrowLimitException {
        if (getBorrowed() >= getLimit()) {
            throw new BorrowLimitException("Teacher limit reached");
        }
        System.out.println(getName() + " borrowed a book");
    }
}

class Guest extends LibraryMember {
    Guest(String n, int b) throws BorrowLimitException {
        super(n, b, 2);
    }
    
    void borrowBook() throws BorrowLimitException {
        if (getBorrowed() >= getLimit()) {
            throw new BorrowLimitException("Guest limit reached");
        }
        System.out.println(getName() + " borrowed a book");
    }
}

public class java16 {
    public static void main(String[] args) {
        try {
            LibraryMember m1 = new Student("Alice", 3);
            LibraryMember m2 = new Teacher("Bob", 9);
            LibraryMember m3 = new Guest("Eve", 1);
            
            m1.borrowBook();
            m2.borrowBook();
            m3.borrowBook();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}