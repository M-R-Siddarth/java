import java.util.*;

class Duplicate_name_finder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine().trim().toUpperCase();

        String[] parts = name.split("\\s+");
        System.out.print(name + " | Initials: ");
        for (String p : parts) {
            System.out.print(p.charAt(0) + ".");
        }
    }
}
