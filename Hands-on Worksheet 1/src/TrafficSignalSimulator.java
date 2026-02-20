import java.util.Scanner;

public class TrafficSignalSimulator {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Signal Color: ");
            String color = sc.nextLine();

            if (color.equalsIgnoreCase("Red"))
                System.out.println("Stop");
            else if (color.equalsIgnoreCase("Yellow"))
                System.out.println("Ready");
            else if (color.equalsIgnoreCase("Green"))
                System.out.println("Go");
            else
                System.out.println("Invalid Signal");
        }
    }

