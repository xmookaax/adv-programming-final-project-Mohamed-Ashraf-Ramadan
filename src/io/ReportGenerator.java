package io;

import exception.FileProcessingException;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import model.Course;
import model.Student;

public class ReportGenerator {
    public void generateSummaryReport(Course course, String outputFile) {
        PrintWriter writer = null;

        try {
            File file = new File(outputFile);
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            writer = new PrintWriter(new FileWriter(file));
            writer.println("GRADE SUMMARY REPORT");
            writer.println("Course: " + course.getCourseCode() + " - " + course.getCourseName());
            writer.println("Total Students: " + course.getStudents().size());
            writer.println("Class Average: " + String.format("%.2f", course.getClassAverage()));
            writer.println();
            writer.println("Grade Distribution:");

            int a = 0;
            int b = 0;
            int c = 0;
            int d = 0;
            int f = 0;

            for (Student student : course.getStudents()) {
                String letter = student.getLetterGrade();
                if (letter.equals("A")) {
                    a++;
                } else if (letter.equals("B")) {
                    b++;
                } else if (letter.equals("C")) {
                    c++;
                } else if (letter.equals("D")) {
                    d++;
                } else {
                    f++;
                }
            }

            int total = course.getStudents().size();
            writer.println("A: " + a + " students (" + getPercent(a, total) + "%)");
            writer.println("B: " + b + " students (" + getPercent(b, total) + "%)");
            writer.println("C: " + c + " students (" + getPercent(c, total) + "%)");
            writer.println("D: " + d + " students (" + getPercent(d, total) + "%)");
            writer.println("F: " + f + " students (" + getPercent(f, total) + "%)");
            writer.println();

            Student topStudent = course.getTopStudent();
            if (topStudent != null) {
                writer.println("Top Student: " + topStudent.getStudentId() + " - " + topStudent.getName() +
                        " (" + String.format("%.2f", topStudent.calculateAverage()) + ")");
            }

            writer.println("=====================================");
        } catch (IOException e) {
            throw new FileProcessingException("Error while writing summary report", e);
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
    }

    public void generateGradeDistribution(Course course, String outputFile) {
        PrintWriter writer = null;

        try {
            File file = new File(outputFile);
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            writer = new PrintWriter(new FileWriter(file));
            writer.println("GRADE DISTRIBUTION HISTOGRAM");
            writer.println();

            int a = 0;
            int b = 0;
            int c = 0;
            int d = 0;
            int f = 0;

            for (Student student : course.getStudents()) {
                String letter = student.getLetterGrade();
                if (letter.equals("A")) {
                    a++;
                } else if (letter.equals("B")) {
                    b++;
                } else if (letter.equals("C")) {
                    c++;
                } else if (letter.equals("D")) {
                    d++;
                } else {
                    f++;
                }
            }

            writer.println("A | " + stars(a) + " (" + a + ")");
            writer.println("B | " + stars(b) + " (" + b + ")");
            writer.println("C | " + stars(c) + " (" + c + ")");
            writer.println("D | " + stars(d) + " (" + d + ")");
            writer.println("F | " + stars(f) + " (" + f + ")");
        } catch (IOException e) {
            throw new FileProcessingException("Error while writing grade distribution report", e);
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
    }

    public void generateErrorLog(String errorMessage, String logFile) {
        PrintWriter writer = null;

        try {
            File file = new File(logFile);
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            writer = new PrintWriter(new FileWriter(file, true));
            writer.println(errorMessage);
        } catch (IOException e) {
            throw new FileProcessingException("Error while writing log file", e);
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
    }

    private int getPercent(int value, int total) {
        if (total == 0) {
            return 0;
        }
        return (value * 100) / total;
    }

    private String stars(int count) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < count; i++) {
            builder.append("*");
        }
        return builder.toString();
    }
}
