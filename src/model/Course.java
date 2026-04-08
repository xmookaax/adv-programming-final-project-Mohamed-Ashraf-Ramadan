package model;

import exception.InvalidDataException;

import java.util.ArrayList;

public class Course {
    private String courseCode;
    private String courseName;
    private ArrayList<Student> students;

    public Course(String courseCode, String courseName) throws InvalidDataException {
        setCourseCode(courseCode);
        setCourseName(courseName);
        this.students = new ArrayList<Student>();
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) throws InvalidDataException {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new InvalidDataException("Course code cannot be null or empty");
        }
        this.courseCode = courseCode.trim();
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) throws InvalidDataException {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new InvalidDataException("Course name cannot be null or empty");
        }
        this.courseName = courseName.trim();
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        if (student != null) {
            students.add(student);
        }
    }

    public double getClassAverage() {
        if (students.size() == 0) {
            return 0.0;
        }

        double total = 0.0;
        for (Student student : students) {
            total += student.calculateAverage();
        }
        return total / students.size();
    }

    public Student getTopStudent() {
        if (students.size() == 0) {
            return null;
        }

        Student topStudent = students.get(0);
        for (Student student : students) {
            if (student.calculateAverage() > topStudent.calculateAverage()) {
                topStudent = student;
            }
        }
        return topStudent;
    }

    public String generateGradeReport() {
        StringBuilder builder = new StringBuilder();
        builder.append("Course: ").append(courseCode).append(" - ").append(courseName).append("\n");
        builder.append("Total Students: ").append(students.size()).append("\n");
        builder.append("Class Average: ").append(String.format("%.2f", getClassAverage())).append("\n\n");

        for (Student student : students) {
            builder.append(student.getStudentId())
                    .append(" - ")
                    .append(student.getName())
                    .append(" - Average: ")
                    .append(String.format("%.2f", student.calculateAverage()))
                    .append(" - Letter: ")
                    .append(student.getLetterGrade())
                    .append("\n");
        }
        return builder.toString();
    }
}
