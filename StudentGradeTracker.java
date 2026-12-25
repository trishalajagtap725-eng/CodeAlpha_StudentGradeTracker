
import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            showMenu();
            choice = readInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    calculateAverage();
                    break;

                case 4:
                    findHighestMarks();
                    break;

                case 5:
                    findLowestMarks();
                    break;

                case 6:
                    showSummaryReport();
                    break;

                case 7:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1 to 7.");
            }

        } while (choice != 7);

        sc.close();
    }

    // Display Menu
    public static void showMenu() {
        System.out.println("\n===== STUDENT GRADE TRACKER =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Calculate Average Marks");
        System.out.println("4. Find Highest Marks");
        System.out.println("5. Find Lowest Marks");
        System.out.println("6. Student Summary Report");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    // Read integer safely
    public static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    // Read decimal number safely
    public static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid marks value: ");
            }
        }
    }

    // Add Student
    public static void addStudent() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter roll number: ");
        int rollNumber = readInt();

        if (rollNumber <= 0) {
            System.out.println("Roll number must be positive!");
            return;
        }

        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                System.out.println("Roll number already exists!");
                return;
            }
        }

        System.out.print("Enter marks (0-100): ");
        double marks = readDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return;
        }

        Student student = new Student(name, rollNumber, marks);
        students.add(student);

        System.out.println("Student added successfully!");
    }

    // View All Students
    public static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        System.out.println("\n===== STUDENT RECORDS =====");

        for (Student student : students) {
            student.displayDetails();
        }
    }

    // Calculate Average Marks
    public static void calculateAverage() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        double total = 0;

        for (Student student : students) {
            total += student.getMarks();
        }

        double average = total / students.size();

        System.out.printf("Average Marks: %.2f%n", average);
    }

    // Find Highest Marks
    public static void findHighestMarks() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        Student highest = students.get(0);

        for (Student student : students) {
            if (student.getMarks() > highest.getMarks()) {
                highest = student;
            }
        }

        System.out.println("\n===== HIGHEST MARKS STUDENT =====");
        highest.displayDetails();
    }

    // Find Lowest Marks
    public static void findLowestMarks() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        Student lowest = students.get(0);

        for (Student student : students) {
            if (student.getMarks() < lowest.getMarks()) {
                lowest = student;
            }
        }

        System.out.println("\n===== LOWEST MARKS STUDENT =====");
        lowest.displayDetails();
    }

    // Student Summary Report - OPTION 6
    public static void showSummaryReport() {

        if (students.isEmpty()) {
            System.out.println("No student records available for summary!");
            return;
        }

        double total = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student student : students) {

            total += student.getMarks();

            if (student.getMarks() > highest.getMarks()) {
                highest = student;
            }

            if (student.getMarks() < lowest.getMarks()) {
                lowest = student;
            }
        }

        double average = total / students.size();

        System.out.println("\n========== STUDENT SUMMARY REPORT ==========");
        System.out.println("Total Students: " + students.size());
        System.out.printf("Average Marks: %.2f%n", average);

        System.out.println("\nHighest Scoring Student:");
        highest.displayDetails();

        System.out.println("\nLowest Scoring Student:");
        lowest.displayDetails();

        System.out.println("============================================");
    }
}
