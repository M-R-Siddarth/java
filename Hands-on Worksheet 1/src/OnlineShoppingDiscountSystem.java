import java.util.Scanner;

public class OnlineShoppingDiscountSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Purchase Amount: ");
        double amount = sc.nextDouble();

        double discount = 0;

        if (amount >= 10000)
            discount = 0.30;
        else if (amount >= 5000)
            discount = 0.20;
        else if (amount >= 1000)
            discount = 0.10;

        double finalAmount = amount - (amount * discount);
        System.out.println("Final Payable Amount: " + finalAmount);
    }
}
