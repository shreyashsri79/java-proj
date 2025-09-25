package edu.ccrm.service;

import edu.ccrm.domain.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentService {
    private final List<Student> students = new ArrayList<>();
    private int lastId = 0;

    public Student addStudent(String fullName, String email, java.time.LocalDate dateOfBirth, String regNo) {
        Student student = new Student(++lastId, fullName, email, dateOfBirth, regNo);
        students.add(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Optional<Student> findStudentByRegNo(String regNo) {
        return students.stream()
                .filter(s -> s.getRegNo().equalsIgnoreCase(regNo))
                .findFirst();
    }

    public void updateStudent(Student student) {
        // In a real app, you'd find the student by ID and update fields.
        // For this simple in-memory version, the object reference is updated.
    }

    public void deactivateStudent(String regNo) {
        findStudentByRegNo(regNo).ifPresent(s -> s.setStatus(Student.StudentStatus.INACTIVE));
    }
}