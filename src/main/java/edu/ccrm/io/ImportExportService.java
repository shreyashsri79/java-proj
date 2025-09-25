package edu.ccrm.io;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.Student;
import edu.ccrm.service.StudentService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.stream.Collectors;

public class ImportExportService {
    private final StudentService studentService;
    private final Path dataDir = AppConfig.getInstance().getDataDirectory();

    public ImportExportService(StudentService studentService) {
        this.studentService = studentService;
    }

    public void exportStudentsToCsv() throws IOException {
        if (Files.notExists(dataDir)) {
            Files.createDirectories(dataDir);
        }
        Path filePath = dataDir.resolve("students_export.csv");

        List<Student> students = studentService.getAllStudents();
        List<String> lines = students.stream()
                .map(s -> String.join(",",
                        String.valueOf(s.getId()),
                        s.getRegNo(),
                        s.getFullName(),
                        s.getEmail(),
                        s.getStatus().toString(),
                        s.getDateOfBirth().toString()))
                .collect(Collectors.toList());

        // Add header
        lines.add(0, "ID,RegNo,FullName,Email,Status,DateOfBirth");

        Files.write(filePath, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        System.out.println("Successfully exported " + students.size() + " students to " + filePath);
    }
}