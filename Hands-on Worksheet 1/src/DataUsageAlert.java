import java.util.Scanner;

public class DataUsageAlert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Data Used (GB): ");
        double data = sc.nextDouble();

        if (data <= 1)
            System.out.println("Normal Usage");
        else if (data <= 3)
            System.out.println("Warning");
        else if (data <= 5)
            System.out.println("Alert");
        else
            System.out.println("Data Limit Exceeded");
    }
}
