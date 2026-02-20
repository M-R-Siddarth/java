import java.util.*;

public class EmailCheck {
    public static void main(String[] args) {
        System.out.println("enter the email id: ");
        String email = new Scanner(System.in).nextLine();

        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');
        if (at > 0 && dot > at)
            System.out.println("Valid");
        else
            System.out.println("Invalid");
    }
}
