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

public class IssueReturnManagement extends JFrame {

    Library library;

    public IssueReturnManagement(Library library) {
        this.library = library;

        setTitle("Issue and Return Book");
        setSize(400, 300);
        setLayout(new GridLayout(6, 1, 10, 10));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Issue / Return Book", JLabel.CENTER);

        JTextField bookIdField = new JTextField();
        bookIdField.setBorder(
            BorderFactory.createTitledBorder("Enter Book ID")
        );

        JTextField studentIdField = new JTextField();
studentIdField.setBorder(
    BorderFactory.createTitledBorder("Enter Student ID")
);
        JButton issueButton = new JButton("Issue Book");
        JButton returnButton = new JButton("Return Book");
        JButton backButton = new JButton("Back");

        add(title);
        add(bookIdField);
        add(studentIdField);
        add(issueButton);
        add(returnButton);
        add(backButton);

        issueButton.addActionListener(e -> {
    try {
        int bookId = Integer.parseInt(bookIdField.getText().trim());
        int studentId = Integer.parseInt(studentIdField.getText().trim());

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this,
                        "Database connection failed!");
                return;
            }

            con.setAutoCommit(false);

            try {
                // Check Student
                String studentSql =
                        "SELECT student_id FROM students WHERE student_id = ?";

                try (PreparedStatement pst =
                        con.prepareStatement(studentSql)) {

                    pst.setInt(1, studentId);

                    try (ResultSet rs = pst.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            JOptionPane.showMessageDialog(this,
                                    "Student not found!");
                            return;
                        }
                    }
                }

                // Check Book Availability
                String bookSql =
                        "SELECT book_id FROM books "
                        + "WHERE book_id = ? AND available = TRUE";

                try (PreparedStatement pst =
                        con.prepareStatement(bookSql)) {

                    pst.setInt(1, bookId);

                    try (ResultSet rs = pst.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            JOptionPane.showMessageDialog(this,
                                    "Book not found or already issued!");
                            return;
                        }
                    }
                }

                // Insert Issue Record
                String insertSql =
                        "INSERT INTO issue_records "
                        + "(student_id, book_id, issue_date, status) "
                        + "VALUES (?, ?, CURRENT_DATE, 'ISSUED')";

                try (PreparedStatement pst =
                        con.prepareStatement(insertSql)) {

                    pst.setInt(1, studentId);
                    pst.setInt(2, bookId);
                    pst.executeUpdate();
                }

                // Mark Book as Unavailable
                String updateSql =
                        "UPDATE books SET available = FALSE "
                        + "WHERE book_id = ?";

                try (PreparedStatement pst =
                        con.prepareStatement(updateSql)) {

                    pst.setInt(1, bookId);
                    pst.executeUpdate();
                }

                con.commit();

                JOptionPane.showMessageDialog(this,
                        "Book issued successfully!");

                bookIdField.setText("");
                studentIdField.setText("");

            } catch (SQLException ex) {
                con.rollback();
                throw ex;
            }
        }

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
                "Enter valid Book ID and Student ID!");

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Database Error: " + ex.getMessage());
    }
});
        // Return Book Button
returnButton.addActionListener(e -> {

    try {
        int bookId = Integer.parseInt(bookIdField.getText().trim());
        int studentId = Integer.parseInt(studentIdField.getText().trim());

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this,
                        "Database connection failed!");
                return;
            }

            con.setAutoCommit(false);

            try {
                // Update Issue Record
                String issueSql =
                        "UPDATE issue_records "
                        + "SET return_date = CURRENT_DATE, status = 'RETURNED' "
                        + "WHERE book_id = ? AND student_id = ? "
                        + "AND status = 'ISSUED'";

                int rowsUpdated;

                try (PreparedStatement pst =
                        con.prepareStatement(issueSql)) {

                    pst.setInt(1, bookId);
                    pst.setInt(2, studentId);

                    rowsUpdated = pst.executeUpdate();
                }

                if (rowsUpdated == 0) {
                    con.rollback();

                    JOptionPane.showMessageDialog(this,
                            "No active issue record found!");

                    return;
                }

                // Make Book Available Again
                String bookSql =
                        "UPDATE books SET available = TRUE "
                        + "WHERE book_id = ?";

                try (PreparedStatement pst =
                        con.prepareStatement(bookSql)) {

                    pst.setInt(1, bookId);
                    pst.executeUpdate();
                }

                con.commit();

                JOptionPane.showMessageDialog(this,
                        "Book returned successfully!");

                bookIdField.setText("");
                studentIdField.setText("");

            } catch (SQLException ex) {
                con.rollback();
                throw ex;
            }
        }

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
                "Enter valid Book ID and Student ID!");

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Database Error: " + ex.getMessage());
    }
});

// Back Button
backButton.addActionListener(e -> {
    dispose();
});

setVisible(true);

} // End of constructor

} // End of class