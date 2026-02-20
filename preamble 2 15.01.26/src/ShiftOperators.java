import java.util.Scanner;

public class ShiftOperators {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("enter the value :");
        int n = inp.nextInt();

        System.out.println("Left Shift: " + (n << 1));
        System.out.println("Right Shift: " + (n >> 1));

        if ((n >> 31) == 0)
            System.out.println("Positive number");
        else
            System.out.println("Negative number");
    }
}
