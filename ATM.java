import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pin = 12345;
        int enteredPin;
        int choice;
        int attempts = 0;

        double balance = 1000.0;
        double amount;

        System.out.println("Welcome to the ATM");

        while (attempts < 3) {
            System.out.print("Enter your PIN: ");
            enteredPin = sc.nextInt();

            if (enteredPin == pin) {
                System.out.println("PIN accepted.");
                break;
            } else {
                System.out.println("Invalid PIN. Please try again.");
                attempts++;
            }
        }

        if (attempts == 3) {
            System.out.println("Too many failed attempts. Please try again later.");
            return;
        }

        while (true) {
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your balance is: $" + balance);
                    break;
                case 2:
                    System.out.print("Enter the amount to withdraw: $");
                    amount = sc.nextDouble();
                    if (amount > balance) {
                        System.out.println("Insufficient funds.");
                    } else {
                        balance -= amount;
                        System.out.println("Please take your cash.");
                    }
                    break;
                case 3:
                    System.out.print("Enter the amount to deposit: $");
                    amount = sc.nextDouble();
                    balance += amount;
                    System.out.println("Amount deposited successfully.");
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM.");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
