package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Instructor;
import edu.ccrm.domain.Semester;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CourseService {
    private final List<Course> courses = new ArrayList<>();

    public Course addCourse(Course course) {
        courses.add(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public Optional<Course> findCourseByCode(String code) {
        return courses.stream()
                .filter(c -> c.getCode().equalsIgnoreCase(code))
                .findFirst();
    }

    public List<Course> searchCoursesByInstructor(Instructor instructor) {
        return courses.stream()
                .filter(c -> c.getInstructor() != null && c.getInstructor().equals(instructor))
                .collect(Collectors.toList());
    }

    public List<Course> filterCoursesByDepartment(String department) {
        return courses.stream()
                .filter(c -> c.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    public List<Course> filterCoursesBySemester(Semester semester) {
        return courses.stream()
                .filter(c -> c.getSemester().equals(semester))
                .collect(Collectors.toList());
    }
}