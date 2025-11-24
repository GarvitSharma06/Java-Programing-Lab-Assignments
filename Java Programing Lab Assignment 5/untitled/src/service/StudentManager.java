package service;

import model.Student;
import java.util.*;
import java.util.stream.Collectors;

public class StudentManager implements RecordActions {

    private Map<Integer, Student> map;    // rollNo → Student
    private List<Student> list;           // store list for order

    public StudentManager() {
        this.map = new HashMap<>();
        this.list = new ArrayList<>();
    }

    public StudentManager(List<Student> initial) {
        this();
        for (Student s : initial) {
            if (s != null) {
                map.put(s.getRollNo(), s);
                list.add(s);
            }
        }
    }

    @Override
    public void addStudent(Student s) throws Exception {
        if (map.containsKey(s.getRollNo()))
            throw new Exception("Duplicate roll number!");
        map.put(s.getRollNo(), s);
        list.add(s);
    }

    @Override
    public boolean deleteStudentByName(String name) {
        boolean removed = list.removeIf(st -> st.getName().equalsIgnoreCase(name));
        if (removed) {
            map = list.stream().collect(Collectors.toMap(
                    Student::getRollNo, st -> st, (a,b) -> a
            ));
        }
        return removed;
    }

    @Override
    public Student searchStudentByName(String name) {
        for (Student s : list) {
            if (s.getName().equalsIgnoreCase(name))
                return s;
        }
        return null;
    }

    @Override
    public List<Student> viewAllStudents() {
        return list;
    }

    public void sortByMarksDesc() {
        list.sort((a, b) -> Double.compare(b.getMarks(), a.getMarks()));
    }
}
