package app;

import model.Student;
import service.StudentManager;
import service.RecordActions;

import java.util.List;
import java.util.Scanner;

/**
 * Entry point and user interface for the Student Management System.
 */
public class StudentApp {
    private final RecordActions manager;
    private final Scanner sc;

    public StudentApp() {
        this.manager = new StudentManager();
        this.sc = new Scanner(System.in);
    }

    private void addStudentUI() {
        System.out.println("\n-- Add Student --");
        try {
            System.out.print("Enter Roll No (int): ");
            int roll = sc.nextInt();
            sc.nextLine(); // consume newline
            if (manager.searchStudent(roll) != null) {
                System.out.println("❌ Duplicate roll number! Student not added.");
                return;
            }
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            System.out.print("Enter Course: ");
            String course = sc.nextLine();
            System.out.print("Enter Marks (0 - 100): ");
            double marks = sc.nextDouble();
            sc.nextLine();

            if (marks < 0 || marks > 100) {
                System.out.println("⚠️ Invalid marks. Please enter 0 - 100. Setting marks to 0.");
                marks = 0.0;
            }

            Student s = new Student(roll, name, email, course, marks);
            boolean added = manager.addStudent(s);
            if (added) System.out.println("✅ Student added successfully.");
            else System.out.println("❌ Could not add student (duplicate).");
        } catch (Exception e) {
            System.out.println("⚠️ Input error. Please try again.");
            sc.nextLine(); // clear bad input
        }
    }

    private void deleteStudentUI() {
        System.out.print("\nEnter Roll No to delete: ");
        int roll = sc.nextInt();
        sc.nextLine();
        boolean deleted = manager.deleteStudent(roll);
        if (deleted) System.out.println("✅ Student deleted.");
        else System.out.println("❌ Student not found.");
    }

    private void updateStudentUI() {
        System.out.print("\nEnter Roll No to update: ");
        int roll = sc.nextInt();
        sc.nextLine();
        Student existing = manager.searchStudent(roll);
        if (existing == null) {
            System.out.println("❌ Student not found.");
            return;
        }
        System.out.println("Existing record:");
        existing.displayInfo(true);

        try {
            System.out.print("Enter new Name (leave blank to keep): ");
            String name = sc.nextLine();
            if (name.isBlank()) name = existing.getName();

            System.out.print("Enter new Email (leave blank to keep): ");
            String email = sc.nextLine();
            if (email.isBlank()) email = existing.getEmail();

            System.out.print("Enter new Course (leave blank to keep): ");
            String course = sc.nextLine();
            if (course.isBlank()) course = existing.getCourse();

            System.out.print("Enter new Marks (-1 to keep): ");
            double marks = sc.nextDouble();
            sc.nextLine();
            if (marks < 0) marks = existing.getMarks();
            if (marks < 0 || marks > 100) {
                System.out.println("⚠️ Invalid marks. Keeping previous marks.");
                marks = existing.getMarks();
            }

            Student updated = new Student(roll, name, email, course, marks);
            boolean ok = manager.updateStudent(roll, updated);
            if (ok) System.out.println("✅ Student updated.");
            else System.out.println("❌ Update failed.");
        } catch (Exception e) {
            System.out.println("⚠️ Input error. Update aborted.");
            sc.nextLine();
        }
    }

    private void searchStudentUI() {
        System.out.print("\nEnter Roll No to search: ");
        int roll = sc.nextInt();
        sc.nextLine();
        Student s = manager.searchStudent(roll);
        if (s == null) {
            System.out.println("❌ Student not found.");
        } else {
            // Demonstrate polymorphism: reference as Person (Person p = s) then call displayInfo()
            System.out.println("\n-- Student Found --");
            s.displayInfo(); // overridden method
        }
    }

    private void viewAllUI() {
        System.out.println("\nView all students:");
        System.out.println("1. Detailed view");
        System.out.println("2. Brief view");
        System.out.print("Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        if (choice == 1) {
            ((StudentManager) manager).viewAllStudents(true); // cast to use overloaded method
        } else {
            ((StudentManager) manager).viewAllStudents(false);
        }
    }

    public void run() {
        int choice = 0;
        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Update Student");
            System.out.println("4. Search Student");
            System.out.println("5. View All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } catch (Exception e) {
                System.out.println("⚠️ Invalid input, please enter numeric choice.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> addStudentUI();
                case 2 -> deleteStudentUI();
                case 3 -> updateStudentUI();
                case 4 -> searchStudentUI();
                case 5 -> viewAllUI();
                case 6 -> System.out.println("👋 Exiting. Goodbye!");
                default -> System.out.println("❌ Invalid choice, try again.");
            }
        } while (choice != 6);
    }

    public static void main(String[] args) {
        StudentApp app = new StudentApp();
        app.run();
    }
}
