public class shortUnderflow {
    public static void main(String[] args) {
        short s = Short.MIN_VALUE;
        s--;

        System.out.println("After short underflow: " + s);
    }
}
