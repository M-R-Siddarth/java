import java.util.*;

class Marks {
    public static void main(String[] args) {
        System.out.println("enter the marks: ");
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5];
        int sum = 0, min, max;

        for (int i = 0; i < 5; i++) {
            marks[i] = sc.nextInt();
            sum += marks[i];
        }

        min = max = marks[0];
        for (int m : marks) {
            if (m > max) max = m;
            if (m < min) min = m;
        }

        System.out.println("Avg=" + (sum / 5));
        System.out.println("Max=" + max);
        System.out.println("Min=" + min);
    }
}
