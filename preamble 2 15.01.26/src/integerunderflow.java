public class integerunderflow {
    public static void main(String[] args) {
        int min = Integer.MIN_VALUE;
        int underflow = min - 1;

        System.out.println("Min int value: " + min);
        System.out.println("After subtracting 1: " + underflow);
    }
}
