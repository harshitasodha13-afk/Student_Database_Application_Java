import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * BCA Mini Project - Student Database Application
 * Author: Harshita Sodha
 *
 * A console application to add students, enroll them in courses,
 * collect tuition and view student records.
 */
public class StudentDatabaseApp {

    private static final String[] COURSES = {
        "Programming in C",
        "Java Programming",
        "Database Management System",
        "Data Structures",
        "Web Technology",
        "Computer Networks"
    };

    private static final List<Student> students = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("   STUDENT DATABASE APPLICATION");
        System.out.println("        BCA Mini Project");
        System.out.println("====================================");

        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: addStudents();      break;
                case 2: enrollStudent();    break;
                case 3: viewBalance();      break;
                case 4: payTuition();       break;
                case 5: showStudentStatus();break;
                case 6: listAllStudents();  break;
                case 0: System.out.println("Thank you for using the application. Goodbye!"); break;
                default: System.out.println("Invalid choice, try again.");
            }
        } while (choice != 0);
    }

    private static void printMenu() {
        System.out.println("\n1. Add new students");
        System.out.println("2. Enroll a student in a course");
        System.out.println("3. View balance");
        System.out.println("4. Pay tuition");
        System.out.println("5. Show student status");
        System.out.println("6. List all students");
        System.out.println("0. Exit");
    }

    private static void addStudents() {
        int n = readInt("How many new students do you want to add? ");
        for (int i = 1; i <= n; i++) {
            System.out.println("\nStudent " + i + " of " + n);
            System.out.print("First name: ");
            String first = sc.nextLine().trim();
            System.out.print("Last name : ");
            String last = sc.nextLine().trim();
            int year;
            do {
                year = readInt("BCA year (1, 2 or 3): ");
            } while (year < 1 || year > 3);

            Student s = new Student(first, last, year);
            students.add(s);
            System.out.println("Added! Student ID = " + s.getStudentId());
        }
    }

    private static void enrollStudent() {
        Student s = findStudent();
        if (s == null) return;

        System.out.println("\nAvailable courses (Rs. " + Student.COURSE_FEE + " each):");
        for (int i = 0; i < COURSES.length; i++) {
            System.out.println((i + 1) + ". " + COURSES[i]);
        }
        System.out.println("0. Done");

        while (true) {
            int c = readInt("Choose course number (0 to finish): ");
            if (c == 0) break;
            if (c < 1 || c > COURSES.length) {
                System.out.println("Invalid course number.");
                continue;
            }
            if (s.enroll(COURSES[c - 1])) {
                System.out.println("Enrolled in " + COURSES[c - 1]);
            } else {
                System.out.println("Already enrolled in " + COURSES[c - 1]);
            }
        }
    }

    private static void viewBalance() {
        Student s = findStudent();
        if (s != null) {
            System.out.println("Balance due: Rs. " + s.getBalance());
        }
    }

    private static void payTuition() {
        Student s = findStudent();
        if (s == null) return;
        System.out.println("Balance due: Rs. " + s.getBalance());
        int amount = readInt("Enter payment amount: Rs. ");
        if (s.payTuition(amount)) {
            System.out.println("Thank you for your payment of Rs. " + amount);
            System.out.println("Remaining balance: Rs. " + s.getBalance());
        } else {
            System.out.println("Invalid amount (must be more than 0 and not above the balance).");
        }
    }

    private static void showStudentStatus() {
        Student s = findStudent();
        if (s != null) s.showStatus();
    }

    private static void listAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in the database yet.");
            return;
        }
        System.out.println("\nID      | Name                 | Year | Balance");
        System.out.println("--------+----------------------+------+--------");
        for (Student s : students) {
            System.out.printf("%-7s | %-20s | %-4d | Rs. %d%n",
                    s.getStudentId(), s.getFullName(), s.getYear(), s.getBalance());
        }
    }

    // ---------- helper methods ----------

    private static Student findStudent() {
        if (students.isEmpty()) {
            System.out.println("No students found. Please add a student first.");
            return null;
        }
        System.out.print("Enter student ID: ");
        String id = sc.nextLine().trim();
        for (Student s : students) {
            if (s.getStudentId().equals(id)) return s;
        }
        System.out.println("No student found with ID " + id);
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
