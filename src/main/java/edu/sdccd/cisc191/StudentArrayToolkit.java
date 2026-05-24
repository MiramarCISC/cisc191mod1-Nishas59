package edu.sdccd.cisc191;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Module 1 - Part C
 * Utility methods for working with Student[].
 *
 * IMPORTANT:
 * - Methods that return Student[] must return NEW arrays (defensive copy).
 * - For sorting, use a Comparator created with a lambda or method references.
 */
public class StudentArrayToolkit {

    /**
     * Returns a NEW array sorted by:
     * 1) GPA descending
     * 2) name ascending (tie-breaker)
     * <p>
     * Must not modify the original array.
     */
    public static Student[] copySortedByGpaDesc(Student[] students) {
        // TODO: defensive copy + Arrays.sort with Comparator lambda

        Student[] copy = Arrays.copyOf(students, students.length);
        Arrays.sort(copy, (s1, s2) -> Double.compare(s2.getGpa(), s1.getGpa()));

        return students;
    }

    /**
     * Linear search for a student by id.
     * Returns the Student if found, otherwise null.
     */
    public static Student findByIdLinear(Student[] students, int id) {
        // TODO: implement
        if (students == null)
            throw new UnsupportedOperationException("Not implemented yet");

        for (Student s : students) {
            if (s != null && s.getId() == id) {
                return s;
            }
        }


        return null;
    }

    /**
     * Returns a NEW array containing the top N students by GPA desc (ties: name asc).
     * If n > students.length, return all students (sorted).
     * If n == 0, return an empty array.
     *
     * @throws IllegalArgumentException if n < 0
     */
    public static Student[] topNByGpa(Student[] students, int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n cannot be negative");
        }
        if (students == null) {
            return new Student[0];
        }
        if (n == 0) {
            return new Student[0];
        }

        // Make a copy so original is unchanged
        Student[] copy = Arrays.copyOf(students, students.length);

        // Sort: GPA descending, name ascending
        Arrays.sort(copy, (s1, s2) -> {
            int gpaCompare = Double.compare(s2.getGpa(), s1.getGpa());
            if (gpaCompare != 0) return gpaCompare;

            return s1.getName().compareTo(s2.getName());
        });

        // Adjust n if it's too large
        int resultSize = Math.min(n, copy.length);

        // Return first n elements
        return Arrays.copyOf(copy, resultSize);
    }
}