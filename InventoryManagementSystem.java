import java.util.*;

class Product {
    int id;
    String name;
    int qty;
    double price;

    Product(int id, String name, int qty, double price) {
        this.id = id;
        this.name = name;
        this.qty = qty;
        this.price = price;
    }
}

public class InventoryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> list = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add 2.Update 3.Display 0.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Qty: ");
                int qty = sc.nextInt();
                System.out.print("Price: ");
                double price = sc.nextDouble();

                list.add(new Product(id, name, qty, price));
            }

            else if (ch == 2) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                System.out.print("New Qty: ");
                int q = sc.nextInt();

                for (Product p : list)
                    if (p.id == id)
                        p.qty = q;
            }

            else if (ch == 3) {
                double total = 0;
                for (Product p : list) {
                    System.out.println(p.id+" "+p.name+" "+p.qty+" "+p.price);
                    total += p.qty * p.price;
                }
                System.out.println("Total Value = " + total);
            }

            else if (ch == 0) break;
        }
    }
}