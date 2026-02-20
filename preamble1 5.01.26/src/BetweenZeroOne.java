import java.util.Scanner;

public class BetweenZeroOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input first number: ");
        double a = sc.nextDouble();

        System.out.print("Input second number: ");
        double b = sc.nextDouble();

        System.out.println(a > 0 && a < 1 && b > 0 && b < 1);
    }
}