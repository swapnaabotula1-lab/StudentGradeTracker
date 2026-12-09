package StudentGradeTracker;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    double marks;

    Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    String getGrade() {
        if (marks >= 90)
            return "A+";
        else if (marks >= 80)
            return "A";
        else if (marks >= 70)
            return "B";
        else if (marks >= 60)
            return "C";
        else if (marks >= 40)
            return "D";
        else
            return "F";
    }

    void display() {
        System.out.printf("%-20s %-12d %-10.2f %-10s%n",
                name, rollNo, marks, getGrade());
    }
}

public class StudentGradeTracker {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    // Check whether roll number already exists
    static boolean rollNumberExists(int rollNo) {
        for (Student s : students) {
            if (s.rollNo == rollNo) {
                return true;
            }
        }
        return false;
    }

    // Add student
    static void addStudent() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter roll number: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid roll number!");
            sc.nextLine();
            return;
        }

        int rollNo = sc.nextInt();
        sc.nextLine();

        if (rollNo <= 0) {
            System.out.println("Roll number must be positive!");
            return;
        }

        if (rollNumberExists(rollNo)) {
            System.out.println("Roll number already exists!");
            return;
        }

        System.out.print("Enter marks (0-100): ");

        if (!sc.hasNextDouble()) {
            System.out.println("Invalid marks!");
            sc.nextLine();
            return;
        }

        double marks = sc.nextDouble();
        sc.nextLine();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return;
        }

        students.add(new Student(name, rollNo, marks));

        System.out.println("Student added successfully!");
    }

    // Display all students
    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n========== STUDENT DETAILS ==========");

        System.out.printf("%-20s %-12s %-10s %-10s%n",
                "Name", "Roll No", "Marks", "Grade");

        for (Student s : students) {
            s.display();
        }
    }

    // Calculate average
    static void calculateAverage() {

        if (students.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        double total = 0;

        for (Student s : students) {
            total += s.marks;
        }

        double average = total / students.size();

        System.out.printf("Average Marks: %.2f%n", average);
    }

    // Find highest scorer
    static Student findHighest() {

        Student highest = students.get(0);

        for (Student s : students) {
            if (s.marks > highest.marks) {
                highest = s;
            }
        }

        return highest;
    }

    // Find lowest scorer
    static Student findLowest() {

        Student lowest = students.get(0);

        for (Student s : students) {
            if (s.marks < lowest.marks) {
                lowest = s;
            }
        }

        return lowest;
    }

    // Summary report
    static void summaryReport() {

        if (students.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        System.out.println("\n========== SUMMARY REPORT ==========");

        displayStudents();

        calculateAverage();

        Student highest = findHighest();
        Student lowest = findLowest();

        System.out.println("\nHighest Scorer: " +
                highest.name + " (" + highest.marks + ")");

        System.out.println("Lowest Scorer: " +
                lowest.name + " (" + lowest.marks + ")");
    }

    public static void main(String[] args) {

        int choice=0;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Calculate Average Marks");
            System.out.println("4. Find Highest Marks");
            System.out.println("5. Find Lowest Marks");
            System.out.println("6. Display Summary Report");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid menu number!");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    calculateAverage();
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No records available.");
                    } else {
                        Student highest = findHighest();
                        System.out.println("Highest Scorer: " +
                                highest.name + " (" + highest.marks + ")");
                    }
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No records available.");
                    } else {
                        Student lowest = findLowest();
                        System.out.println("Lowest Scorer: " +
                                lowest.name + " (" + lowest.marks + ")");
                    }
                    break;

                case 6:
                    summaryReport();
                    break;

                case 7:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
