import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    void display() {
        System.out.println("Name : " + name + " | Grade : " + grade);
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> studentList = new ArrayList<>();

        System.out.print("Enter total students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nEnter Details of Student " + i);

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Grade: ");
            double grade = sc.nextDouble();
            sc.nextLine();

            studentList.add(new Student(name, grade));
        }

        double sum = 0;
        double highest = studentList.get(0).grade;
        double lowest = studentList.get(0).grade;

        for (Student s : studentList) {
            sum += s.grade;
            highest = Math.max(highest, s.grade);
            lowest = Math.min(lowest, s.grade);
        }

        double avg = sum / studentList.size();

        System.out.println("\n========== STUDENT GRADE REPORT ==========");

        for (Student s : studentList) {
            s.display();
        }

        System.out.println("------------------------------------------");
        System.out.println("Average Grade : " + avg);
        System.out.println("Highest Grade : " + highest);
        System.out.println("Lowest Grade  : " + lowest);

        sc.close();
    }
}