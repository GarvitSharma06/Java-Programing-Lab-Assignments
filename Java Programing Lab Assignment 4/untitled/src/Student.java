import java.io.Serializable;

public class Student implements Serializable {
    private Integer rollNo;
    private String name;
    private String email;
    private String course;
    private Double marks;

    public Student(Integer rollNo, String name, String email, String course, Double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
    }

    public Integer getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
    public Double getMarks() { return marks; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setCourse(String course) { this.course = course; }
    public void setMarks(Double marks) { this.marks = marks; }

    public String getGrade() {
        if (marks == null) return "N/A";
        if (marks >= 90) return "A";
        if (marks >= 75) return "B";
        if (marks >= 60) return "C";
        return "D";
    }

    // CSV representation: rollNo,name,email,course,marks
    public String toCsv() {
        return String.format("%d,%s,%s,%s,%.2f", rollNo, escape(name), escape(email), escape(course), marks);
    }

    public static Student fromCsv(String csvLine) {
        // simple CSV split (no complex quoting)
        String[] parts = csvLine.split(",", -1);
        if (parts.length < 5) return null;
        try {
            Integer r = Integer.valueOf(parts[0].trim());
            String n = unescape(parts[1].trim());
            String e = unescape(parts[2].trim());
            String c = unescape(parts[3].trim());
            Double m = Double.valueOf(parts[4].trim());
            return new Student(r, n, e, c, m);
        } catch (Exception ex) {
            return null;
        }
    }

    private static String escape(String s) {
        return s == null ? "" : s.replace(",", "\\,");
    }
    private static String unescape(String s) {
        return s == null ? "" : s.replace("\\,", ",");
    }

    @Override
    public String toString() {
        return "Roll No: " + rollNo + "\n" +
                "Name: " + name + "\n" +
                "Email: " + email + "\n" +
                "Course: " + course + "\n" +
                "Marks: " + marks + "\n" +
                "Grade: " + getGrade() + "\n";
    }
}
