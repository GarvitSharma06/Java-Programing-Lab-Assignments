interface RecordActions {
    void addStudent(Student s);
    Student getStudent(Integer rollNo) throws StudentNotFoundException;
}
