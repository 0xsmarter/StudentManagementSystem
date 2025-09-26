package com.studentmanagementsystem.model;

public class TimetableEntry {
    private String course;
    private String lecturer;
    private String day;
    private String time;
    private String room;

    public TimetableEntry(String course, String lecturer, String day, String time, String room) {
        this.course = course;
        this.lecturer = lecturer;
        this.day = day;
        this.time = time;
        this.room = room;
    }

    // Getters and setters
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public String getLecturer() { return lecturer; }
    public void setLecturer(String lecturer) { this.lecturer = lecturer; }
    public String getDay() { return day; }
    public void setDay(String day) { this.day = day; }
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }
}