import java.util.*;

public class Attendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total number of students: ");
        int totalStudents = sc.nextInt();

        System.out.print("Enter number of present students: ");
        int present = sc.nextInt();


        if (present < 0 || present > totalStudents) {
            System.out.println("Invalid input! Present cannot exceed total students.");
            return;
        }

        int absent = totalStudents - present;

        System.out.println("\nTotal Students = " + totalStudents);
        System.out.println("Present = " + present);
        System.out.println("Absent = " + absent);
    }
}
