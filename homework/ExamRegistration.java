
import java.util.HashSet;
import java.util.Scanner;

public class ExamRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> participants = new HashSet<>();
        int choice;

        do {
            System.out.println("\n1.Register 2.Check 3.Cancel");
            System.out.println("4.Count Participants 5.Display 0.Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Student ID: ");
                    int id = sc.nextInt();

                    if (participants.add(id))
                        System.out.println("Registration successful");
                    else
                        System.out.println("Already registered");
                    break;

                case 2:
                    System.out.print("Student ID: ");
                    id = sc.nextInt();
                    System.out.println(participants.contains(id)
                            ? "Registered" : "Not registered");
                    break;

                case 3:
                    System.out.print("Student ID: ");
                    id = sc.nextInt();
                    System.out.println(participants.remove(id)
                            ? "Registration cancelled" : "ID not found");
                    break;

                case 4:
                    System.out.println("Total participants: "
                            + participants.size());
                    break;

                case 5:
                    System.out.println(participants);
                    break;
            }
        } while (choice != 0);

        sc.close();
    }
}
