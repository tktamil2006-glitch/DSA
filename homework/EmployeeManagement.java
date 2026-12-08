
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return name + " Salary: ₹" + salary;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Employee> employees = new HashMap<>();
        int choice;

        do {
            System.out.println("\n1.Add 2.Search 3.Update Salary");
            System.out.println("4.Remove 5.Salary Above 50000 6.Display 0.Exit");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (employees.containsKey(id)) {
                        System.out.println("ID already exists");
                        break;
                    }

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Salary: ");
                    double salary = sc.nextDouble();

                    employees.put(id, new Employee(name, salary));
                    System.out.println("Employee added");
                    break;

                case 2:
                    System.out.print("Employee ID: ");
                    id = sc.nextInt();

                    if (employees.containsKey(id))
                        System.out.println(employees.get(id));
                    else
                        System.out.println("Employee not found");
                    break;

                case 3:
                    System.out.print("Employee ID: ");
                    id = sc.nextInt();

                    if (employees.containsKey(id)) {
                        System.out.print("New salary: ");
                        employees.get(id).salary = sc.nextDouble();
                        System.out.println("Salary updated");
                    } else {
                        System.out.println("Employee not found");
                    }
                    break;

                case 4:
                    System.out.print("Employee ID: ");
                    id = sc.nextInt();

                    System.out.println(employees.remove(id) != null
                            ? "Employee removed" : "Employee not found");
                    break;

                case 5:
                    for (Map.Entry<Integer, Employee> e : employees.entrySet()) {
                        if (e.getValue().salary > 50000)
                            System.out.println(e.getKey() + " " + e.getValue());
                    }
                    break;

                case 6:
                    for (Map.Entry<Integer, Employee> e : employees.entrySet())
                        System.out.println(e.getKey() + " " + e.getValue());
                    break;
            }
        } while (choice != 0);

        sc.close();
    }
}
