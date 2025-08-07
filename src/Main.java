import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        // Sample data
        library.addBook(new Book(1, "Java Programming"));
        library.addBook(new Book(2, "Python Basics"));
        library.addBook(new Book(3, "Math"));
        library.addBook(new Book(4, "Physics"));
        library.addBook(new Book(5, "Science"));
        library.addBook(new Book(6, "economics"));
        library.addBook(new Book(7, "Data structure and algorithm"));
        library.addUser(new User(1001, "Alice"));
        library.addUser(new User(1002, "Bob"));
        library.addUser(new User(1003, "Amit"));
        library.addUser(new User(1004, "kapil"));
        library.addUser(new User(1005, "Ganesh"));
        library.addUser(new User(1006, "Arvind"));
        library.addUser(new User(1007, "Mukesh"));
        library.addUser(new User(1008, "Rakesh"));


        int choice;

        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Show all books");
            System.out.println("2. Issue book");
            System.out.println("3. Return book");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    library.showAllBooks();
                    break;
                case 2:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();
                    library.issueBook(issueId);
                    break;
                case 3:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    library.returnBook(returnId);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}
