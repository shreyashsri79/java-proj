# Campus Course & Records Manager (CCRM)

## Project Overview

This project is a console-based Java application for managing students, courses, and records at an educational institute. It provides functionalities for student and course management, enrollment, grading, and file operations.

### How to Run

1.  **Prerequisites:**
    *   Java Development Kit (JDK) 11 or later.
    *   Gradle build tool.

2.  **Build the project:**
    ```bash
    gradle build
    ```

3.  **Run the application:**
    ```bash
    gradle run
    ```

## Evolution of Java

*   **1995:** Java is publicly released by Sun Microsystems.
*   **1998:** J2SE 1.2 (Java 2) is released with major additions like Swing and the Collections Framework.
*   **2004:** J2SE 5.0 (Tiger) is released with generics, annotations, and other significant language features.
*   **2014:** Java SE 8 is released with lambda expressions, the Stream API, and a new Date/Time API.
*   **2018:** Java SE 11 is released as a Long-Term Support (LTS) version.

## Java ME vs SE vs EE

| Feature           | Java ME (Micro Edition)                               | Java SE (Standard Edition)                            | Java EE (Enterprise Edition)                             |
| ----------------- | ----------------------------------------------------- | ----------------------------------------------------- | -------------------------------------------------------- |
| **Target**        | Resource-constrained devices (e.g., mobile phones)    | Desktop applications, servers, and applets            | Large-scale, distributed, and web-based applications     |
| **APIs**          | Limited set of APIs for small-footprint devices       | Core Java APIs (Collections, I/O, Swing, etc.)        | Extends Java SE with APIs for enterprise features        |
| **Use Case**      | Mobile games, embedded systems                        | General-purpose computing                             | Web services, e-commerce, and enterprise applications    |

## JDK/JRE/JVM

*   **JVM (Java Virtual Machine):** An abstract machine that provides a runtime environment in which Java bytecode can be executed. It is platform-dependent.
*   **JRE (Java Runtime Environment):** A software package that contains what is required to run a Java program. It includes the JVM and core Java libraries.
*   **JDK (Java Development Kit):** A superset of the JRE that contains everything needed to develop Java applications, including a compiler, debugger, and other tools.

## Enabling Assertions

To run the application with assertions enabled, use the `-ea` flag:

```bash
java -ea -jar build/libs/ccrm-app-1.0.0.jar
```

## Syllabus Topic Mapping

| Syllabus Topic                  | File/Class/Method                                     |
| ------------------------------- | ----------------------------------------------------- |
| Packages                        | `edu.ccrm.cli`, `edu.ccrm.domain`, etc.               |
| OOP (Encapsulation)             | `Person.java` (private fields, getters/setters)       |
| OOP (Inheritance)               | `Student.java` extends `Person.java`                  |
| OOP (Abstraction)               | `Person.java` (abstract class)                        |
| OOP (Polymorphism)              | `Person.getProfile()`                                 |
| Interfaces                      | (To be implemented)                                   |
| Enums                           | `Grade.java`, `Semester.java`                         |
| Lambdas & Streams               | `CourseService.java` (search methods)                 |
| Design Patterns (Singleton)     | `AppConfig.java`                                      |
| Design Patterns (Builder)       | `Course.java`                                         |
| Exception Handling (Custom)     | `DuplicateEnrollmentException.java`                   |
| NIO.2                           | `ImportExportService.java`, `BackupService.java`      |
| Recursion                       | `FileUtils.calculateDirectorySize()`                  |
