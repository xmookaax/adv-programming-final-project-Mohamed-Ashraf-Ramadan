package model;

import exception.InvalidDataException;

import java.util.ArrayList;

public class Student {
    private String studentId;
    private String name;
    private ArrayList<Double> grades;

    public Student(String studentId, String name, ArrayList<Double> grades) throws InvalidDataException {
        setStudentId(studentId);
        setName(name);
        if (grades == null) {
            this.grades = new ArrayList<Double>();
        } else {
            this.grades = grades;
        }
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) throws InvalidDataException {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new InvalidDataException("Student ID cannot be null or empty");
        }
        this.studentId = studentId.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws InvalidDataException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidDataException("Student name cannot be null or empty");
        }
        this.name = name.trim();
    }

    public ArrayList<Double> getGrades() {
        return grades;
    }

    public void setGrades(ArrayList<Double> grades) {
        if (grades == null) {
            this.grades = new ArrayList<Double>();
        } else {
            this.grades = grades;
        }
    }

    public double calculateAverage() {
        if (grades == null || grades.size() == 0) {
            return 0.0;
        }

        double sum = 0.0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }

    public String getLetterGrade() {
        double average = calculateAverage();

        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    @Override
    public String toString() {
        return "Student{id='" + studentId + "', name='" + name + "', average=" + String.format("%.2f", calculateAverage()) + ", letter='" + getLetterGrade() + "'}";
    }
}
