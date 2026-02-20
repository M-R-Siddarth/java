import java.util.*;

public class Passwordcheck {
    public static void main(String[] args) {
        String pwd = new Scanner(System.in).nextLine();
        boolean hasUpper = false, hasDigit = false;

        if (pwd.length() >= 6) {
            for (int i = 0; i < pwd.length(); i++) {
                char c = pwd.charAt(i);
                if (Character.isUpperCase(c)) hasUpper = true;
                if (Character.isDigit(c)) hasDigit = true;
            }
        }

        if (hasUpper && hasDigit)
            System.out.println("Strong password");
        else
            System.out.println("Weak password");
    }
}
