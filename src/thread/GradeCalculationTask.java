package thread;

import model.Student;

import java.util.Map;

public class GradeCalculationTask implements Runnable {
    private Student student;
    private Map<String, String> resultMap;

    public GradeCalculationTask(Student student, Map<String, String> resultMap) {
        this.student = student;
        this.resultMap = resultMap;
    }

    @Override
    public void run() {
        if (student == null) {
            return;
        }

        double average = student.calculateAverage();
        String letter = student.getLetterGrade();
        String result = student.getStudentId() + " - " + student.getName() +
                " | Average: " + String.format("%.2f", average) +
                " | Letter: " + letter;

        synchronized (resultMap) {
            resultMap.put(student.getStudentId(), result);
        }
    }
}
