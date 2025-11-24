import java.util.*;

class StudentManager implements RecordActions {

    private HashMap<Integer, Student> database = new HashMap<>();

    @Override
    public void addStudent(Student s) {
        database.put(s.rollNo, s);
    }

    @Override
    public Student getStudent(Integer rollNo) throws StudentNotFoundException {
        if (!database.containsKey(rollNo)) {
            throw new StudentNotFoundException("Student with Roll No " + rollNo + " not found!");
        }
        return database.get(rollNo);
    }
}
