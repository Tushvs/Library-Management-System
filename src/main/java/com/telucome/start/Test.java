package com.telucome.start;

import java.util.*;


class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean available;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean status) {
        this.available = status;
    }

    public void display() {
        System.out.println(bookId + " | " + title + " | " + author + " | " + (available ? "Available" : "Issued"));
    }
}

class Member {
    protected int memberId;
    protected String name;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public int getMemberId() { return memberId; }
}

// Inheritance
class StudentMember extends Member {
    public StudentMember(int memberId, String name) {
        super(memberId, name);
    }
}


class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private HashMap<Integer, List<Book>> issuedBooks = new HashMap<>();


    public void addBook(Book book) {
        books.add(book);
    }


    public void displayBooks() {
        for (Book b : books) {
            b.display();
        }
    }


    public void issueBook(int memberId, int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId && b.isAvailable()) {
                b.setAvailable(false);

                issuedBooks.putIfAbsent(memberId, new ArrayList<>());
                issuedBooks.get(memberId).add(b);

                System.out.println("Book issued successfully.");
                return;
            }
        }
        System.out.println("Book not available.");
    }


    public void returnBook(int memberId, int bookId) {
        if (issuedBooks.containsKey(memberId)) {
            List<Book> list = issuedBooks.get(memberId);

            for (Book b : list) {
                if (b.getBookId() == bookId) {
                    b.setAvailable(true);
                    list.remove(b);
                    System.out.println("Book returned.");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }


    public void search(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.display();
            }
        }
    }

    public void searchByAuthor(String author) {
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                b.display();
            }
        }
    }
}


public class Test {
    public static void main(String[] args) {
        Library lib = new Library();

        lib.addBook(new Book(1, "Java Basics", "James"));
        lib.addBook(new Book(2, "DSA", "Mark"));
        lib.addBook(new Book(3, "OOP Concepts", "John"));

        lib.displayBooks();

        StudentMember m1 = new StudentMember(101, "Tushar");

        lib.issueBook(101, 1);
        lib.displayBooks();

        lib.returnBook(101, 1);
        lib.displayBooks();

        System.out.println("Search by title:");
        lib.search("DSA");

        System.out.println("Search by author:");
        lib.searchByAuthor("John");
    }
}
