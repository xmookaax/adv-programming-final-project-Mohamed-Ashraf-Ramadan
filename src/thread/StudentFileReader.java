package thread;

import exception.FileProcessingException;
import exception.InvalidDataException;
import exception.InvalidGradeException;
import model.Student;
import processor.GradeProcessor;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentFileReader extends Thread {
    private String fileName;
    private ThreadSafeGradeRepository repository;
    private GradeProcessor gradeProcessor;

    public StudentFileReader(String fileName, ThreadSafeGradeRepository repository, GradeProcessor gradeProcessor) {
        this.fileName = fileName;
        this.repository = repository;
        this.gradeProcessor = gradeProcessor;
    }

    @Override
    public void run() {
        Scanner scanner = null;

        try {
            scanner = new Scanner(new File(fileName));

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (line == null || line.trim().isEmpty()) {
                    continue;
                }

                try {
                    Student student = parseStudent(line);
                    repository.addStudent(student);
                } catch (InvalidDataException e) {
                    System.out.println("Invalid data in file " + fileName + ": " + e.getMessage());
                } catch (InvalidGradeException e) {
                    System.out.println("Invalid grade in file " + fileName + ": " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Number format error in file " + fileName + ": " + e.getMessage());
                }
            }
        } catch (FileNotFoundException e) {
            throw new FileProcessingException("File not found: " + fileName, e);
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }

    private Student parseStudent(String line) throws InvalidDataException, InvalidGradeException {
        String[] parts = line.split(",");

        if (parts.length < 3) {
            throw new InvalidDataException("Each line must contain id, name, and at least one grade");
        }

        String studentId = parts[0].trim();
        String name = parts[1].trim();
        ArrayList<Double> grades = new ArrayList<Double>();

        for (int i = 2; i < parts.length; i++) {
            double grade = Double.parseDouble(parts[i].trim());
            grades.add(grade);
        }

        gradeProcessor.validateGrades(grades);
        return new Student(studentId, name, grades);
    }
}
