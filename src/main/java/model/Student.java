package model;

public class Student {
    private int id;
    private String name;
    private String subject;
    private double grade;

    public Student(int id, String name, String subject, double grade) {
        this.id = id;
        this.name = name;
        this.subject = subject;
        this.grade = grade;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSubject() { return subject; }
    public double getGrade() { return grade; }
}
