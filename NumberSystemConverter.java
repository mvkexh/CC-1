import java.util.*;

public class NumberSystemConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Dec->Bin 2.Dec->Oct 3.Dec->Hex 0.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Decimal: ");
                int n = sc.nextInt();
                System.out.println("Binary = " + Integer.toBinaryString(n));
            }

            else if (ch == 2) {
                System.out.print("Decimal: ");
                int n = sc.nextInt();
                System.out.println("Octal = " + Integer.toOctalString(n));
            }

            else if (ch == 3) {
                System.out.print("Decimal: ");
                int n = sc.nextInt();
                System.out.println("Hex = " + Integer.toHexString(n));
            }

            else if (ch == 0) break;
        }
    }
}