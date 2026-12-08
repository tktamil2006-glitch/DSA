
import java.util.HashSet;
import java.util.Scanner;

public class EmailManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<String> emails = new HashSet<>();
        int choice;

        do {
            System.out.println("\n1.Add 2.Search 3.Remove 4.Display 0.Exit");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter email: ");
                    String email = sc.nextLine().trim().toLowerCase();

                    if (emails.add(email))
                        System.out.println("Email added");
                    else
                        System.out.println("Duplicate email");
                    break;

                case 2:
                    System.out.print("Enter email: ");
                    email = sc.nextLine().trim().toLowerCase();
                    System.out.println(emails.contains(email)
                            ? "Email found" : "Email not found");
                    break;

                case 3:
                    System.out.print("Enter email: ");
                    email = sc.nextLine().trim().toLowerCase();
                    System.out.println(emails.remove(email)
                            ? "Email removed" : "Email not found");
                    break;

                case 4:
                    System.out.println(emails);
                    break;
            }
        } while (choice != 0);

        sc.close();
    }
}
