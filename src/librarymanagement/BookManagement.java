/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package librarymanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookManagement extends JFrame {

    private Library library;

    private JTextField idField;
    private JTextField nameField;
    private JTextField authorField;
    private JTextField categoryField;
    private JTextArea displayArea;

    public BookManagement(Library library) {

        this.library = library;

        setTitle("Book Management");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 250));

        JLabel heading = new JLabel("BOOK MANAGEMENT");
        heading.setBounds(240, 20, 300, 35);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(new Color(25, 55, 95));
        panel.add(heading);

        JLabel idLabel = new JLabel("Book ID:");
        idLabel.setBounds(40, 90, 100, 25);
        panel.add(idLabel);

        idField = new JTextField();
        idField.setBounds(140, 90, 180, 30);
        panel.add(idField);

        JLabel nameLabel = new JLabel("Book Name:");
        nameLabel.setBounds(40, 135, 100, 25);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(140, 135, 180, 30);
        panel.add(nameField);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(40, 180, 100, 25);
        panel.add(authorLabel);

        authorField = new JTextField();
        authorField.setBounds(140, 180, 180, 30);
        panel.add(authorField);

        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(40, 225, 100, 25);
        panel.add(categoryLabel);

        categoryField = new JTextField();
        categoryField.setBounds(140, 225, 180, 30);
        panel.add(categoryField);

        JButton addButton = new JButton("Add Book");
        addButton.setBounds(40, 290, 130, 35);
        panel.add(addButton);

        JButton searchButton = new JButton("Search Book");
        searchButton.setBounds(180, 290, 140, 35);
        panel.add(searchButton);

        JButton deleteButton = new JButton("Delete Book");
        deleteButton.setBounds(40, 340, 130, 35);
        panel.add(deleteButton);

        JButton viewButton = new JButton("View All Books");
        viewButton.setBounds(180, 340, 140, 35);
        panel.add(viewButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(40, 390, 130, 35);
        panel.add(clearButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(180, 390, 140, 35);
        panel.add(backButton);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(360, 90, 350, 360);
        panel.add(scrollPane);

        // Add Book
        addButton.addActionListener(e -> {

            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText().trim();
                String author = authorField.getText().trim();
                String category = categoryField.getText().trim();

                if (name.isEmpty() || author.isEmpty()
                        || category.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Please fill all book details!");
                    return;
                }

                if (library.searchBook(id) != null) {
                    JOptionPane.showMessageDialog(this,
                            "Book ID already exists!");
                    return;
                }

                String sql = "INSERT INTO books "
           + "(book_id, book_name, author, category, available) "
           + "VALUES (?, ?, ?, ?, ?)";

try (Connection con = DBConnection.getConnection();
     PreparedStatement pst = con.prepareStatement(sql)) {

    pst.setInt(1, id);
    pst.setString(2, name);
    pst.setString(3, author);
    pst.setString(4, category);
    pst.setBoolean(5, true);

    pst.executeUpdate();

    JOptionPane.showMessageDialog(this,
            "Book Added Successfully!");

    clearFields();

} catch (SQLException ex) {
    JOptionPane.showMessageDialog(this,
            "Error adding book: " + ex.getMessage());
}

                JOptionPane.showMessageDialog(this,
                        "Book Added Successfully!");

                clearFields();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid Book ID!");
            }
        });

        // Search Book
searchButton.addActionListener(e -> {

    try {
        int id = Integer.parseInt(idField.getText());

        String sql = "SELECT * FROM books WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {

                    displayArea.setText(
                        "Book ID: " + rs.getInt("book_id")
                        + "\nBook Name: " + rs.getString("book_name")
                        + "\nAuthor: " + rs.getString("author")
                        + "\nCategory: " + rs.getString("category")
                        + "\nStatus: "
                        + (rs.getBoolean("available")
                            ? "Available" : "Issued")
                    );

                } else {
                    JOptionPane.showMessageDialog(this,
                            "Book Not Found!");
                    displayArea.setText("");
                }
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Database Error: " + ex.getMessage());
        }

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
                "Enter a valid Book ID!");
    }
});

     // Delete Book
deleteButton.addActionListener(e -> {

    try {
        int id = Integer.parseInt(idField.getText());

        String sql = "DELETE FROM books WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this,
                        "Book Deleted Successfully!");
                displayArea.setText("");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Book Not Found!");
            }
        }

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
                "Enter a valid Book ID!");

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Database Error: " + ex.getMessage());
    }
});
        

       // View All Books
viewButton.addActionListener(e -> {

    displayArea.setText("");

    String sql = "SELECT * FROM books ORDER BY book_id";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        boolean found = false;

        while (rs.next()) {

            found = true;

            displayArea.append(
                "ID: " + rs.getInt("book_id")
                + "\nName: " + rs.getString("book_name")
                + "\nAuthor: " + rs.getString("author")
                + "\nCategory: " + rs.getString("category")
                + "\nStatus: "
                + (rs.getBoolean("available")
                    ? "Available" : "Issued")
                + "\n--------------------------\n"
            );
        }

        if (!found) {
            displayArea.setText("No Books Available!");
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Database Error: " + ex.getMessage());
    }
});

        // Clear Fields
        clearButton.addActionListener(e -> {
            clearFields();
            displayArea.setText("");
        });

        // Back to Dashboard
        backButton.addActionListener(e -> {
            dispose();
            new Dashboard(library);
        });

        add(panel);
        setVisible(true);
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        authorField.setText("");
        categoryField.setText("");
    }
}

