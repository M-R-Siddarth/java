    import java.util.Scanner;

    public class ATMWithdrawal {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Balance: ");
            int balance = sc.nextInt();

            System.out.print("Enter Withdrawal Amount: ");
            int withdraw = sc.nextInt();

            if (balance < 1000)
                System.out.println("Minimum balance not maintained");
            else if (withdraw % 100 != 0)
                System.out.println("Amount must be multiple of 100");
            else if (withdraw > balance)
                System.out.println("Insufficient balance");
            else {
                balance -= withdraw;
                System.out.println("Withdrawal Successful");
                System.out.println("Updated Balance: " + balance);
            }
        }
    }

