import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GradeManager {

    static final int SUBJECTS = 5;

    static class Student {
        private final String name;
        private final int rollNumber;
        private final int[] marks;

        Student(String name, int rollNumber, int[] marks) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.marks = marks.clone();
        }

        String getName() {
            return name;
        }

        int getRollNumber() {
            return rollNumber;
        }

        int total() {
            int sum = 0;
            for (int mark : marks) {
                sum += mark;
            }
            return sum;
        }

        double percentage() {
            return total() / 5.0;
        }

        String grade() {
            double percentage = percentage();

            if (percentage >= 90) return "A";
            if (percentage >= 75) return "B";
            if (percentage >= 60) return "C";
            if (percentage >= 40) return "D";
            return "F";
        }

        void printRow() {
            System.out.printf("%-8d %-25s %-8d %-12.2f %-8s%n",
                    rollNumber, name, total(), percentage(), grade());
        }
    }

    /** Reads an integer within the given range and repeats after invalid input. */
    static int readInt(Scanner in, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();

            try {
                int number = Integer.parseInt(line);

                if (number < min || number > max) {
                    System.out.printf("Invalid input. Enter a number between %d and %d.%n",
                            min, max);
                } else {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    static Student findStudent(List<Student> students, int rollNumber) {
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                return student;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.println("========== STUDENT GRADE MANAGER ==========");

        int count = readInt(in, "How many students? ", 1, 100);

        for (int i = 1; i <= count; i++) {
            System.out.println("\nEnter details for student " + i);

            String name;
            while (true) {
                System.out.print("Name of student " + i + ": ");
                name = in.nextLine().trim();
                if (!name.isEmpty()) {
                    break;
                }
                System.out.println("Name cannot be empty. Please enter the name again.");
            }

            int roll;
            while (true) {
                roll = readInt(in, "Roll number: ", 1, 99999);
                if (findStudent(students, roll) == null) {
                    break;
                }
                System.out.println("This roll number already exists. Enter a different roll number.");
            }

            int[] marks = new int[SUBJECTS];
            for (int s = 0; s < SUBJECTS; s++) {
                marks[s] = readInt(in,
                        "Marks in subject " + (s + 1) + " (0-100): ", 0, 100);
            }

            students.add(new Student(name, roll, marks));
        }

        System.out.println("\n================ STUDENT REPORT ================");
        System.out.printf("%-8s %-25s %-8s %-12s %-8s%n",
                "Roll", "Name", "Total", "Percentage", "Grade");
        System.out.println("----------------------------------------------------------------");

        Student topper = students.get(0);
        for (Student student : students) {
            student.printRow();
            if (student.total() > topper.total()) {
                topper = student;
            }
        }

        System.out.println("----------------------------------------------------------------");
        System.out.printf("Class Topper: %s (Roll %d) with %d / 500 (%.2f%%), Grade %s%n",
                topper.getName(), topper.getRollNumber(), topper.total(),
                topper.percentage(), topper.grade());

        System.out.println("\n================ STUDENT SEARCH ================");
        while (true) {
            int searchRoll = readInt(in, "Roll number to search (0 to quit): ", 0, 99999);

            if (searchRoll == 0) {
                System.out.println("Search ended. Thank you!");
                break;
            }

            Student found = findStudent(students, searchRoll);
            if (found != null) {
                System.out.println("Student found:");
                System.out.printf("%-8s %-25s %-8s %-12s %-8s%n",
                        "Roll", "Name", "Total", "Percentage", "Grade");
                found.printRow();
            } else {
                System.out.println("No student with roll number " + searchRoll + ".");
            }
        }

        in.close();
    }
}
