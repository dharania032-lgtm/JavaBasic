
import java.util.Scanner;


public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = new String[5];
        int[][] marks = new int[5][3];
        int count = 0;
        int choice;
        do {
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume the newline character
            switch (choice) {
                case 1:
                    if (count < 5) {
                        System.out.print("Enter student name: ");
                        names[count] = sc.nextLine();
                        System.out.print("Enter marks for subject 1: ");
                        marks[count][0] = sc.nextInt();
                        System.out.print("Enter marks for subject 2: ");
                        marks[count][1] = sc.nextInt();
                        System.out.print("Enter marks for subject 3: ");
                        marks[count][2] = sc.nextInt();
                        count++;
                    } else {
                        System.out.println("Student limit reached. Cannot add more students.");
                    }
                    break;
                case 2:
                    if (count > 0) {
                        System.out.println("Students:");
                        for (int i = 0; i < count; i++) {
                            System.out.println("Name: " + names[i]);
                            System.out.println("Marks - Subject 1: " + marks[i][0] + ", Subject 2: " + marks[i][1] + ", Subject 3: " + marks[i][2]);
                        }
                    } else {
                        System.out.println("No students to display.");
                    }
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
        sc.close();
    }
}