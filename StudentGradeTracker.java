package StudentGradeTracker;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Student Grade Tracker
 * Console-based program to input and manage student grades.
 * Uses ArrayList to store students and their scores.
 */
public class StudentGradeTracker {

    // ---------- Student model ----------
    static class Student {
        private final String name;
        private double score;

        Student(String name, double score) {
            this.name = name;
            this.score = score;
        }

        String getName() { return name; }
        double getScore() { return score; }
        void setScore(double score) { this.score = score; }

        String getLetterGrade() {
            if (score >= 90) return "A";
            if (score >= 80) return "B";
            if (score >= 70) return "C";
            if (score >= 60) return "D";
            return "F";
        }
    }

    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    // ---------- Main menu ----------
    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> updateStudent();
                case 3 -> removeStudent();
                case 4 -> showStatistics();
                case 5 -> showSummaryReport();
                case 0 -> System.out.println("\nGoodbye!");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n===== STUDENT GRADE TRACKER =====");
        System.out.println("1. Add student");
        System.out.println("2. Update student's grade");
        System.out.println("3. Remove student");
        System.out.println("4. Show average, highest & lowest");
        System.out.println("5. Display summary report");
        System.out.println("0. Exit");
        System.out.println("=================================");
    }

    // ---------- Operations ----------
    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        if (findByName(name) != null) {
            System.out.println("A student with that name already exists. Use 'Update' instead.");
            return;
        }
        double score = readScore();
        students.add(new Student(name, score));
        System.out.println("Student added successfully.");
    }

    private static void updateStudent() {
        if (isEmpty()) return;
        System.out.print("Enter student name to update: ");
        Student s = findByName(sc.nextLine().trim());
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        s.setScore(readScore());
        System.out.println("Grade updated.");
    }

    private static void removeStudent() {
        if (isEmpty()) return;
        System.out.print("Enter student name to remove: ");
        Student s = findByName(sc.nextLine().trim());
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        students.remove(s);
        System.out.println("Student removed.");
    }

    private static void showStatistics() {
        if (isEmpty()) return;

        double sum = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student s : students) {
            sum += s.getScore();
            if (s.getScore() > highest.getScore()) highest = s;
            if (s.getScore() < lowest.getScore()) lowest = s;
        }
        double average = sum / students.size();

        System.out.println("\n--- Statistics ---");
        System.out.printf("Total students : %d%n", students.size());
        System.out.printf("Average score  : %.2f%n", average);
        System.out.printf("Highest score  : %.2f (%s)%n", highest.getScore(), highest.getName());
        System.out.printf("Lowest score   : %.2f (%s)%n", lowest.getScore(), lowest.getName());
    }

    private static void showSummaryReport() {
        if (isEmpty()) return;

        System.out.println("\n================ SUMMARY REPORT ================");
        System.out.printf("%-4s %-20s %-10s %-6s%n", "No.", "Name", "Score", "Grade");
        System.out.println("------------------------------------------------");

        double sum = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.printf("%-4d %-20s %-10.2f %-6s%n",
                    i + 1, s.getName(), s.getScore(), s.getLetterGrade());
            sum += s.getScore();
            if (s.getScore() > highest.getScore()) highest = s;
            if (s.getScore() < lowest.getScore()) lowest = s;
        }

        System.out.println("------------------------------------------------");
        System.out.printf("Average : %.2f%n", sum / students.size());
        System.out.printf("Highest : %.2f (%s)%n", highest.getScore(), highest.getName());
        System.out.printf("Lowest  : %.2f (%s)%n", lowest.getScore(), lowest.getName());
        System.out.println("================================================");
    }

    // ---------- Helpers ----------
    private static Student findByName(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) return s;
        }
        return null;
    }

    private static boolean isEmpty() {
        if (students.isEmpty()) {
            System.out.println("No students recorded yet.");
            return true;
        }
        return false;
    }

    private static double readScore() {
        while (true) {
            System.out.print("Enter score (0-100): ");
            try {
                double score = sc.nextDouble();
                sc.nextLine(); // consume newline
                if (score >= 0 && score <= 100) return score;
                System.out.println("Score must be between 0 and 100.");
            } catch (InputMismatchException e) {
                sc.nextLine(); // discard bad input
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}