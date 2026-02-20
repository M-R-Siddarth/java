public class LoginCheck {
    public static void main(String[] args) {
        String s1 = "user";
        String s2 = new String("user");

        System.out.println("s1 == s2 : " + (s1 == s2));
        System.out.println("s1.equals(s2) : " + s1.equals(s2));
    }
}
