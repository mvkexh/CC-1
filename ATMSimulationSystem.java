import java.util.*;

public class ATMSimulationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pin = 1234;
        double balance = 1000;

        System.out.print("Enter PIN: ");
        int p = sc.nextInt();

        if (p != pin) {
            System.out.println("Wrong PIN");
            return;
        }

        while (true) {
            System.out.println("\n1.Withdraw 2.Deposit 3.Balance 0.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Amount: ");
                double amt = sc.nextDouble();
                if (amt <= balance)
                    balance -= amt;
            }

            else if (ch == 2) {
                System.out.print("Amount: ");
                double amt = sc.nextDouble();
                balance += amt;
            }

            else if (ch == 3) {
                System.out.println("Balance = " + balance);
            }

            else if (ch == 0) break;
        }
    }
}