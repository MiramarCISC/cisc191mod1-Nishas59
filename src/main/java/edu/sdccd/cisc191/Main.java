package edu.sdccd.cisc191;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Create at least 6 students
        Student[] students = {
                new Student("Alice", 3.9, 101),
                new Student("Bob", 3.5, 102),
                new Student("Charlie", 3.9, 103),
                new Student("Diana", 3.7, 104),
                new Student("Ethan", 3.2, 105),
                new Student("Fiona", 3.8, 106)
        };

        // Original order
        System.out.println("Original order:");
        printStudents(students);

        // Sorted by GPA
        System.out.println("\nSorted by GPA (desc, name asc):");
        StudentArrayToolkit StudentAnalyzer = null;
        Student[] sorted = StudentArrayToolkit.topNByGpa(students, students.length);
        printStudents(sorted);

        // - topNByGpa with N=3
        System.out.println("\nTop 3 students:");
        Student[] top3 = StudentArrayToolkit.topNByGpa(students, 3);
        printStudents(top3);

        // Find existing ID
        System.out.println("\nFind ID 103:");
        Student found = StudentArrayToolkit.findByIdLinear(students, 103);
        System.out.println(found != null ? formatStudent(found) : "Not found");

        // Find non-existing ID
        System.out.println("\nFind ID 999:");
        Student notFound = StudentArrayToolkit.findByIdLinear(students, 999);
        System.out.println(notFound != null ? formatStudent(notFound) : "Not found");
    }

    // Helper method to print array
    private static void printStudents(Student[] students) {
        for (Student s : students) {
            System.out.println(formatStudent(s));
        }
    }

    // Helper method to format output
    private static String formatStudent(Student s) {
        return s.getName() + " | GPA: " + s.getGpa() + " | ID: " + s.getId();
    }
}