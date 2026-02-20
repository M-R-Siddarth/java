public class charOverflow {
    public static void main(String[] args) {
        char c = Character.MAX_VALUE;
        c++;

        System.out.println("Char overflow numeric value: " + (int) c);
    }
}
