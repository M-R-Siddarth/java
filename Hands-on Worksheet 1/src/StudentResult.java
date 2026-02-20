import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks 1: ");
        int m1 = sc.nextInt();
        System.out.print("Enter marks 2: ");
        int m2 = sc.nextInt();
        System.out.print("Enter marks 3: ");
        int m3 = sc.nextInt();

        if (m1 < 40 || m2 < 40 || m3 < 40) {
            System.out.println("Fail");
            return;
        }

        double avg = (m1 + m2 + m3) / 3.0;

        if (avg >= 75)
            System.out.println("Distinction");
        else if (avg >= 60)
            System.out.println("First Class");
        else if (avg >= 50)
            System.out.println("Second Class");
        else
            System.out.println("Pass");
    }
}
