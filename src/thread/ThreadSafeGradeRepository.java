package thread;

import model.Student;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

public class ThreadSafeGradeRepository {
    private ConcurrentHashMap<String, Student> studentMap;
    private boolean readingFinished;

    public ThreadSafeGradeRepository() {
        studentMap = new ConcurrentHashMap<String, Student>();
        readingFinished = false;
    }

    public synchronized void addStudent(Student student) {
        if (student != null) {
            studentMap.put(student.getStudentId(), student);
            notifyAll();
        }
    }

    public synchronized ArrayList<Student> waitForStudents() {
        while (studentMap.isEmpty() && !readingFinished) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        Collection<Student> values = studentMap.values();
        return new ArrayList<Student>(values);
    }

    public synchronized void setReadingFinished(boolean readingFinished) {
        this.readingFinished = readingFinished;
        notifyAll();
    }

    public synchronized boolean isReadingFinished() {
        return readingFinished;
    }

    public ArrayList<Student> getAllStudents() {
        return new ArrayList<Student>(studentMap.values());
    }
}
