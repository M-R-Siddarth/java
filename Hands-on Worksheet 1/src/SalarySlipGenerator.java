import java.util.Scanner;

public class SalarySlipGenerator  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Basic Salary: ");
        double basic = sc.nextDouble();

        double hra = basic * 0.20;
        double da = basic * 0.10;
        double gross = basic + hra + da;
        double tax = gross * 0.05;
        double net = gross - tax;

        System.out.println("Gross Salary: " + gross);
        System.out.println("Net Salary: " + net);
    }
}
