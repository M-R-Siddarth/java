public class ArithmeticOperators {
    public static void main(String[] args) {
        int a = Integer.MAX_VALUE;
        int b = 1;

        System.out.println("Addition: " + (a + b)); // overflow
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));
        System.out.println("Unary minus: " + (-a));
    }
}
