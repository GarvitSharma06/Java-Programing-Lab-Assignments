import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String DATA_FILE = "students.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Load students
        List<Student> loaded = FileUtil.loadStudents(DATA_FILE);
        StudentManager manager = new StudentManager(loaded);

        System.out.println("Loaded students from file:");
        if (loaded.isEmpty()) {
            System.out.println("(no students loaded)");
        } else {
            manager.displayAll();
        }

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": // Add Student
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
                            System.out.println("Marks must be between 0 and 100.");
                            break;
                        }

                        Student s = new Student(roll, name, email, course, marks);
                        manager.addStudent(s);
                        System.out.println("Student added.");
                    } catch (NumberFormatException nfe) {
                        System.out.println("Invalid numeric input. Student not added.");
                    }
                    break;

                case "2": // View All Students
                    System.out.println("\nAll Students:");
                    manager.displayAll();
                    break;

                case "3": // Search by Name
                    System.out.print("Enter name to search: ");
                    String qname = sc.nextLine().trim();
                    Student found = manager.searchByName(qname);
                    if (found != null) {
                        System.out.println("Found student:");
                        System.out.println(found);
                    } else {
                        System.out.println("Student not found by that name.");
                    }
                    break;

                case "4": // Delete by Name
                    System.out.print("Enter name to delete: ");
                    String dname = sc.nextLine().trim();
                    boolean removed = manager.deleteByName(dname);
                    System.out.println(removed ? "Student(s) deleted." : "No student found with that name.");
                    break;

                case "5": // Sort by Marks
                    manager.sortByMarksDescending();
                    System.out.println("Sorted Student List by Marks (Descending):");
                    manager.displayAll();
                    break;

                case "6": // Save and Exit
                    boolean ok = FileUtil.saveStudents(DATA_FILE, manager.getAllStudents());
                    if (ok) System.out.println("Saved to " + DATA_FILE);
                    else System.out.println("Failed to save data.");
                    running = false;
                    break;

                case "7": // Extra: File attributes and random read demo
                    FileUtil.printFileAttributes(DATA_FILE);
                    System.out.print("Enter byte position to read (or blank to skip): ");
                    String posStr = sc.nextLine().trim();
                    if (!posStr.isEmpty()) {
                        try {
                            long pos = Long.parseLong(posStr);
                            String line = FileUtil.readLineAt(DATA_FILE, pos);
                            System.out.println("Line at/after position " + pos + ": " + line);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid position.");
                        }
                    }
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }

        System.out.println("Program terminated.");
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
        System.out.println("7. File attributes & Random read demo (optional)");
    }
}
