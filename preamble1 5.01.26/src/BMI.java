import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Enter height (meters): ");
        double height = sc.nextDouble();

        System.out.print("Enter gender (M/F): ");
        char gender = sc.next().charAt(0);

        double bmi = weight / (height * height);

        if ((gender == 'M' || gender == 'm') && bmi >= 27.8)
            System.out.println("Obese");
        else if ((gender == 'F' || gender == 'f') && bmi >= 25)
            System.out.println("Obese");
        else
            System.out.println("Not Obese");
    }
}
