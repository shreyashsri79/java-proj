package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;
import edu.ccrm.domain.Semester;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EnrollmentService {
    private final List<Enrollment> enrollments = new ArrayList<>();
    private static final int MAX_CREDITS_PER_SEMESTER = 18;

    public void enrollStudent(Student student, Course course) throws DuplicateEnrollmentException, MaxCreditLimitExceededException {
        // Check for duplicate enrollment
        boolean isAlreadyEnrolled = enrollments.stream()
                .anyMatch(e -> e.getStudent().equals(student) && e.getCourse().equals(course));
        if (isAlreadyEnrolled) {
            throw new DuplicateEnrollmentException("Student " + student.getFullName() + " is already enrolled in " + course.getTitle());
        }

        // Check for credit limit
        int currentCredits = getCreditsForStudentInSemester(student, course.getSemester());
        if (currentCredits + course.getCredits() > MAX_CREDITS_PER_SEMESTER) {
            throw new MaxCreditLimitExceededException("Cannot enroll. Exceeds max credit limit of " + MAX_CREDITS_PER_SEMESTER + " for the semester.");
        }

        Enrollment enrollment = new Enrollment(student, course);
        enrollments.add(enrollment);
        student.enrollCourse(course);
    }

    public void unenrollStudent(Student student, Course course) {
        enrollments.removeIf(e -> e.getStudent().equals(student) && e.getCourse().equals(course));
        student.unenrollCourse(course);
    }

    public void recordGrade(Student student, Course course, Grade grade) {
        enrollments.stream()
                .filter(e -> e.getStudent().equals(student) && e.getCourse().equals(course))
                .findFirst()
                .ifPresent(e -> e.setGrade(grade));
    }

    public List<Enrollment> getEnrollmentsForStudent(Student student) {
        return enrollments.stream()
                .filter(e -> e.getStudent().equals(student))
                .collect(Collectors.toList());
    }

    private int getCreditsForStudentInSemester(Student student, Semester semester) {
        return enrollments.stream()
                .filter(e -> e.getStudent().equals(student) && e.getCourse().getSemester().equals(semester))
                .mapToInt(e -> e.getCourse().getCredits())
                .sum();
    }
}
