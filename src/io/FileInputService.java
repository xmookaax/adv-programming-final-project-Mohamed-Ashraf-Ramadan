package io;

import model.Student;
import exception.FileProcessingException;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileInputService {

    public ArrayList<Student> readStudentFile(String filename) {
        ArrayList<Student> students = new ArrayList<>();

        try {
            File file = new File(filename);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");

                String id = parts[0];
                String name = parts[1];

                ArrayList<Double> grades = new ArrayList<>();

                for (int i = 2; i < parts.length; i++) {
                    try {
                        double grade = Double.parseDouble(parts[i]);
                        grades.add(grade);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid grade format: " + parts[i]);
                    }
                }

                try {
                    Student student = new Student(id, name, grades);
                    students.add(student);
                } catch (Exception e) {
                    System.out.println("Invalid student: " + e.getMessage());
                }
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            throw new FileProcessingException("File not found: " + filename, e);
        }

        return students;
    }

    public ArrayList<Student> readMultipleFiles(String[] filenames) {
        ArrayList<Student> allStudents = new ArrayList<>();

        for (String file : filenames) {
            ArrayList<Student> students = readStudentFile(file);
            allStudents.addAll(students);
        }

        return allStudents;
    }
}