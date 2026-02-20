import java.util.Scanner;

public class RestaurantBillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Burger Quantity: ");
        int burger = sc.nextInt();
        System.out.print("Pizza Quantity: ");
        int pizza = sc.nextInt();
        System.out.print("Pasta Quantity: ");
        int pasta = sc.nextInt();

        double total = burger * 120 + pizza * 250 + pasta * 180;
        double gst = total * 0.05;
        total += gst;

        if (total > 1000)
            total -= total * 0.10;

        System.out.println("Total Bill Amount: " + total);
    }
}
