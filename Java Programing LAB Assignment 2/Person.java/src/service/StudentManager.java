package service;

import model.Student;

import java.util.*;

/**
 * StudentManager implements RecordActions.
 * Uses both a Map (for quick lookup / duplicate prevention) and a List (to preserve insertion order).
 */
public class StudentManager implements RecordActions {
    private final Map<Integer, Student> studentsMap;
    private final List<Student> studentsList;

    public StudentManager() {
        this.studentsMap = new HashMap<>();
        this.studentsList = new ArrayList<>();
    }

    /**
     * Adds a student if roll number is not duplicate.
     * Returns true if added, false if duplicate rollNo exists.
     */
    @Override
    public boolean addStudent(Student student) {
        int roll = student.getRollNo();
        if (studentsMap.containsKey(roll)) {
            return false; // duplicate
        }
        studentsMap.put(roll, student);
        studentsList.add(student);
        return true;
    }

    /**
     * Deletes a student by rollNo.
     */
    @Override
    public boolean deleteStudent(int rollNo) {
        Student removed = studentsMap.remove(rollNo);
        if (removed != null) {
            // remove from list
            studentsList.removeIf(s -> s.getRollNo() == rollNo);
            return true;
        }
        return false;
    }

    /**
     * Update student record by rollNo. The 'updated' Student's rollNo should match the rollNo param.
     * Returns true if updated, false if not found.
     */
    @Override
    public boolean updateStudent(int rollNo, Student updated) {
        if (!studentsMap.containsKey(rollNo)) {
            return false;
        }
        // keep insertion order - replace in Map and in List at same position
        studentsMap.put(rollNo, updated);

        for (int i = 0; i < studentsList.size(); i++) {
            if (studentsList.get(i).getRollNo() == rollNo) {
                studentsList.set(i, updated);
                break;
            }
        }
        return true;
    }

    /**
     * Search student by rollNo
     */
    @Override
    public Student searchStudent(int rollNo) {
        return studentsMap.get(rollNo);
    }

    /**
     * View all students (returns copy to protect internal list)
     */
    @Override
    public List<Student> viewAllStudents() {
        return new ArrayList<>(studentsList);
    }

    /**
     * Overloaded helper: viewAllStudents with a 'detailed' flag.
     */
    public void viewAllStudents(boolean detailed) {
        if (studentsList.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        for (Student s : studentsList) {
            if (detailed) s.displayInfo();
            else s.displayInfo(true); // brief
        }
    }

    /**
     * Provide a small summary (overrides Object.toString()) - demonstrates method overriding (different context).
     */
    @Override
    public String toString() {
        return "StudentManager{totalStudents=" + studentsList.size() + "}";
    }
}
