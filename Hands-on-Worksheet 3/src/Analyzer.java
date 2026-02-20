import java.util.*;

class Analyzer {
    public static void main(String[] args) {
        String text = new Scanner(System.in).nextLine();
        int vowels = 0, digits = 0, spaces = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if ("aeiouAEIOU".indexOf(c) != -1) vowels++;
            else if (Character.isDigit(c)) digits++;
            else if (c == ' ') spaces++;
        }

        System.out.println("Vowels=" + vowels);
        System.out.println("Digits=" + digits);
        System.out.println("Spaces=" + spaces);
    }
}
