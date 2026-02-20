import java.util.Scanner;

public class RelationalOperator {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("enter the marks:");
        int marks = inp.nextInt();

        if (marks >= 81)
            System.out.println("Grade: 9");
        else if (marks >= 61)
            System.out.println("Grade: 8");
        else if (marks >= 41)
            System.out.println("Grade: 7");
        else
            System.out.println("Fail");
    }
}
