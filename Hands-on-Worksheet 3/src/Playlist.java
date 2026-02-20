import java.util.*;

public class Playlist {
    public static void main(String[] args) {
        System.out.println("enter the songs ");
        Scanner sc = new Scanner(System.in);
        String[] songs = {"A", "B", "C"};
        String search = sc.nextLine();

        for (int i = 0; i < songs.length; i++) {
            if (songs[i].equals(search)) {
                System.out.println("Found at position " + (i + 1));
                return;
            }
        }
        System.out.println("Not found");
    }
}
