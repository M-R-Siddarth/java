public class ProjectileMotion {
    public static void main(String[] args) {
        double theta = Math.toRadians(Double.parseDouble(args[0]));
        double g = 9.8;
        double u = 100;
        double wind = 20;

        for (double x = 0; x <= 100; x += 10) {
            double y = x * Math.tan(theta) -
                    (g * x * x) / (2 * u * u * Math.cos(theta) * Math.cos(theta));
            System.out.println("x=" + x + " y=" + y);
        }
    }
}
