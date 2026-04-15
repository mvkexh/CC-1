import java.util.*;
import java.io.*;

public class FileBasedContactManagementSystem {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        File file = new File("contacts.txt");

        while (true) {
            System.out.println("\n1.Add 2.View 0.Exit");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                FileWriter fw = new FileWriter(file, true);
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Phone: ");
                String phone = sc.nextLine();

                fw.write(name + " - " + phone + "\n");
                fw.close();
            }

            else if (ch == 2) {
                Scanner fr = new Scanner(file);
                while (fr.hasNextLine())
                    System.out.println(fr.nextLine());
                fr.close();
            }

            else if (ch == 0) break;
        }
    }
}