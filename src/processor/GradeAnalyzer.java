package processor;

import exception.InvalidGradeException;

import java.util.ArrayList;

public class GradeAnalyzer extends GradeProcessor {
    @Override
    public String processGrades(ArrayList<Double> grades) throws InvalidGradeException {
        validateGrades(grades);

        if (grades.size() == 0) {
            return "No grades available";
        }

        double highest = grades.get(0);
        double lowest = grades.get(0);
        double sum = 0.0;

        for (double grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
            if (grade < lowest) {
                lowest = grade;
            }
            sum += grade;
        }

        double average = sum / grades.size();

        double varianceSum = 0.0;
        for (double grade : grades) {
            double difference = grade - average;
            varianceSum += difference * difference;
        }
        double standardDeviation = Math.sqrt(varianceSum / grades.size());

        return "Highest: " + String.format("%.2f", highest) +
                ", Lowest: " + String.format("%.2f", lowest) +
                ", Average: " + String.format("%.2f", average) +
                ", Std Dev: " + String.format("%.2f", standardDeviation);
    }
}
