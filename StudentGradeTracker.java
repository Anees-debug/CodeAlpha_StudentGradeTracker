import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static class Student {
        String name;
        int[] marks;
        int total;
        double average;
        int highest;
        int lowest;

        Student(String name, int[] marks) {
            this.name = name;
            this.marks = marks;

            total = 0;
            highest = marks[0];
            lowest = marks[0];

            for (int mark : marks) {
                total += mark;

                if (mark > highest) {
                    highest = mark;
                }

                if (mark < lowest) {
                    lowest = mark;
                }
            }

            average = (double) total / marks.length;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        System.out.println("================================");
        System.out.println("     STUDENT GRADE TRACKER");
        System.out.println("================================");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Invalid number of students!");
            sc.close();
            return;
        }

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();
        sc.nextLine();

        if (subjects <= 0) {
            System.out.println("Invalid number of subjects!");
            sc.close();
            return;
        }

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            int[] marks = new int[subjects];

            for (int j = 0; j < subjects; j++) {

                System.out.print("Enter mark for Subject "
                        + (j + 1) + ": ");

                marks[j] = sc.nextInt();

                if (marks[j] < 0 || marks[j] > 100) {
                    System.out.println("Invalid mark! Enter 0 to 100.");
                    j--;
                }
            }

            sc.nextLine();

            Student student = new Student(name, marks);
            students.add(student);
        }

        System.out.println("\n================================");
        System.out.println("       STUDENT REPORT");
        System.out.println("================================");

        for (Student s : students) {

            System.out.println("\nStudent Name: " + s.name);
            System.out.println("Total Marks: " + s.total);
            System.out.println("Average: " + s.average);
            System.out.println("Highest Mark: " + s.highest);
            System.out.println("Lowest Mark: " + s.lowest);

            if (s.average >= 90) {
                System.out.println("Grade: A");
            } else if (s.average >= 75) {
                System.out.println("Grade: B");
            } else if (s.average >= 50) {
                System.out.println("Grade: C");
            } else {
                System.out.println("Grade: Needs Improvement");
            }

            System.out.println("--------------------------------");
        }

        System.out.println("\nAll student reports displayed!");

        sc.close();
    }
}