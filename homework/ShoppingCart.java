
import java.util.ArrayList;
import java.util.Scanner;

class Product {
    String name;
    double price;
    int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotal() {
        return price * quantity;
    }

    public String toString() {
        return name + " Price: " + price + " Quantity: " + quantity;
    }
}

public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1.Add 2.Display 3.Remove");
            System.out.println("4.Update Quantity 5.Total 0.Exit");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Product name: ");
                    String name = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();

                    cart.add(new Product(name, price, quantity));
                    break;

                case 2:
                    for (Product p : cart)
                        System.out.println(p + " Subtotal: " + p.getTotal());
                    break;

                case 3:
                    System.out.print("Product name: ");
                    name = sc.nextLine();
                    boolean removed = false;

                    for (int i = 0; i < cart.size(); i++) {
                        if (cart.get(i).name.equalsIgnoreCase(name)) {
                            cart.remove(i);
                            removed = true;
                            break;
                        }
                    }

                    System.out.println(removed ? "Removed" : "Product not found");
                    break;

                case 4:
                    System.out.print("Product name: ");
                    name = sc.nextLine();
                    boolean updated = false;

                    for (Product p : cart) {
                        if (p.name.equalsIgnoreCase(name)) {
                            System.out.print("New quantity: ");
                            p.quantity = sc.nextInt();
                            updated = true;
                            break;
                        }
                    }

                    System.out.println(updated ? "Updated" : "Product not found");
                    break;

                case 5:
                    double total = 0;

                    for (Product p : cart)
                        total += p.getTotal();

                    System.out.println("Cart total: ₹" + total);
                    break;
            }
        } while (choice != 0);

        sc.close();
    }
}
