import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        System.out.println("==================================");
        System.out.println("     STUDENT GRADE Tracker");
        System.out.println("==================================");

        // Number of students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        // Input student details
        for (int i = 1; i <= n; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            // Add student object to ArrayList
            students.add(new Student(name, marks));

            total += marks;

            // Highest marks
            if (marks > highest) {
                highest = marks;
            }

            // Lowest marks
            if (marks < lowest) {
                lowest = marks;
            }
        }

        // Average calculation
        double average = (double) total / n;

        // Display Report
        System.out.println("\n==================================");
        System.out.println("         STUDENT REPORT");
        System.out.println("==================================");

        for (Student s : students) {
            System.out.println("Name : " + s.name);
            System.out.println("Marks: " + s.marks);

            // Grade calculation
            if (s.marks >= 90) {
                System.out.println("Grade: A");
            } else if (s.marks >= 75) {
                System.out.println("Grade: B");
            } else if (s.marks >= 50) {
                System.out.println("Grade: C");
            } else {
                System.out.println("Grade: Fail");
            }

            System.out.println("----------------------------");
        }

        // Final summary
        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest Marks  : " + lowest);
        System.out.printf("Average Marks : %.2f\n", average);

      sc.close();
    }
}