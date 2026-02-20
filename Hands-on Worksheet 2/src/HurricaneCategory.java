public class HurricaneCategory {
    public static void main(String[] args) {
        int speed = Integer.parseInt(args[0]);

        if (speed < 74)
            System.out.println("Not a hurricane");
        else if (speed <= 95)
            System.out.println("Category 1");
        else if (speed <= 110)
            System.out.println("Category 2");
        else if (speed <= 130)
            System.out.println("Category 3");
        else if (speed <= 155)
            System.out.println("Category 4");
        else
            System.out.println("Category 5");
    }
}
