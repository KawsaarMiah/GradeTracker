import java.util.ArrayList;

public class GradeBook {

    private ArrayList<Student> students;
    private String className;

    public GradeBook(String className) {
        this.className = className;
        this.students = new ArrayList<>();
    }

    public boolean addStudent(String studentId, String name) {
        // Check for duplicate ID
        if (findById(studentId) != null) {
            System.out.println("Student ID already exists: " + studentId);
            return false;
        }
        students.add(new Student(studentId, name));
        System.out.println("Student added: " + name + " (" + studentId + ")");
        return true;
    }

    public boolean removeStudent(String studentId) {
        Student s = findById(studentId);
        if (s == null) {
            System.out.println("Student not found: " + studentId);
            return false;
        }
        students.remove(s);
        System.out.println("Removed student: " + s.getName());
        return true;
    }

    public boolean addGradeToStudent(String studentId, double grade) {
        Student s = findById(studentId);
        if (s == null) {
            System.out.println("Student not found: " + studentId);
            return false;
        }
        try {
            s.addGrade(grade);
            System.out.printf("Added grade %.1f to %s%n", grade, s.getName());
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    // Linear search by ID
    public Student findById(String studentId) {
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(studentId)) {
                return s;
            }
        }
        return null;
    }

    // Linear search by name (partial match)
    public ArrayList<Student> searchByName(String name) {
        ArrayList<Student> results = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(s);
            }
        }
        return results;
    }

    // Sort by average grade descending (simple bubble sort)
    public ArrayList<Student> getSortedByAverage() {
        ArrayList<Student> sorted = new ArrayList<>(students);
        int n = sorted.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (sorted.get(j).getAverage() < sorted.get(j + 1).getAverage()) {
                    Student temp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, temp);
                }
            }
        }
        return sorted;
    }

    public void printAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students enrolled.");
            return;
        }
        System.out.println("\n=== " + className + " - All Students ===");
        for (Student s : students) {
            s.printReport();
        }
    }

    public void printClassStats() {
        if (students.isEmpty()) {
            System.out.println("No students to calculate stats.");
            return;
        }

        double total = 0;
        double highest = -1;
        double lowest = 101;
        String topStudent = "";

        for (Student s : students) {
            double avg = s.getAverage();
            total += avg;
            if (avg > highest) {
                highest = avg;
                topStudent = s.getName();
            }
            if (avg < lowest) {
                lowest = avg;
            }
        }

        double classAvg = total / students.size();
        System.out.println("\n=== Class Statistics ===");
        System.out.printf("Class Average: %.2f%n", classAvg);
        System.out.printf("Highest Average: %.2f (%s)%n", highest, topStudent);
        System.out.printf("Lowest Average: %.2f%n", lowest);
        System.out.println("Total Students: " + students.size());
    }

    public String getClassName() {
        return className;
    }

    public int getStudentCount() {
        return students.size();
    }
}
