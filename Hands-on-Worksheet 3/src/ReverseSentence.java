import java.util.*;

public class ReverseSentence {
    public static void main(String[] args) {
        System.out.println("enter the sentence: ");
        String line = new Scanner(System.in).nextLine();
        String[] words = line.split(" ");

        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
    }
}
