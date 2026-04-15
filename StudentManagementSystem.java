import java.util.*;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add 2.Display 3.Search 4.Delete 0.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Marks: ");
                double marks = sc.nextDouble();
                list.add(new Student(id, name, marks));
            }

            else if (ch == 2) {
                for (Student s : list)
                    System.out.println(s.id + " " + s.name + " " + s.marks);
            }

            else if (ch == 3) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                for (Student s : list)
                    if (s.id == id)
                        System.out.println(s.name + " " + s.marks);
            }

            else if (ch == 4) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                list.removeIf(s -> s.id == id);
            }

            else if (ch == 0) break;
        }
    }
}
 
    

