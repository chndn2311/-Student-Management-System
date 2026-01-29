import java.util.*;

public class StudentManager {

    // 1. Store students
    private List<Student> studentList = new ArrayList<>();

    // 2. Fast lookup
    private Map<Integer, Student> studentMap = new HashMap<>();

    // Add student
    public void addStudent(Student s) {
        studentList.add(s);
        studentMap.put(s.getId(), s);
    }

    // 3. Sorting using Comparator
    public void sortByMarks() {
        studentList.sort(Comparator.comparingDouble(Student::getMarks).reversed());
    }

    // 4. Remove duplicates
    public void removeDuplicates() {
        Set<Student> uniqueStudents = new HashSet<>(studentList);
        studentList = new ArrayList<>(uniqueStudents);
    }

    // Find student by ID
    public Student findStudent(int id) {
        return studentMap.get(id);
    }

    // 5. Enhanced for loop
    public void printAllStudents() {
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    // 8. Formatted report
    public void printReport() {
        System.out.println("\n===== STUDENT REPORT =====");
        double total = 0;
        for (Student s : studentList) {
            total += s.getMarks();
        }
        double avg = studentList.size() > 0 ? total / studentList.size() : 0;

        printAllStudents();
        System.out.printf("\nTotal Students: %d\nAverage Marks: %.2f\n",
                studentList.size(), avg);
    }
}
