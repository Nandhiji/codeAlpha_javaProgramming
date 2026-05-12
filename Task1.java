
import java.util.ArrayList;
import java.util.Scanner;

class Student {

    String name;
    int rollNo;
    double grade;

    // Constructor
    Student(String name, int rollNo, double grade) {
        this.name = name;
        this.rollNo = rollNo;
        this.grade = grade;
    }

    // Display student details
    void display() {
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Grade   : " + grade);
        System.out.println("----------------------");
    }
}

public class StudentGradeManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Input student details
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details for Student " + (i + 1));

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Roll Number: ");
            int rollNo = sc.nextInt();

            System.out.print("Enter Grade: ");
            double grade = sc.nextDouble();
            sc.nextLine();

            students.add(new Student(name, rollNo, grade));
        }

        // Variables for calculations
        double total = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;

        // Calculate average, highest, lowest
        for (Student s : students) {

            total += s.grade;

            if (s.grade > highest) {
                highest = s.grade;
            }

            if (s.grade < lowest) {
                lowest = s.grade;
            }
        }

        double average = total / students.size();

        // Display summary report
        System.out.println("\n===== STUDENT REPORT =====");

        for (Student s : students) {
            s.display();
        }

        System.out.println("Average Grade : " + average);
        System.out.println("Highest Grade : " + highest);
        System.out.println("Lowest Grade  : " + lowest);

        sc.close();
    }
}
