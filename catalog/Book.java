package catalog;

import java.util.ArrayList;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private ArrayList<String> tags;

    public Book(int bookId, String title, String author, ArrayList<String> tags) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.tags = new ArrayList<>(tags);
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public ArrayList<String> getTags() {
        return new ArrayList<>(tags);
    }

    public void displayInfo() {
        System.out.println("Accession Number: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Tags: " + String.join(", ", tags));
        System.out.println("--------------------------------");
    }

    @Override
    public String toString() {
        return bookId + " - " + title + " by " + author;
    }
}
