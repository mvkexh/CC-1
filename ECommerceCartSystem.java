import java.util.*;

class Item {
    String name;
    double price;

    Item(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class ECommerceCartSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Item> cart = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add 2.Remove 3.View Cart 0.Exit");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Product name: ");
                String name = sc.nextLine();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                cart.add(new Item(name, price));
            }

            else if (ch == 2) {
                System.out.print("Enter product name: ");
                String name = sc.nextLine();
                cart.removeIf(i -> i.name.equalsIgnoreCase(name));
            }

            else if (ch == 3) {
                double total = 0;
                for (Item i : cart) {
                    System.out.println(i.name + " " + i.price);
                    total += i.price;
                }
                System.out.println("Total = " + total);
            }

            else if (ch == 0) break;
        }
    }
}