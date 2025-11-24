// Project: Student Record Management System
// Description: Menu-driven program to manage student data using OOP concepts.

import java.util.Scanner;

public class StudentManagement {
    private static final int MAX_STUDENTS = 100;
    private Student[] students = new Student[MAX_STUDENTS];
    private int studentCount = 0;
    private Scanner sc = new Scanner(System.in);

    // Method to add a new student
    public void addStudent() {
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("❌ Cannot add more students. Limit reached!");
            return;
        }

        Student s = new Student();
        s.inputDetails();
        students[studentCount++] = s;
        System.out.println("✅ Student added successfully!");
    }

    // Method to display all students
    public void displayAllStudents() {
        if (studentCount == 0) {
            System.out.println("⚠️ No student records available.");
            return;
        }

        System.out.println("\n===== Student Records =====");
        for (int i = 0; i < studentCount; i++) {
            students[i].displayDetails();
        }
    }

    // Menu-driven system
    public void menu() {
        int choice;
        do {
            System.out.println("\n===== Student Record Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> displayAllStudents();
                case 3 -> System.out.println("👋 Exiting the application. Goodbye!");
                default -> System.out.println("❌ Invalid choice! Please try again.");
            }
        } while (choice != 3);
    }

    // Main method
    public static void main(String[] args) {
        StudentManagement sm = new StudentManagement();
        sm.menu();
    }
}
