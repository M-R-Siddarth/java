import java.util.Scanner;

public class Cleaner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String msg = sc.nextLine();

        msg = msg.trim().toLowerCase().replace("bad", "good");
        System.out.println(msg);
    }
}
