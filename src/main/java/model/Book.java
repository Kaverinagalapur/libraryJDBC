package model;

public class Book {
    private int id;
    private String title;
    private String author;
    private int publishedYear;
    private int copies;

    public Book(int id, String title, String author, int publishedYear, int copies) {
        this.id = id; this.title = title; this.author = author;
        this.publishedYear = publishedYear; this.copies = copies;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author + " | " + publishedYear + " | " + copies;
    }
}

