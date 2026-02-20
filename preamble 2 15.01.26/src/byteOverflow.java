public class byteOverflow {
    public static void main(String[] args) {
        byte b = Byte.MAX_VALUE;
        b++;

        System.out.println("After byte overflow: " + b);
    }
}
