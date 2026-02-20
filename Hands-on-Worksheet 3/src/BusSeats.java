import java.util.*;

public class BusSeats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] seats = new int[20]; // 0 = free, 1 = booked

        System.out.println("Enter number of seats you want to book:");
        int n = sc.nextInt();

        System.out.println("Enter seat numbers:");

        for (int i = 0; i < n; i++) {
            int seat = sc.nextInt();

            if (seat < 1 || seat > 20) {
                System.out.println("Seat " + seat + " is invalid!");
                continue;
            }

            if (seats[seat - 1] == 1) {
                System.out.println("Seat " + seat + " already booked!");
            } else {
                seats[seat - 1] = 1;
                System.out.println("Seat " + seat + " booked successfully");
            }
        }

        // display available seats
        System.out.print("\nAvailable seats: ");
        for (int i = 0; i < seats.length; i++) {
            if (seats[i] == 0) {
                System.out.print((i + 1) + " ");
            }
        }
    }
}
