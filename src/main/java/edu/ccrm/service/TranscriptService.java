package edu.ccrm.service;

import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Student;

import java.util.List;

public class TranscriptService {
    private final EnrollmentService enrollmentService;

    public TranscriptService(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    public Transcript generateTranscript(Student student) {
        List<Enrollment> studentEnrollments = enrollmentService.getEnrollmentsForStudent(student);

        double totalPoints = 0;
        int totalCredits = 0;

        for (Enrollment enrollment : studentEnrollments) {
            if (enrollment.getGrade() != null) {
                totalPoints += enrollment.getGrade().getGradePoint() * enrollment.getCourse().getCredits();
                totalCredits += enrollment.getCourse().getCredits();
            }
        }

        double gpa = (totalCredits == 0) ? 0.0 : totalPoints / totalCredits;

        return new Transcript(student, studentEnrollments, gpa);
    }
}