import java.util.*;

public class VotingSystemSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] votes = new int[3];
        boolean[] voted = new boolean[5]; // 5 users

        while (true) {
            System.out.println("\n1.Vote 2.Results 0.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("User ID (1-5): ");
                int u = sc.nextInt();

                if (!voted[u-1]) {
                    System.out.println("1.A 2.B 3.C");
                    int v = sc.nextInt();
                    votes[v-1]++;
                    voted[u-1] = true;
                } else {
                    System.out.println("Already voted");
                }
            }

            else if (ch == 2) {
                System.out.println("A = " + votes[0]);
                System.out.println("B = " + votes[1]);
                System.out.println("C = " + votes[2]);
            }

            else if (ch == 0) break;
        }
    }
}