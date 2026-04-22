package library;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private FileHandler fileHandler;

    public Library() {
        fileHandler = new FileHandler();
        books = fileHandler.loadBooks();
        members = fileHandler.loadMembers();
    }

    public void addBook(Book book) {
        if (findBook(book.getIsbn()) != null) {
            System.out.println("Book already exists!");
            return;
        }
        books.add(book);
        fileHandler.saveBooks(books);
        System.out.println("Book added!");
    }

    public void removeBook(String isbn) {
        Book b = findBook(isbn);
        if (b == null) {
            System.out.println("Book not found!");
            return;
        }
        books.remove(b);
        fileHandler.saveBooks(books);
        System.out.println("Book removed!");
    }

    public void searchBook(String keyword) {
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("No books found.");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book b : books) System.out.println(b);
    }

    public void registerMember(Member m) {
        if (findMember(m.getId()) != null) {
            System.out.println("Member exists!");
            return;
        }
        members.add(m);
        fileHandler.saveMembers(members);
        System.out.println("Member registered!");
    }

    public Book findBook(String isbn) {
        for (Book b : books)
            if (b.getIsbn().equals(isbn)) return b;
        return null;
    }

    public Member findMember(String id) {
        for (Member m : members)
            if (m.getId().equals(id)) return m;
        return null;
    }

    public void borrowBook(String isbn, String memberId) {
        Book b = findBook(isbn);
        Member m = findMember(memberId);

        if (b == null || m == null) {
            System.out.println("Invalid book/member!");
            return;
        }

        if (b.borrow(memberId)) {
            m.borrowBook(isbn);
            fileHandler.saveBooks(books);
            fileHandler.saveMembers(members);
            System.out.println("Borrowed! Due: " + b.getDueDate());
        } else {
            System.out.println("Book already borrowed!");
        }
    }

    public void returnBook(String isbn, String memberId) {
        Book b = findBook(isbn);
        Member m = findMember(memberId);

        if (b == null || m == null) {
            System.out.println("Invalid book/member!");
            return;
        }

        double fine = b.returnBook();
        m.returnBook(isbn);

        fileHandler.saveBooks(books);
        fileHandler.saveMembers(members);

        System.out.println("Returned!");
        if (fine > 0) System.out.println("Fine: ₹" + fine);
    }

    public void showStatistics() {
        int available = 0, borrowed = 0, overdue = 0;

        for (Book b : books) {
            if (b.isAvailable()) available++;
            else {
                borrowed++;
                if (b.isOverdue()) overdue++;
            }
        }

        System.out.println("Total Books: " + books.size());
        System.out.println("Available: " + available);
        System.out.println("Borrowed: " + borrowed);
        System.out.println("Overdue: " + overdue);
        System.out.println("Members: " + members.size());
    }
}