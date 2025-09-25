package edu.ccrm.domain;

import java.time.LocalDate;

public class Instructor extends Person {
    private String department;

    public Instructor(int id, String fullName, String email, LocalDate dateOfBirth, String department) {
        super(id, fullName, email, dateOfBirth);
        this.department = department;
    }

    // Getters and Setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public void printProfile() {
        System.out.println("Instructor Profile:");
        System.out.println("ID: " + getId());
        System.out.println("Full Name: " + getFullName());
        System.out.println("Email: " + getEmail());
        System.out.println("Department: " + department);
        System.out.println("Date of Birth: " + getDateOfBirth());
    }

    @Override
    public String toString() {
        return "Instructor{" +
                "department='" + department + "\'" +
                "} " + super.toString();
    }
}