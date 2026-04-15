import java.util.*;

public class RailwayReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean[] seats = new boolean[5]; // 5 seats

        while (true) {
            System.out.println("\n1.Book 2.Cancel 3.View 0.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Seat No (1-5): ");
                int s = sc.nextInt();

                if (!seats[s-1]) {
                    seats[s-1] = true;
                    System.out.println("Booked");
                } else {
                    System.out.println("Already booked");
                }
            }

            else if (ch == 2) {
                System.out.print("Seat No: ");
                int s = sc.nextInt();
                seats[s-1] = false;
            }

            else if (ch == 3) {
                for (int i = 0; i < seats.length; i++)
                    System.out.println("Seat " + (i+1) + " : " +
                            (seats[i] ? "Booked" : "Available"));
            }

            else if (ch == 0) break;
        }
    }
}