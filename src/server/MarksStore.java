
package server;

import common.InvalidMarkException;
import common.StudentNotFoundException;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MarksStore {

    private final Map<String, Double> marks = new ConcurrentHashMap<>();
    private final Map<String, String> students = new ConcurrentHashMap<>();

    public MarksStore() {
        // Sample registered students
        students.put("KYU001", "Student One");
        students.put("KYU002", "Student Two");
        students.put("KYU003", "Student Three");
    }

    private String createKey(String studentId, String unitCode) {
        return studentId + "_" + unitCode;
    }

    public void submitMark(String studentId, String unitCode, double mark)
            throws InvalidMarkException, StudentNotFoundException {

        if (!students.containsKey(studentId)) {
            throw new StudentNotFoundException(
                    "Student not found: " + studentId);
        }

        if (mark < 0 || mark > 100) {
            throw new InvalidMarkException(
                    "Mark must be between 0 and 100.");
        }

        marks.put(createKey(studentId, unitCode), mark);
    }

    public double getMark(String studentId, String unitCode)
            throws StudentNotFoundException {

        if (!students.containsKey(studentId)) {
            throw new StudentNotFoundException(
                    "Student not found: " + studentId);
        }

        String key = createKey(studentId, unitCode);

        if (!marks.containsKey(key)) {
            throw new IllegalArgumentException(
                    "No mark has been recorded for this student and unit.");
        }

        return marks.get(key);
    }

    public void validateStudent(String studentId)
            throws StudentNotFoundException {

        if (!students.containsKey(studentId)) {
            throw new StudentNotFoundException(
                    "Student not found: " + studentId);
        }
    }

}
