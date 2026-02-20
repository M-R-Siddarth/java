import java.util.Scanner;

public class DigitalAttendanceSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter Minute: ");
        int minute = sc.nextInt();

        if (hour < 9 || (hour == 9 && minute <= 15))
            System.out.println("Present");
        else
            System.out.println("Late");
    }
}
