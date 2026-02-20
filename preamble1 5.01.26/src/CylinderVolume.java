import java.util.Scanner;

public class CylinderVolume {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        double area = radius * radius * Math.PI;
        double volume = area * length;

        System.out.println("Volume = " + volume);
    }
}
