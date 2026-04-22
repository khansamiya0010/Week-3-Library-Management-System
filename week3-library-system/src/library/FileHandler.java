package library;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileHandler {

    private final String BOOK_FILE = "data/books.txt";
    private final String MEMBER_FILE = "data/members.txt";

    private void ensureDataFolder() {
        File folder = new File("data");
        if (!folder.exists()) folder.mkdirs();
    }

    public void saveBooks(ArrayList<Book> books) {
        ensureDataFolder();

        try (PrintWriter writer = new PrintWriter(new FileWriter(BOOK_FILE))) {
            for (Book b : books) {
                writer.println(
                        b.getIsbn() + "," +
                        b.getTitle() + "," +
                        b.getAuthor() + "," +
                        b.getYear() + "," +
                        b.isAvailable() + "," +
                        (b.getBorrowedBy() == null ? "null" : b.getBorrowedBy()) + "," +
                        (b.getDueDate() == null ? "null" : b.getDueDate())
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Book> loadBooks() {
        ensureDataFolder();
        ArrayList<Book> books = new ArrayList<>();

        File file = new File(BOOK_FILE);
        if (!file.exists()) return books;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = br.readLine()) != null) {

                String[] d = line.split(",");
                if (d.length < 7) continue;

                Book b = new Book(d[0], d[1], d[2], Integer.parseInt(d[3]));
                b.setAvailable(Boolean.parseBoolean(d[4]));

                if (!b.isAvailable()) {
                    b.setBorrowedBy(d[5].equals("null") ? null : d[5]);
                    if (!d[6].equals("null")) {
                        b.setDueDate(LocalDate.parse(d[6]));
                    }
                }

                books.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return books;
    }

    public void saveMembers(ArrayList<Member> members) {
        ensureDataFolder();

        try (PrintWriter writer = new PrintWriter(new FileWriter(MEMBER_FILE))) {
            for (Member m : members) {
                writer.println(m.getId() + "," + m.getName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Member> loadMembers() {
        ensureDataFolder();
        ArrayList<Member> members = new ArrayList<>();

        File file = new File(MEMBER_FILE);
        if (!file.exists()) return members;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                if (d.length < 2) continue;

                members.add(new Member(d[0], d[1]));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return members;
    }
}