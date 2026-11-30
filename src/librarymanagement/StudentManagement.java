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


public class StudentManagement extends JFrame {

    private Library  library;

    private JTextField idField;
    private JTextField nameField;
    private JTextField courseField;
    private JTextArea displayArea;

    public StudentManagement(Library library) {

        this.library = library;

        setTitle("Student Management");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 250));

        JLabel heading = new JLabel("STUDENT MANAGEMENT");
        heading.setBounds(180, 20, 350, 35);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(new Color(25, 55, 95));
        panel.add(heading);

        JLabel idLabel = new JLabel("Student ID:");
        idLabel.setBounds(40, 90, 100, 25);
        panel.add(idLabel);

        idField = new JTextField();
        idField.setBounds(140, 90, 180, 30);
        panel.add(idField);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(40, 140, 100, 25);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(140, 140, 180, 30);
        panel.add(nameField);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(40, 190, 100, 25);
        panel.add(courseLabel);

        courseField = new JTextField();
        courseField.setBounds(140, 190, 180, 30);
        panel.add(courseField);

        JButton addButton = new JButton("Add Student");
        addButton.setBounds(40, 250, 130, 35);
        panel.add(addButton);

        JButton searchButton = new JButton("Search Student");
        searchButton.setBounds(180, 250, 150, 35);
        panel.add(searchButton);

        JButton viewButton = new JButton("View Students");
        viewButton.setBounds(40, 300, 130, 35);
        panel.add(viewButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(180, 300, 150, 35);
        panel.add(clearButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(110, 360, 130, 35);
        panel.add(backButton);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(370, 90, 280, 320);
        panel.add(scrollPane);

        // Add Student
       addButton.addActionListener(e -> {

    try {
        int id = Integer.parseInt(idField.getText().trim());

        String name = nameField.getText().trim();
        String course = courseField.getText().trim();

        if (name.isEmpty() || course.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill all student details!");
            return;
        }

        String sql = "INSERT INTO students "
                   + "(student_id, name, course) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setString(3, course);

            pst.executeUpdate();
        }

        JOptionPane.showMessageDialog(this,
                "Student Added Successfully!");

        clearFields();

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(this,
                "Enter a valid Student ID!");

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(this,
                "Database Error: " + ex.getMessage());
    }
});

        // Search Student
        searchButton.addActionListener(e -> {

    try {
        int id = Integer.parseInt(idField.getText().trim());

        String sql = "SELECT student_id, name, course "
                   + "FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {

                    displayArea.setText(
                        "Student ID: " + rs.getInt("student_id")
                        + "\nName: " + rs.getString("name")
                        + "\nCourse: " + rs.getString("course")
                    );

                } else {

                    displayArea.setText("");

                    JOptionPane.showMessageDialog(
                        this, "Student Not Found!"
                    );
                }
            }
        }

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(
            this, "Enter a valid Student ID!"
        );

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(
            this, "Database Error: " + ex.getMessage()
        );
    }
});

        // View All Students
        viewButton.addActionListener(e -> {

    String sql = "SELECT student_id, name, course "
               + "FROM students ORDER BY student_id";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        StringBuilder result = new StringBuilder();
        boolean found = false;

        while (rs.next()) {

            found = true;

            result.append("Student ID: ")
                  .append(rs.getInt("student_id"))
                  .append("\nName: ")
                  .append(rs.getString("name"))
                  .append("\nCourse: ")
                  .append(rs.getString("course"))
                  .append("\n--------------------------\n");
        }

        if (found) {
            displayArea.setText(result.toString());
        } else {
            displayArea.setText("No Students Found!");
        }

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(
            this, "Database Error: " + ex.getMessage()
        );
    }
});
        // Clear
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
        courseField.setText("");
    }
}

