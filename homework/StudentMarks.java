
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Double> marks = new HashMap<>();
        int choice;

        do {
            System.out.println("\n1.Add 2.Update 3.Search");
            System.out.println("4.Highest 5.Average 6.Passed 7.Display 0.Exit");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Student name: ");
                    String name = sc.nextLine();

                    if (marks.containsKey(name)) {
                        System.out.println("Student already exists");
                        break;
                    }

                    System.out.print("Marks: ");
                    double score = sc.nextDouble();

                    marks.put(name, score);
                    System.out.println("Marks added");
                    break;

                case 2:
                    System.out.print("Student name: ");
                    name = sc.nextLine();

                    if (marks.containsKey(name)) {
                        System.out.print("New marks: ");
                        marks.put(name, sc.nextDouble());
                        System.out.println("Marks updated");
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 3:
                    System.out.print("Student name: ");
                    name = sc.nextLine();

                    if (marks.containsKey(name))
                        System.out.println("Marks: " + marks.get(name));
                    else
                        System.out.println("Student not found");
                    break;

                case 4:
                    if (marks.isEmpty()) {
                        System.out.println("No student records");
                        break;
                    }

                    String topper = "";
                    double highest = -1;

                    for (Map.Entry<String, Double> e : marks.entrySet()) {
                        if (e.getValue() > highest) {
                            highest = e.getValue();
                            topper = e.getKey();
                        }
                    }

                    System.out.println("Highest scorer: " + topper);
                    System.out.println("Highest marks: " + highest);
                    break;

                case 5:
                    double total = 0;

                    for (double scoreValue : marks.values())
                        total += scoreValue;

                    if (marks.isEmpty())
                        System.out.println("No student records");
                    else
                        System.out.println("Average: " + total / marks.size());
                    break;

                case 6:
                    for (Map.Entry<String, Double> e : marks.entrySet()) {
                        if (e.getValue() >= 35)
                            System.out.println(e.getKey() + " " + e.getValue());
                    }
                    break;

                case 7:
                    for (Map.Entry<String, Double> e : marks.entrySet())
                        System.out.println(e.getKey() + " " + e.getValue());
                    break;
            }
        } while (choice != 0);

        sc.close();
    }
}
