/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarymanagement;

public class Book {

    // Private variables (Encapsulation)
    private int bookId;
    private String bookName;
    private String author;
    private String category;
    private boolean available;

    // Constructor
    public Book(int bookId, String bookName,
                String author, String category) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        this.available = true;
    }

    // Getter methods
    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setter methods
    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Display book information
    public void displayBook() {

        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Category: " + category);
        System.out.println("Status: " +
                (available ? "Available" : "Issued"));
    }
}

