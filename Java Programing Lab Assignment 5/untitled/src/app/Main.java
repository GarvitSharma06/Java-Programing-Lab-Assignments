package app;

import model.Student;
import service.StudentManager;
import util.FileUtil;
import util.Loader;
import service.StudentNotFoundException;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String DATA_FILE = "students.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Load
        List<Student> loaded = FileUtil.load(DATA_FILE);
        StudentManager manager = new StudentManager(loaded);

        System.out.println("Loaded students from file:");
        if (loaded.isEmpty()) System.out.println("(no students loaded)");
        else manager.viewAllStudents().forEach(Student::displayInfo);

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": // Add
                    try {
                        System.out.print("Enter Roll No: ");
                        Integer roll = Integer.valueOf(sc.nextLine().trim());
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine().trim();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine().trim();
                        System.out.print("Enter Course: ");
                        String course = sc.nextLine().trim();
                        System.out.print("Enter Marks: ");
                        Double marks = Double.valueOf(sc.nextLine().trim());
                        if (marks < 0 || marks > 100) {
                            System.out.println("Marks should be 0-100.");
                            break;
                        }
                        Student s = new Student(roll, name, email, course, marks);

                        // Loader thread demonstration
                        Thread loader = new Thread(new Loader("Adding"));
                        loader.start();
                        loader.join();

                        manager.addStudent(s);
                        System.out.println("Student added.");
                    } catch (NumberFormatException nfe) {
                        System.out.println("Invalid number input.");
                    } catch (Exception ex) {
                        System.out.println("Error: " + ex.getMessage());
                    }
                    break;

                case "2": // View all
                    System.out.println("All Students:");
                    manager.viewAllStudents().forEach(Student::displayInfo);
                    break;

                case "3": // Search by name
                    System.out.print("Enter name to search: ");
                    String q = sc.nextLine().trim();
                    Student found = manager.searchStudentByName(q);
                    if (found != null) {
                        System.out.println("Student Info:");
                        found.displayInfo();
                    } else System.out.println("Not found.");
                    break;

                case "4": // Delete by name
                    System.out.print("Enter name to delete: ");
                    String del = sc.nextLine().trim();
                    boolean removed = manager.deleteStudentByName(del);
                    System.out.println(removed ? "Student(s) deleted." : "No matching student.");
                    break;

                case "5": // Sort by marks (desc)
                    manager.sortByMarksDesc();
                    System.out.println("Sorted Student List by Marks (Desc):");
                    manager.viewAllStudents().forEach(Student::displayInfo);
                    break;

                case "6": // Save & Exit
                    Thread saver = new Thread(new Loader("Saving"));
                    try {
                        saver.start();
                        saver.join();
                    } catch (InterruptedException e) { /* ignored */ }
                    boolean ok = FileUtil.save(DATA_FILE, manager.viewAllStudents());
                    System.out.println(ok ? "Saved and exiting." : "Save failed but exiting.");
                    running = false;
                    break;

                case "7": // extra: random read demo
                    System.out.print("Enter byte position to read: ");
                    try {
                        long pos = Long.parseLong(sc.nextLine().trim());
                        String line = FileUtil.readLineAt(DATA_FILE, pos);
                        System.out.println("Line: " + line);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid position.");
                    }
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("===== Capstone Student Menu =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search by Name");
        System.out.println("4. Delete by Name");
        System.out.println("5. Sort by Marks");
        System.out.println("6. Save and Exit");
        System.out.println("7. File attributes / Random read demo (optional)");
    }
}
