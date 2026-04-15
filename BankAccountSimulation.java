import java.util.*;

class Account {
    int accNo;
    String name;
    double balance;

    Account(int a, String n, double b) {
        accNo = a;
        name = n;
        balance = b;
    }
}

public class BankAccountSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Account> list = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Create 2.Deposit 3.Withdraw 4.Display 0.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Acc No: ");
                int no = sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Balance: ");
                double bal = sc.nextDouble();
                list.add(new Account(no, name, bal));
            }

            else if (ch == 2) {
                System.out.print("Acc No: ");
                int no = sc.nextInt();
                System.out.print("Amount: ");
                double amt = sc.nextDouble();

                for (Account a : list)
                    if (a.accNo == no) a.balance += amt;
            }

            else if (ch == 3) {
                System.out.print("Acc No: ");
                int no = sc.nextInt();
                System.out.print("Amount: ");
                double amt = sc.nextDouble();

                for (Account a : list)
                    if (a.accNo == no && a.balance >= amt)
                        a.balance -= amt;
            }

            else if (ch == 4) {
                for (Account a : list)
                    System.out.println(a.accNo+" "+a.name+" "+a.balance);
            }

            else if (ch == 0) break;
        }
    }
}
