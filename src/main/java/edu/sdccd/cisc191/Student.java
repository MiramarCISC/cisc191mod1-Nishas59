package edu.sdccd.cisc191;

/**
 * Module 1 - Part B
 * Student data model with validation.
 */
public class Student {

    private final String name;
    private final double gpa;
    private final int id;

    /**
     * Validation rules:
     * - name must not be null or blank
     * - gpa must be in [0.0, 4.0]
     * - id must be > 0
     *
     * @throws IllegalArgumentException if any argument is invalid
     */
    public Student(String name, double gpa, int id) {
        this.name = name;
        this.gpa = gpa;
        this.id = id;
        // TODO: validate and assign fields
        if (name == null) {
            throw new IllegalArgumentException("name cannot be null");
        }
        // TODO
            if (gpa <= 0||gpa >= 4){
                throw new IllegalArgumentException("gpa must be between 0 and 4");

                // TODO
            }
                // TODO
            if (id < 0)
                throw new UnsupportedOperationException("Not implemented yet");

            }
            public String getName() { return name; }
            public double getGpa()  { return gpa; }
            public int getId()      { return id; }
            @Override
            public String toString () {
                // TODO: return readable summary, e.g. "Student{id=..., name='...', gpa=...}"
                throw new UnsupportedOperationException("Not implemented yet");
            }
        }
