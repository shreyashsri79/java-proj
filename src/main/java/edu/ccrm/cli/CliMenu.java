package edu.ccrm.cli;

import edu.ccrm.domain.*;
import edu.ccrm.service.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class CliMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final StudentService studentService = new StudentService();
    private final CourseService courseService = new CourseService();
    private final EnrollmentService enrollmentService = new EnrollmentService();
    private final TranscriptService transcriptService = new TranscriptService(enrollmentService);
    // Will add IO services later

    public void displayMenu() {
        System.out.println("\n===== Campus Course & Records Manager (CCRM) =====");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Courses");
        System.out.println("3. Manage Enrollments & Grades");
        System.out.println("4. View Reports");
        System.out.println("5. File Operations");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    public void run() {
        // Pre-load some data for demonstration
        addSampleData();

        int choice;
        do {
            displayMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        manageStudents();
                        break;
                    case 2:
                        manageCourses();
                        break;
                    case 3:
                        manageEnrollments();
                        break;
                    case 4:
                        viewReports();
                        break;
                    case 5:
                        // To be implemented
                        System.out.println("File Operations coming soon.");
                        break;
                    case 0:
                        System.out.println("Exiting application. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                choice = -1;
            }
        } while (choice != 0);
    }

    private void manageStudents() {
        // Student management logic
        System.out.println("\n--- Manage Students ---");
        System.out.println("1. Add Student");
        System.out.println("2. List All Students");
        System.out.println("3. View Student Profile");
        System.out.println("4. Deactivate Student");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                addStudent();
                break;
            case "2":
                listAllStudents();
                break;
            case "3":
                viewStudentProfile();
                break;
            case "4":
                deactivateStudent();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void addStudent() {
        try {
            System.out.print("Enter Full Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
            LocalDate dob = LocalDate.parse(scanner.nextLine());
            System.out.print("Enter Registration Number: ");
            String regNo = scanner.nextLine();
            Student newStudent = studentService.addStudent(name, email, dob, regNo);
            System.out.println("Student added successfully: " + newStudent);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }

    private void listAllStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- All Students ---");
        students.forEach(System.out::println);
    }
    
    private void viewStudentProfile() {
        System.out.print("Enter student registration number: ");
        String regNo = scanner.nextLine();
        studentService.findStudentByRegNo(regNo)
            .ifPresentOrElse(
                Student::printProfile,
                () -> System.out.println("Student not found.")
            );
    }

    private void deactivateStudent() {
        System.out.print("Enter student registration number to deactivate: ");
        String regNo = scanner.nextLine();
        studentService.deactivateStudent(regNo);
        System.out.println("Student status set to INACTIVE if found.");
    }


    private void manageCourses() {
        System.out.println("\n--- Manage Courses ---");
        System.out.println("1. Add Course");
        System.out.println("2. List All Courses");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                addCourse();
                break;
            case "2":
                listAllCourses();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void addCourse() {
        try {
            System.out.print("Enter Course Code: ");
            String code = scanner.nextLine();
            System.out.print("Enter Course Title: ");
            String title = scanner.nextLine();
            System.out.print("Enter Credits: ");
            int credits = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter Department: ");
            String dept = scanner.nextLine();
            System.out.print("Enter Semester (SPRING, SUMMER, FALL): ");
            Semester semester = Semester.valueOf(scanner.nextLine().toUpperCase());

            Course course = new Course.Builder(code, title)
                    .credits(credits)
                    .department(dept)
                    .semester(semester)
                    .build();
            courseService.addCourse(course);
            System.out.println("Course added successfully: " + course);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input. Please check credits or semester value.");
        }
    }

    private void listAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        System.out.println("\n--- All Courses ---");
        courses.forEach(System.out::println);
    }

    private void manageEnrollments() {
        System.out.println("\n--- Manage Enrollments & Grades ---");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. Record Grade");
        System.out.println("3. View Student Transcript");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                enrollStudentInCourse();
                break;
            case "2":
                recordGradeForStudent();
                break;
            case "3":
                viewStudentTranscript();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void enrollStudentInCourse() {
        System.out.print("Enter student registration number: ");
        String regNo = scanner.nextLine();
        System.out.print("Enter course code: ");
        String courseCode = scanner.nextLine();

        studentService.findStudentByRegNo(regNo).ifPresent(student -> {
            courseService.findCourseByCode(courseCode).ifPresent(course -> {
                try {
                    enrollmentService.enrollStudent(student, course);
                    System.out.println("Enrollment successful.");
                } catch (DuplicateEnrollmentException | MaxCreditLimitExceededException e) {
                    System.err.println("Enrollment failed: " + e.getMessage());
                }
            });
        });
    }

    private void recordGradeForStudent() {
        try {
            System.out.print("Enter student registration number: ");
            String regNo = scanner.nextLine();
            System.out.print("Enter course code: ");
            String courseCode = scanner.nextLine();
            System.out.print("Enter Grade (S, A, B, C, D, E, F): ");
            Grade grade = Grade.valueOf(scanner.nextLine().toUpperCase());

            studentService.findStudentByRegNo(regNo).ifPresent(student -> {
                courseService.findCourseByCode(courseCode).ifPresent(course -> {
                    enrollmentService.recordGrade(student, course, grade);
                    System.out.println("Grade recorded successfully.");
                });
            });
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid grade entered.");
        }
    }

    private void viewStudentTranscript() {
        System.out.print("Enter student registration number: ");
        String regNo = scanner.nextLine();
        studentService.findStudentByRegNo(regNo).ifPresent(student -> {
            Transcript transcript = transcriptService.generateTranscript(student);
            transcript.print();
        });
    }

    private void viewReports() {
        System.out.println("\n--- Reports ---");
        System.out.println("1. Search courses by department");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();
        if ("1".equals(choice)) {
            searchCoursesByDept();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private void searchCoursesByDept() {
        System.out.print("Enter department name: ");
        String dept = scanner.nextLine();
        List<Course> courses = courseService.filterCoursesByDepartment(dept);
        System.out.println("\n--- Courses in " + dept + " ---");
        if (courses.isEmpty()) {
            System.out.println("No courses found for this department.");
        } else {
            courses.forEach(System.out::println);
        }
    }

    private void addSampleData() {
        // Add a student
        studentService.addStudent("Shreyash Neeraj", "shreyash@example.com", LocalDate.of(2000, 5, 15), "S001");

        // Add a course
        Course javaCourse = new Course.Builder("CS101", "Intro to Java")
                .credits(3)
                .department("Computer Science")
                .semester(Semester.FALL)
                .build();
        courseService.addCourse(javaCourse);
        
        Course pythonCourse = new Course.Builder("CS102", "Intro to Python")
                .credits(3)
                .department("Computer Science")
                .semester(Semester.FALL)
                .build();
        courseService.addCourse(pythonCourse);

        System.out.println("Sample data loaded.");
    }
}
