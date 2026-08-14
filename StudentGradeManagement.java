import java.util.Scanner;

class Student {

    // Student details
    String name;
    int[] marks = new int[3];

    // Constructor
    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    // Calculate total marks
    int calculateTotal() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    // Calculate average marks
    double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    // Calculate grade
    char calculateGrade() {
        double average = calculateAverage();

        if (average >= 90) {
            return 'A';
        } else if (average >= 75) {
            return 'B';
        } else if (average >= 50) {
            return 'C';
        } else {
            return 'F';
        }
    }

    // Display student report
    void displayReport() {

        System.out.println();
        System.out.println("======================================");
        System.out.println("        STUDENT GRADE REPORT");
        System.out.println("======================================");

        System.out.println("Student Name : " + name);

        System.out.println();
        System.out.println("Subject Marks:");

        System.out.println("Subject 1    : " + marks[0]);
        System.out.println("Subject 2    : " + marks[1]);
        System.out.println("Subject 3    : " + marks[2]);

        System.out.println();
        System.out.println("Total Marks  : " + calculateTotal());
        System.out.printf("Average      : %.2f%n", calculateAverage());
        System.out.println("Grade        : " + calculateGrade());

        System.out.println("======================================");
    }
}

public class StudentGradeManagement {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("   STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("======================================");

        // Get student name
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        // Create array for 3 subject marks
        int[] marks = new int[3];

        // Get marks for 3 subjects
        for (int i = 0; i < 3; i++) {

            while (true) {

                System.out.print("Enter marks for Subject " + (i + 1) + " (0-100): ");
                int mark = scanner.nextInt();

                if (mark >= 0 && mark <= 100) {
                    marks[i] = mark;
                    break;
                } else {
                    System.out.println("Invalid marks! Please enter a value between 0 and 100.");
                }
            }
        }

        // Create Student object
        Student student = new Student(name, marks);

        // Display student report
        student.displayReport();

        scanner.close();
    }
}