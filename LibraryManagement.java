import java.util.Scanner;

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String[] bookNames = new String[10];
        String[] bookAuthors = new String[10];
        int[][] bookDetails = new int[10][2]; 
        int count = 0; 
        int choice; 
        int searchId;
        int found;

        do { 
            System.out.println("Library Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Display All Books");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
        switch (choice) {
            case 1:
                if (count < 10) {
                    System.out.print("Enter Book Name: ");
                    sc.nextLine(); 
                    bookNames[count] = sc.nextLine();
                    System.out.print("Enter Book Author: ");
                    bookAuthors[count] = sc.nextLine();
                    System.out.print("Enter Book ID: ");
                    bookDetails[count][0] = sc.nextInt();
                    System.out.print("Enter Number of Copies: ");
                    bookDetails[count][1] = sc.nextInt();
                    count++;
                } else {
                    System.out.println("Library is full. Cannot add more books.");
                }
                break;
            case 2:
                System.out.print("Enter Book ID to search: ");
                searchId = sc.nextInt();
                found = -1;
                for (int i = 0; i < count; i++) {
                    if (bookDetails[i][0] == searchId) {
                        found = i;
                        break;
                    }
                }
                if (found != -1) {
                    System.out.println("Book Found:");
                    System.out.println("Name: " + bookNames[found]);
                    System.out.println("Author: " + bookAuthors[found]);
                    System.out.println("ID: " + bookDetails[found][0]);
                    System.out.println("Copies: " + bookDetails[found][1]);
                } else {
                    System.out.println("Book not found.");
                }
                break;
            case 3:
                if (count == 0) {
                    System.out.println("No books in the library.");
                } else {
                    System.out.println("All Books:");
                    for (int i = 0; i < count; i++) {
                        System.out.println((i + 1) + ". Name: " + bookNames[i] + ", Author: " + bookAuthors[i] + ", ID: " + bookDetails[i][0] + ", Copies: " + bookDetails[i][1]);
                    }
                }
                break;
            case 4:
                System.out.println("Exiting the system.");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
        } while (choice != 4);
    }    
    
}
