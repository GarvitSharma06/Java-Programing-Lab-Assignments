// Project: Student Record Management System
// Course: Java Programming Lab Assignment 1
// Instructor: Dr. Manish Kumar
// Student: [Your Name]
// Date: [Submission Date]

import java.util.Scanner;

public class Student {
    private int rollNo;
    private String name;
    private String course;
    private double marks;
    private char grade;

    // Default Constructor
    public Student() {
        this.rollNo = 0;
        this.name = "";
        this.course = "";
        this.marks = 0.0;
        this.grade = ' ';
    }

    // Parameterized Constructor
    public Student(int rollNo, String name, String course, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    // Method to take input from user
    public void inputDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Course: ");
        course = sc.nextLine();
        System.out.print("Enter Marks: ");
        marks = sc.nextDouble();

        // Validate marks
        if (marks < 0 || marks > 100) {
            System.out.println("❌ Invalid marks! Setting marks to 0.");
            marks = 0;
        }

        calculateGrade();
    }

    // Method to calculate grade
    public void calculateGrade() {
        if (marks >= 85) grade = 'A';
        else if (marks >= 70) grade = 'B';
        else if (marks >= 50) grade = 'C';
        else if (marks >= 35) grade = 'D';
        else grade = 'F';
    }

    // Method to display student details
    public void displayDetails() {
        System.out.println("------------------------------------");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("------------------------------------");
    }
}
