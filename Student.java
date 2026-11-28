import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single student in the BCA database.
 * Author: Harshita Sodha
 */
public class Student {

    private static int sequence = 1000;          // last 4 digits of the ID
    public static final int COURSE_FEE = 1500;   // fee per course in Rs.

    private final String firstName;
    private final String lastName;
    private final int year;                      // 1, 2 or 3 (BCA year)
    private final String studentId;              // 5 digits, first digit = year
    private final List<String> courses = new ArrayList<>();
    private int balance = 0;                     // tuition currently due

    public Student(String firstName, String lastName, int year) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.year = year;
        sequence++;
        this.studentId = year + "" + sequence;   // e.g. 11001, 21002
    }

    public String getStudentId() { return studentId; }
    public String getFullName()  { return firstName + " " + lastName; }
    public int getYear()         { return year; }
    public int getBalance()      { return balance; }

    /** Enrolls the student in a course. Returns false if already enrolled. */
    public boolean enroll(String course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        balance += COURSE_FEE;
        return true;
    }

    /** Pays part or all of the due tuition. Returns false if amount is invalid. */
    public boolean payTuition(int amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public void showStatus() {
        System.out.println("--------------------------------------");
        System.out.println("Name           : " + getFullName());
        System.out.println("Student ID     : " + studentId);
        System.out.println("BCA Year       : " + year);
        System.out.println("Courses        : " + (courses.isEmpty() ? "None" : String.join(", ", courses)));
        System.out.println("Balance (Rs.)  : " + balance);
        System.out.println("--------------------------------------");
    }
}
