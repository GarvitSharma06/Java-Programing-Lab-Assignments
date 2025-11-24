package service;

import model.Student;
import java.util.List;

public interface RecordActions {
    void addStudent(Student s) throws Exception;
    boolean deleteStudentByName(String name);
    Student searchStudentByName(String name);
    List<Student> viewAllStudents();
}
