import java.util.Scanner;

public class SupermarketBilling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] products = {
            "Rice",
            "Sugar",
            "Milk",
            "Oil",
            "Wheat",
            "Soap"
        };

        double[] prices = {
            60.0, 45.0, 30.0, 150.0, 50.0, 35.0
        };

        int[] quantities = new int[6];

        int choice;
        int quantity;

        double subtotal = 0;
        double discount;
        double gst;
        double finalAmount;

        System.out.println("WELCOME TO SUPERMARKET BILLING SYSTEM ");

        do {

            System.out.println("\n===== PRODUCT MENU =====");

            for (int i = 0; i < products.length; i++) {

                System.out.println(
                    (i + 1) + ". " + products[i] +
                    " - Rs. " + prices[i]
                );
            }

            System.out.println("7. Generate Bill");
            System.out.println("8. Exit");

            System.out.print("Enter product choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 6) {

                System.out.print("Enter quantity: ");
                quantity = sc.nextInt();

                if (quantity > 0) {

                    quantities[choice - 1] += quantity;

                    System.out.println(
                        products[choice - 1] +
                        " added successfully!"
                    );

                } else {

                    System.out.println("Invalid quantity!");
                }

            } else if (choice == 7) {

                subtotal = 0;

                System.out.println("\nCUSTOMER BILL ");

                System.out.printf(
                    "%-12s %8s %8s %10s%n",
                    "Product", "Price", "Qty", "Amount"
                );

                for (int i = 0; i < products.length; i++) {

                    if (quantities[i] > 0) {

                        double amount =
                            prices[i] * quantities[i];

                        subtotal += amount;

                        System.out.printf(
                            "%-12s %8.2f %8d %10.2f%n",
                            products[i],
                            prices[i],
                            quantities[i],
                            amount
                        );
                    }
                }

                if (subtotal == 0) {

                    System.out.println("No products selected!");

                    continue;
                }

                // Discount calculation
                if (subtotal >= 2000) {

                    discount = subtotal * 0.10;

                } else if (subtotal >= 1000) {

                    discount = subtotal * 0.05;

                } else {

                    discount = 0;
                }

                double taxableAmount = subtotal - discount;

                // Example GST calculation: 5%
                gst = taxableAmount * 0.05;

                finalAmount = taxableAmount + gst;

                System.out.println("");

                System.out.printf(
                    "Subtotal       : Rs. %.2f%n", subtotal
                );

                System.out.printf(
                    "Discount       : Rs. %.2f%n", discount
                );

                System.out.printf(
                    "GST (5%%)       : Rs. %.2f%n", gst
                );

                System.out.println("");

                System.out.printf(
                    "FINAL AMOUNT   : Rs. %.2f%n", finalAmount
                );

                System.out.println("");
                System.out.println("Thank You! Visit Again!");

                break;

            } else if (choice == 8) {

                System.out.println("Thank You!");

            } else {

                System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}