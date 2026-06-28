import java.util.ArrayList;

public class Student {

    private String studentId;
    private String name;
    private ArrayList<Double> grades;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public void addGrade(double grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        grades.add(grade);
    }

    public boolean removeGrade(int index) {
        if (index < 0 || index >= grades.size()) {
            System.out.println("Invalid index.");
            return false;
        }
        grades.remove(index);
        return true;
    }

    public double getAverage() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.size();
    }

    public double getHighest() {
        if (grades.isEmpty()) return 0.0;
        double max = grades.get(0);
        for (double g : grades) {
            if (g > max) max = g;
        }
        return max;
    }

    public double getLowest() {
        if (grades.isEmpty()) return 0.0;
        double min = grades.get(0);
        for (double g : grades) {
            if (g < min) min = g;
        }
        return min;
    }

    public String getLetterGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Double> getGrades() {
        return grades;
    }

    public void printReport() {
        System.out.println("----------------------------");
        System.out.println("Student: " + name + " (ID: " + studentId + ")");
        System.out.println("Grades: " + grades);
        System.out.printf("Average: %.2f | Letter Grade: %s%n", getAverage(), getLetterGrade());
        System.out.printf("Highest: %.1f | Lowest: %.1f%n", getHighest(), getLowest());
        System.out.println("----------------------------");
    }
}
