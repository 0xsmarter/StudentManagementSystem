package com.studentmanagementsystem.model;

public class Student {
    private String id;
    private String name;
    private String email;
    private String course;
    private String attendance;

    public Student(String id, String name, String email, String course, String attendance) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.attendance = attendance;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public String getAttendance() { return attendance; }
    public void setAttendance(String attendance) { this.attendance = attendance; }
}