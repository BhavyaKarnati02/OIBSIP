import java.util.Scanner;

class Library {

    Book[] books = new Book[100];
    int count = 0;

    // Add Book
    public void addBook(Scanner sc) {

        Book book = new Book();

        System.out.print("Enter Book ID: ");
        book.bookId = sc.nextLine();

        System.out.print("Enter Book Name: ");
        book.bookName = sc.nextLine();

        System.out.print("Enter Author Name: ");
        book.authorName = sc.nextLine();

        book.status = "Available";

        books[count] = book;
        count++;

        System.out.println("Book added successfully.");
    }

    // View Books
    public void viewBooks() {

        if (count == 0) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n========== LIBRARY BOOKS ==========");

        for (int i = 0; i < count; i++) {

            System.out.println("----------------------------------");
            System.out.println("Book ID     : " + books[i].bookId);
            System.out.println("Book Name   : " + books[i].bookName);
            System.out.println("Author Name : " + books[i].authorName);
            System.out.println("Status      : " + books[i].status);
            System.out.println("----------------------------------");
        }
    }

    // Search Book
    public void searchBook(Scanner sc) {

        if (count == 0) {
            System.out.println("No books available.");
            return;
        }

        System.out.print("Enter Book ID to search: ");
        String searchId = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (searchId.equals(books[i].bookId)) {

                System.out.println("\nBook Found");
                System.out.println("----------------------------------");
                System.out.println("Book ID     : " + books[i].bookId);
                System.out.println("Book Name   : " + books[i].bookName);
                System.out.println("Author Name : " + books[i].authorName);
                System.out.println("Status      : " + books[i].status);
                System.out.println("----------------------------------");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    // Issue Book
    public void issueBook(Scanner sc) {

        if (count == 0) {
            System.out.println("No books available.");
            return;
        }

        System.out.print("Enter Book ID to issue: ");
        String issueId = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (issueId.equals(books[i].bookId)) {

                found = true;

                if (books[i].status.equals("Available")) {

                    books[i].status = "Issued";
                    System.out.println("Book issued successfully.");

                } else {

                    System.out.println("Book is already issued.");

                }

                break;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    // Return Book
    public void returnBook(Scanner sc) {

        if (count == 0) {
            System.out.println("No books available.");
            return;
        }

        System.out.print("Enter Book ID to return: ");
        String returnId = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (returnId.equals(books[i].bookId)) {

                found = true;

                if (books[i].status.equals("Issued")) {

                    books[i].status = "Available";
                    System.out.println("Book returned successfully.");

                } else {

                    System.out.println("Book is already available.");

                }

                break;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    // Delete Book
    public void deleteBook(Scanner sc) {

        if (count == 0) {
            System.out.println("No books available.");
            return;
        }

        System.out.print("Enter Book ID to delete: ");
        String deleteId = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (deleteId.equals(books[i].bookId)) {

                found = true;

                for (int j = i; j < count - 1; j++) {
                    books[j] = books[j + 1];
                }

                books[count - 1] = null;
                count--;

                System.out.println("Book deleted successfully.");
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }
}