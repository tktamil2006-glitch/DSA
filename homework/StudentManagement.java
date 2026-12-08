
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String department;
    double marks;

    Student(int id, String name, String department, double marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + department + " " + marks;
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1.Add 2.Display 3.Search");
            System.out.println("4.Update Marks 5.Delete 6.Above 80 0.Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Marks: ");
                    double marks = sc.nextDouble();

                    students.add(new Student(id, name, dept, marks));
                    System.out.println("Student added");
                    break;

                case 2:
                    for (Student s : students)
                        System.out.println(s);
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    boolean found = false;

                    for (Student s : students) {
                        if (s.id == id) {
                            System.out.println(s);
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Student not found");
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    found = false;

                    for (Student s : students) {
                        if (s.id == id) {
                            System.out.print("New marks: ");
                            s.marks = sc.nextDouble();
                            found = true;
                            System.out.println("Marks updated");
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Student not found");
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    found = false;

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).id == id) {
                            students.remove(i);
                            found = true;
                            System.out.println("Student deleted");
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Student not found");
                    break;

                case 6:
                    for (Student s : students) {
                        if (s.marks > 80)
                            System.out.println(s);
                    }
                    break;
            }
        } while (choice != 0);

        sc.close();
    }
}
