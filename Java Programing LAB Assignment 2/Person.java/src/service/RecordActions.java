package service;

import model.Student;
import java.util.List;

/**
 * Interface declaring CRUD operations for student records.
 */
public interface RecordActions {
    boolean addStudent(Student student);                // returns false if duplicate
    boolean deleteStudent(int rollNo);
    boolean updateStudent(int rollNo, Student updated); // returns true if updated
    Student searchStudent(int rollNo);
    List<Student> viewAllStudents();
}
