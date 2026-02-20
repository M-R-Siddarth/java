public class integeroverflow {
    public static void main(String[] args) {
        int max = Integer.MAX_VALUE;
        int overflow = max + 1;

        System.out.println("Max int value: " + max);
        System.out.println("After adding 1: " + overflow);
    }
}
