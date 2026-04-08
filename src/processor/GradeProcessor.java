package processor;

import exception.InvalidGradeException;

import java.util.ArrayList;

public abstract class GradeProcessor {
    public abstract String processGrades(ArrayList<Double> grades) throws InvalidGradeException;

    public void validateGrades(ArrayList<Double> grades) throws InvalidGradeException {
        if (grades == null) {
            throw new InvalidGradeException("Grades list cannot be null");
        }

        for (double grade : grades) {
            if (grade < 0 || grade > 100) {
                throw new InvalidGradeException("Grade " + grade + " is outside the valid range 0 to 100");
            }
        }
    }
}
