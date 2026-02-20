import java.util.Scanner;

public class RailwayTicketFareCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();

        double fare = 500;

        if (age < 5)
            fare = 0;
        else if (age <= 12)
            fare *= 0.5;
        else if (age >= 60)
            fare *= 0.6;

        System.out.println("Ticket Fare: " + fare);
    }
}