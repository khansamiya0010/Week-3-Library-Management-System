package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== LIBRARY SYSTEM ===");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Register Member");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Remove Book");
            System.out.println("7. Search Book");
            System.out.println("8. View Statistics");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine().trim();
                    if (isbn.isEmpty()) break;

                    System.out.print("Title: ");
                    String title = sc.nextLine().trim();
                    if (title.isEmpty()) break;

                    System.out.print("Author: ");
                    String author = sc.nextLine().trim();
                    if (author.isEmpty()) break;

                    System.out.print("Year: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid year!");
                        sc.next();
                        break;
                    }
                    int year = sc.nextInt();
                    sc.nextLine();

                    library.addBook(new Book(isbn, title, author, year));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Member ID: ");
                    String id = sc.nextLine().trim();
                    if (id.isEmpty()) break;

                    System.out.print("Name: ");
                    String name = sc.nextLine().trim();
                    if (name.isEmpty()) break;

                    library.registerMember(new Member(id, name));
                    break;

                case 4:
                    System.out.print("ISBN: ");
                    String bIsbn = sc.nextLine().trim();

                    System.out.print("Member ID: ");
                    String mId = sc.nextLine().trim();

                    library.borrowBook(bIsbn, mId);
                    break;

                case 5:
                    System.out.print("ISBN: ");
                    String rIsbn = sc.nextLine().trim();

                    System.out.print("Member ID: ");
                    String rId = sc.nextLine().trim();

                    library.returnBook(rIsbn, rId);
                    break;

                case 6:
                    System.out.print("ISBN to remove: ");
                    String removeIsbn = sc.nextLine().trim();

                    library.removeBook(removeIsbn);
                    break;

                case 7:
                    System.out.print("Enter keyword: ");
                    String keyword = sc.nextLine().trim();

                    library.searchBook(keyword);
                    break;

                case 8:
                    library.showStatistics();
                    break;

                case 9:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}