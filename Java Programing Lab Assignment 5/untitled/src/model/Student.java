package model;

public class Student extends Person {
    private Integer rollNo;
    private String course;
    private Double marks;
    private String grade;

    public Student() {}

    public Student(Integer rollNo, String name, String email, String course, Double marks) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    public void calculateGrade() {
        if (marks >= 90) grade = "A";
        else if (marks >= 75) grade = "B";
        else if (marks >= 60) grade = "C";
        else grade = "D";
    }

    @Override
    public void displayInfo() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }

    // CSV functions
    public String toCsv() {
        return String.format("%d,%s,%s,%s,%.2f", rollNo, name, email, course, marks);
    }

    public static Student fromCsv(String csv) {
        String[] p = csv.split(",");
        return new Student(Integer.parseInt(p[0]), p[1], p[2], p[3], Double.parseDouble(p[4]));
    }

    public Integer getRollNo() { return rollNo; }
    public Double getMarks() { return marks; }
}
