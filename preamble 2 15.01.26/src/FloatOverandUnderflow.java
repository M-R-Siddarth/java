//float and Double over and under flow
public class FloatOverandUnderflow {
    public static void main(String[] args) {
        float f = Float.MAX_VALUE;
        float overflow = f * 10;

        double d = Double.MIN_VALUE;
        double underflow = d / 10;

        System.out.println("Float Overflow: " + overflow);
        System.out.println("Double Underflow: " + underflow);
    }
}
