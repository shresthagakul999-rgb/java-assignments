// 7. University Course System
// java7.java,    QN-7
class InvalidCourseDataException extends Exception {
    public InvalidCourseDataException(String msg) {
        super(msg);
    }
}

abstract class Course {
    private String courseCode;
    private int credits;

    public Course(String courseCode, int credits) throws InvalidCourseDataException {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new InvalidCourseDataException("Course code cannot be empty!");
        }
        if (credits <= 0) {
            throw new InvalidCourseDataException("Credit cannot be zero or negative!");
        }
        this.courseCode = courseCode;
        this.credits = credits;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getCredits() {
        return credits;
    }

    public abstract int calculateWorkload();
}

class TheoryCourse extends Course {
    public TheoryCourse(String courseCode, int credits) throws InvalidCourseDataException {
        super(courseCode, credits);
    }

    public int calculateWorkload() {
        return getCredits() * 15;
    }
}

class LabCourse extends Course {
    public LabCourse(String courseCode, int credits) throws InvalidCourseDataException {
        super(courseCode, credits);
    }

    public int calculateWorkload() {
        return getCredits() * 30;
    }
}

public class java7 {
    public static void printWorkload(Course course) {
        System.out.println("Course code: " + course.getCourseCode());
        System.out.println("Credits: " + course.getCredits());
        System.out.println("Total Workload: " + course.calculateWorkload() + " hours");
        System.out.println("-----------------------");
    }

    public static void main(String[] args) {
        try {
            Course theory = new TheoryCourse("CS101", 3);
            Course lab = new LabCourse("CS102", 2);

            printWorkload(theory);
            printWorkload(lab);
        } catch (InvalidCourseDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}