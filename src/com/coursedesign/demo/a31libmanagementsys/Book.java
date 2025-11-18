package com.coursedesign.demo.a31libmanagementsys;

public class Book {
    private String isbn;
    private String name;
    private String author;
    private int inventory;

    public Book() {
    }

    public Book(String isbn, String name, String author, int inventory) {
        this.isbn = isbn;
        this.name = name;
        this.author = author;
        this.inventory = inventory;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getInventory() {
        return inventory;
    }

    public void setInventory(int inventory) {
        this.inventory = inventory;
    }

    @Override
    public String toString() {
        return "Book{" +
                "isbn=" + isbn +
                ", name='" + name + '\'' +
                ", author='" + author + '\'' +
                ", inventory=" + inventory +
                '}';
    }
}
