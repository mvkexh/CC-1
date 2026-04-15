import java.util.*;

class Room {
    int roomNo;
    boolean booked;

    Room(int roomNo) {
        this.roomNo = roomNo;
        this.booked = false;
    }
}

public class HotelRoomBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Room> list = new ArrayList<>();

        // create 5 rooms
        for (int i = 1; i <= 5; i++)
            list.add(new Room(i));

        while (true) {
            System.out.println("\n1.Book 2.Cancel 3.Display 0.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Room No: ");
                int no = sc.nextInt();

                for (Room r : list)
                    if (r.roomNo == no && !r.booked)
                        r.booked = true;
            }

            else if (ch == 2) {
                System.out.print("Room No: ");
                int no = sc.nextInt();

                for (Room r : list)
                    if (r.roomNo == no)
                        r.booked = false;
            }

            else if (ch == 3) {
                for (Room r : list)
                    System.out.println("Room " + r.roomNo + " : " +
                            (r.booked ? "Booked" : "Available"));
            }

            else if (ch == 0) break;
        }
    }
}