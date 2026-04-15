
import java.util.*;

class Book {
    int id;
    String title;
    boolean issued;

    Book(int id, String title) {
        this.id = id;
        this.title = title;
        this.issued = false;
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> list = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add 2.Issue 3.Return 4.Display 0.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Book ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Title: ");
                String title = sc.nextLine();
                list.add(new Book(id, title));
            }

            else if (ch == 2) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                for (Book b : list)
                    if (b.id == id && !b.issued)
                        b.issued = true;
            }

            else if (ch == 3) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                for (Book b : list)
                    if (b.id == id)
                        b.issued = false;
            }

            else if (ch == 4) {
                for (Book b : list)
                    System.out.println(b.id + " " + b.title + " " +
                            (b.issued ? "Issued" : "Available"));
            }

            else if (ch == 0) break;
        }
    }
}