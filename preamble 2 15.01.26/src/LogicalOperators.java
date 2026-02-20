import java.util.Scanner;

public class LogicalOperators {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("enter the no:");
        int a = inp.nextInt();
        int b = inp.nextInt();

        System.out.println("AND: " + (a > 30 && b > 15));
        System.out.println("OR: " + (a > 15 || b > 15));
        System.out.println("NOT: " + !(a < b));
    }
}
