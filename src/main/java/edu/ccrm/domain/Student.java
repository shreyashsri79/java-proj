package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private String regNo;
    private StudentStatus status;
    private List<Course> enrolledCourses;

    public Student(int id, String fullName, String email, LocalDate dateOfBirth, String regNo) {
        super(id, fullName, email, dateOfBirth);
        this.regNo = regNo;
        this.status = StudentStatus.ACTIVE;
        this.enrolledCourses = new ArrayList<>();
    }

    // Getters and Setters
    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void enrollCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    public void unenrollCourse(Course course) {
        enrolledCourses.remove(course);
    }

    @Override
    public void printProfile() {
        System.out.println("Student Profile:");
        System.out.println("ID: " + getId());
        System.out.println("Reg No: " + regNo);
        System.out.println("Full Name: " + getFullName());
        System.out.println("Email: " + getEmail());
        System.out.println("Status: " + status);
        System.out.println("Date of Birth: " + getDateOfBirth());
    }

    @Override
    public String toString() {
        return "Student{" +
                "regNo='" + regNo + "\'" +
                ", status=" + status +
                "} " + super.toString();
    }

    public enum StudentStatus {
        ACTIVE,
        INACTIVE,
        GRADUATED
    }
}