public class longOverandUnderflow {
    public static void main(String[] args) {
        long max = Long.MAX_VALUE;
        long min = Long.MIN_VALUE;

        System.out.println("Long Overflow: " + (max + 1));
        System.out.println("Long Underflow: " + (min - 1));
    }
}
