package edu.ccrm.service;

import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Student;

import java.util.List;

public class Transcript {
    private final Student student;
    private final List<Enrollment> enrollments;
    private final double gpa;

    public Transcript(Student student, List<Enrollment> enrollments, double gpa) {
        this.student = student;
        this.enrollments = enrollments;
        this.gpa = gpa;
    }

    public void print() {
        System.out.println("========================================");
        System.out.println("           TRANSCRIPT");
        System.out.println("========================================");
        student.printProfile();
        System.out.println("----------------------------------------");
        System.out.println("Courses & Grades:");
        for (Enrollment e : enrollments) {
            System.out.printf("%-10s %-20s %-5s %-5s%n",
                    e.getCourse().getCode(),
                    e.getCourse().getTitle(),
                    e.getCourse().getCredits() + "cr",
                    e.getGrade() != null ? e.getGrade() : "N/A");
        }
        System.out.println("----------------------------------------");
        System.out.printf("GPA: %.2f%n", gpa);
        System.out.println("========================================");
    }

    @Override
    public String toString() {
        // A simple toString for logging or other non-display purposes
        return "Transcript for " + student.getFullName() + " (GPA: " + String.format("%.2f", gpa) + ")";
    }
}