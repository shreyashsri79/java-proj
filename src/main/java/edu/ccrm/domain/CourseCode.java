package edu.ccrm.domain;

import java.util.Objects;

/**
 * An immutable value class representing a course code.
 * This demonstrates immutability with final fields and defensive copying is not needed
 * as String is already immutable.
 */
public final class CourseCode {
    private final String code;

    public CourseCode(String code) {
        // Basic validation
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Course code cannot be null or empty.");
        }
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return code;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CourseCode that = (CourseCode) o;
        return code.equals(that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}
