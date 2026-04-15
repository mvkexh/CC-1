import java.util.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double netSalary() {
        double tax = salary * 0.10;
        return salary - tax;
    }
}

public class EmployeePayrollSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> list = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add 2.Display 0.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Salary: ");
                double sal = sc.nextDouble();

                list.add(new Employee(id, name, sal));
            }

            else if (ch == 2) {
                for (Employee e : list)
                    System.out.println(e.id + " " + e.name +
                            " Net Salary: " + e.netSalary());
            }

            else if (ch == 0) break;
        }
    }
}