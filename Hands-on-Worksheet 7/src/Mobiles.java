import java.util.Scanner;

class Mobile {
    String brand;
    String model;
    double price;

    Mobile(String b, String m, double p) {
        brand = b;
        model = m;
        price = p;
    }

    void display() {
        System.out.println(brand + " " + model + " Price: " + price);
    }

    double getDiscountPrice(int percent) {
        return price - (price * percent / 100);
    }
}

public class Mobiles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of mobiles: ");
        int n = sc.nextInt();

        Mobile[] mobiles = new Mobile[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nMobile " + (i + 1));

            System.out.print("Enter brand: ");
            String b = sc.next();

            System.out.print("Enter model: ");
            String m = sc.next();

            System.out.print("Enter price: ");
            double p = sc.nextDouble();

            mobiles[i] = new Mobile(b, m, p);
        }

        System.out.print("\nEnter discount %: ");
        int percent = sc.nextInt();

        for (Mobile mob : mobiles) {
            mob.display();
            System.out.println("After discount: " + mob.getDiscountPrice(percent));
        }
    }
}