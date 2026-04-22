package library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Book {
    private String isbn, title, author;
    private int year;
    private boolean available;
    private String borrowedBy;
    private LocalDate dueDate;

    public Book(String isbn, String title, String author, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }

    // Getters
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isAvailable() { return available; }
    public String getBorrowedBy() { return borrowedBy; }
    public LocalDate getDueDate() { return dueDate; }

    // Setters (for file loading)
    public void setAvailable(boolean available) { this.available = available; }
    public void setBorrowedBy(String borrowedBy) { this.borrowedBy = borrowedBy; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public boolean borrow(String memberId) {
        if (!available) return false;

        available = false;
        borrowedBy = memberId;
        dueDate = LocalDate.now().plusDays(14);
        return true;
    }

    public double returnBook() {
        if (available) return 0;

        double fine = 0;
        if (dueDate != null && LocalDate.now().isAfter(dueDate)) {
            long days = ChronoUnit.DAYS.between(dueDate, LocalDate.now());
            fine = days * 10;
        }

        available = true;
        borrowedBy = null;
        dueDate = null;

        return fine;
    }

    public boolean isOverdue() {
        return dueDate != null && LocalDate.now().isAfter(dueDate);
    }

    public String toString() {
        return "ISBN: " + isbn + " | " + title + " | " + author +
                " | " + year + " | " +
                (available ? "Available"
                        : "Borrowed by " + borrowedBy + " (Due: " + dueDate + ")");
    }
}