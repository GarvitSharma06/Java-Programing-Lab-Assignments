package model;

/**
 * Student class extends Person.
 * Demonstrates method overriding (displayInfo) and method overloading (displayInfo variants).
 */
public class Student extends model.Person {
    private int rollNo;
    private String course;
    private double marks;
    private char grade;

    // Default constructor
    public Student() {
        super();
        this.rollNo = 0;
        this.course = "";
        this.marks = 0.0;
        this.grade = 'F';
    }

    // Parameterized constructor
    public Student(int rollNo, String name, String email, String course, double marks) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    // Overloaded constructor (demonstrating method overloading in constructors)
    public Student(int rollNo, String name, String course) {
        super(name, "");
        this.rollNo = rollNo;
        this.course = course;
        this.marks = 0.0;
        this.grade = 'F';
    }

    // Calculate grade based on marks
    public void calculateGrade() {
        if (marks >= 85) grade = 'A';
        else if (marks >= 70) grade = 'B';
        else if (marks >= 50) grade = 'C';
        else if (marks >= 35) grade = 'D';
        else grade = 'F';
    }

    // Override abstract method from Person
    @Override
    public void displayInfo() {
        System.out.println("Student Info:");
        System.out.println(" Roll No: " + rollNo);
        System.out.println(" Name   : " + name);
        System.out.println(" Email  : " + email);
        System.out.println(" Course : " + course);
        System.out.println(" Marks  : " + marks);
        System.out.println(" Grade  : " + grade);
    }

    // Overloaded displayInfo - brief view (method overloading)
    public void displayInfo(boolean brief) {
        if (brief) {
            System.out.println("Student (brief): RollNo=" + rollNo + ", Name=" + name + ", Course=" + course);
        } else {
            displayInfo(); // call full display
        }
    }

    // Another overloaded version - only basic details
    public void displayInfo(String header) {
        System.out.println(header);
        displayInfo();
    }

    // Getters & Setters
    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
        calculateGrade();
    }

    public char getGrade() {
        return grade;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // toString for convenient printing
    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", course='" + course + '\'' +
                ", marks=" + marks +
                ", grade=" + grade +
                '}';
    }
}
