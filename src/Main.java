import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static GradeBook gradeBook = new GradeBook("Computer Science 101");
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Student Grade Tracker ===");
        System.out.println("Class: " + gradeBook.getClassName());

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    removeStudent();
                    break;
                case 3:
                    addGrade();
                    break;
                case 4:
                    viewStudent();
                    break;
                case 5:
                    searchStudents();
                    break;
                case 6:
                    viewRanked();
                    break;
                case 7:
                    gradeBook.printAllStudents();
                    break;
                case 8:
                    gradeBook.printClassStats();
                    break;
                case 9:
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
            System.out.println();
        }
        scanner.close();
    }

    static void printMenu() {
        System.out.println("--- Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. Remove Student");
        System.out.println("3. Add Grade to Student");
        System.out.println("4. View Student Report");
        System.out.println("5. Search by Name");
        System.out.println("6. View Rankings (sorted by average)");
        System.out.println("7. Print All Students");
        System.out.println("8. Class Statistics");
        System.out.println("9. Exit");
    }

    static void addStudent() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Student Name: ");
        String name = scanner.nextLine().trim();
        if (id.isEmpty() || name.isEmpty()) {
            System.out.println("ID and name cannot be empty.");
            return;
        }
        gradeBook.addStudent(id, name);
    }

    static void removeStudent() {
        System.out.print("Student ID to remove: ");
        String id = scanner.nextLine().trim();
        gradeBook.removeStudent(id);
    }

    static void addGrade() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();
        double grade = getDoubleInput("Grade (0-100): ");
        gradeBook.addGradeToStudent(id, grade);
    }

    static void viewStudent() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();
        Student s = gradeBook.findById(id);
        if (s != null) {
            s.printReport();
        } else {
            System.out.println("Student not found.");
        }
    }

    static void searchStudents() {
        System.out.print("Search name: ");
        String name = scanner.nextLine().trim();
        ArrayList<Student> results = gradeBook.searchByName(name);
        if (results.isEmpty()) {
            System.out.println("No students found matching: " + name);
        } else {
            System.out.println("Found " + results.size() + " result(s):");
            for (Student s : results) {
                s.printReport();
            }
        }
    }

    static void viewRanked() {
        ArrayList<Student> ranked = gradeBook.getSortedByAverage();
        if (ranked.isEmpty()) {
            System.out.println("No students enrolled.");
            return;
        }
        System.out.println("\n=== Rankings (High to Low) ===");
        int rank = 1;
        for (Student s : ranked) {
            System.out.printf("%d. %s - Avg: %.2f (%s)%n",
                    rank++, s.getName(), s.getAverage(), s.getLetterGrade());
        }
    }

    static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }
}
