import exception.InvalidDataException;
import io.FileInputService;
import io.ReportGenerator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import model.Course;
import model.Student;
import processor.GradeAnalyzer;
import processor.GradeProcessor;
import thread.GradeCalculationTask;
import thread.ResourceManager;

public class Main {
    public static void main(String[] args) {
        try {
            GradeProcessor gradeProcessor = new GradeAnalyzer();
            FileInputService fileInputService = new FileInputService();
            ReportGenerator reportGenerator = new ReportGenerator();

            String[] files = {
                    "data/students_1.txt",
                    "data/students_2.txt",
                    "data/students_3.txt"
            };

            ArrayList<Student> students = fileInputService.readMultipleFiles(files);

            Course course = new Course("CS244", "Advanced Programming");
            for (Student student : students) {
                course.addStudent(student);
            }

            System.out.println("Students loaded: " + students.size());
            System.out.println("Class Average: " + String.format("%.2f", course.getClassAverage()));
            System.out.println();
            System.out.println("Course Report:");
            System.out.println(course.generateGradeReport());

            System.out.println("Detailed Grade Analysis:");
            for (Student student : students) {
                String analysis = gradeProcessor.processGrades(student.getGrades());
                System.out.println(student.getStudentId() + " -> " + analysis);
            }

            Map<String, String> resultMap = new LinkedHashMap<String, String>();
            ArrayList<Thread> calculationThreads = new ArrayList<Thread>();

            for (Student student : students) {
                Thread thread = new Thread(new GradeCalculationTask(student, resultMap));
                calculationThreads.add(thread);
                thread.start();
            }

            for (Thread thread : calculationThreads) {
                thread.join();
            }

            System.out.println();
            System.out.println("Results from GradeCalculationTask threads:");
            for (String key : resultMap.keySet()) {
                System.out.println(resultMap.get(key));
            }

            ResourceManager resourceManager = new ResourceManager();
            System.out.println();
            resourceManager.DeadLockComment();
            resourceManager.safeOperation();

            reportGenerator.generateSummaryReport(course, "reports/summary_report.txt");
            reportGenerator.generateGradeDistribution(course, "reports/grade_distribution.txt");
            reportGenerator.generateErrorLog("No critical errors. Program completed successfully.", "reports/error_log.txt");

            System.out.println();
            System.out.println("Reports generated inside the reports folder.");
        } catch (InvalidDataException e) {
            System.out.println("Invalid data error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
