import java.util.*;

class Wordcount {
    public static void main(String[] args) {
        System.out.println("enter a sentence:");
        String line = new Scanner(System.in).nextLine();
        String[] words = line.split("\\s+");
        System.out.println(words.length + " words");
    }
}
