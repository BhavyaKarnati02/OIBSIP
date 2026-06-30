import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println(" DIGITAL LIBRARY MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    library.addBook(sc);
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    library.searchBook(sc);
                    break;

                case 4:
                    library.issueBook(sc);
                    break;

                case 5:
                    library.returnBook(sc);
                    break;

                case 6:
                    library.deleteBook(sc);
                    break;

                case 7:
                    System.out.println("Thank you for using the Digital Library Management System.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}