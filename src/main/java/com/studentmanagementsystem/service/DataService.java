package com.studentmanagementsystem.service;

import com.studentmanagementsystem.model.Student;
import com.studentmanagementsystem.model.Lecturer;
import com.studentmanagementsystem.model.TimetableEntry;
import java.util.ArrayList;
import java.util.List;

public class DataService {
    private List<Student> students = new ArrayList<>();
    private List<Lecturer> lecturers = new ArrayList<>();
    private List<TimetableEntry> timetable = new ArrayList<>();

    public void addStudent(Student student) { students.add(student); }
    public void updateStudent(Student student) {
        students.removeIf(s -> s.getId().equals(student.getId()));
        students.add(student);
    }
    public void deleteStudent(String id) { students.removeIf(s -> s.getId().equals(id)); }
    public List<Student> getStudents() { return students; }

    public void addLecturer(Lecturer lecturer) { lecturers.add(lecturer); }
    public void updateLecturer(Lecturer lecturer) {
        lecturers.removeIf(l -> l.getId().equals(lecturer.getId()));
        lecturers.add(lecturer);
    }
    public void deleteLecturer(String id) { lecturers.removeIf(l -> l.getId().equals(id)); }
    public List<Lecturer> getLecturers() { return lecturers; }

    public void addTimetableEntry(TimetableEntry entry) { timetable.add(entry); }
    public List<TimetableEntry> getTimetable() { return timetable; }
}