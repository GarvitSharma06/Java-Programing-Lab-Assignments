import java.util.*;

public class LabAssignment3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        try {
            System.out.print("Enter Roll No (Integer): ");
            Integer rollNo = Integer.valueOf(sc.nextInt());

            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            Double marks = Double.valueOf(sc.nextDouble());

            if (marks < 0 || marks > 100)
                throw new IllegalArgumentException("Marks must be between 0 and 100!");

            Student s = new Student(rollNo, name, email, course, marks);

            Thread loader = new Thread(new Loader());
            loader.start();
            loader.join();

            manager.addStudent(s);

            Student fetched = manager.getStudent(rollNo);
            fetched.display();

        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Input: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e);

        } finally {
            System.out.println("\nProgram execution completed.");
        }
    }
}
