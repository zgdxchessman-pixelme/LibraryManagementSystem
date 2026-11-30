/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarymanagement;

import java.util.ArrayList;

public class Library {

    // Store books and students
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Student> students = new ArrayList<>();

    // Add Book
    public void addBook(Book book) {

        books.add(book);
    }

    // Add Student
    public void addStudent(Student student) {

        students.add(student);
    }

    // View All Books
    public ArrayList<Book> getBooks() {

        return books;
    }

    // View All Students
    public ArrayList<Student> getStudents() {

        return students;
    }

    // Search Book by ID
    public Book searchBook(int id) {

        for (Book book : books) {

            if (book.getBookId() == id) {
                return book;
            }
        }

        return null;
    }

    // Search Book by Name
    public Book searchBook(String name) {

        for (Book book : books) {

            if (book.getBookName().equalsIgnoreCase(name)) {
                return book;
            }
        }

        return null;
    }

    // Delete Book
    public boolean deleteBook(int id) {

        Book book = searchBook(id);

        if (book != null && book.isAvailable()) {
            books.remove(book);
            return true;
        }

        return false;
    }

    // Issue Book
    public boolean issueBook(int id) {

        Book book = searchBook(id);

        if (book != null && book.isAvailable()) {

            book.setAvailable(false);
            return true;
        }

        return false;
    }

    // Return Book
    public boolean returnBook(int id) {

        Book book = searchBook(id);

        if (book != null && !book.isAvailable()) {

            book.setAvailable(true);
            return true;
        }

        return false;
    }
}

