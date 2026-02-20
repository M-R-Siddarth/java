public class BitwiseOperators {
    public static void main(String[] args) {
        int a = 12; // 1100
        int b = 10; // 1010

        System.out.println("AND: " + (a & b));
        System.out.println("OR: " + (a | b));
        System.out.println("XOR: " + (a ^ b));

        int num = 0x12345678;
        System.out.println("Mask first byte: " + (num & 0xFF));
        System.out.println("Mask 16 bits: " + (num & 0xFFFF));
    }
}
