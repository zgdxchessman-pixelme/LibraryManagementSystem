package librarymanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Dashboard extends JFrame {

    private Library library;

    public Dashboard(Library library) {
        this.library = library;

        setTitle("Library Management System - Dashboard");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 245, 252));

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(new Color(15, 45, 85));
        header.setPreferredSize(new Dimension(850, 115));

        JLabel heading = new JLabel(
            "   📚  LIBRARY MANAGEMENT SYSTEM",
            JLabel.CENTER
        );
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Knowledge is Power",
            JLabel.CENTER
        );
        subtitle.setFont(new Font("Segoe UI", Font.ITALIC, 17));
        subtitle.setForeground(new Color(220, 230, 245));

        header.add(heading);
        header.add(subtitle);

        // Statistics Panel
JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 10));
statsPanel.setBackground(new Color(240, 245, 252));

JLabel totalBooksLabel = createStatCard("Total Books", "0");
JLabel totalStudentsLabel = createStatCard("Total Students", "0");
JLabel issuedBooksLabel = createStatCard("Issued Books", "0");
JLabel availableBooksLabel = createStatCard("Available Books", "0");

statsPanel.add(totalBooksLabel);
statsPanel.add(totalStudentsLabel);
statsPanel.add(issuedBooksLabel);
statsPanel.add(availableBooksLabel);
loadStatistics(
    totalBooksLabel,
    totalStudentsLabel,
    issuedBooksLabel,
    availableBooksLabel
);
        
        // Center section
        JPanel center = new JPanel(new BorderLayout(10, 25));
        center.setBackground(new Color(240, 245, 252));
        center.setBorder(BorderFactory.createEmptyBorder(30, 70, 35, 70));

        JLabel welcome = new JLabel(
            "Welcome, Admin!",
            JLabel.CENTER
        );
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 25));
        welcome.setForeground(new Color(15, 45, 85));

        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 25, 20));
        buttonPanel.setBackground(new Color(240, 245, 252));

      JButton bookButton = createButton("Manage Books",
    new Color(35, 105, 190));
bookButton.setIcon(new DashboardIcon("books"));

JButton studentButton = createButton("Manage Students",
    new Color(35, 135, 125));
studentButton.setIcon(new DashboardIcon("students"));

JButton issueButton = createButton("Issue Book",
    new Color(35, 145, 85));
issueButton.setIcon(new DashboardIcon("issue"));

JButton returnButton = createButton("Return Book",
    new Color(220, 145, 35));
returnButton.setIcon(new DashboardIcon("return"));

JButton viewButton = createButton("View All Books",
    new Color(105, 85, 175));
viewButton.setIcon(new DashboardIcon("search"));

JButton logoutButton = createButton("Logout",
    new Color(190, 55, 65));
logoutButton.setIcon(new DashboardIcon("logout"));

        buttonPanel.add(bookButton);
        buttonPanel.add(studentButton);
        buttonPanel.add(issueButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(logoutButton);

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 10, 15));
topPanel.setBackground(new Color(240, 245, 252));

topPanel.add(welcome);
topPanel.add(statsPanel);

center.add(topPanel, BorderLayout.NORTH);
center.add(buttonPanel, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel(
            "Library Management System  |  Read • Learn • Grow",
            JLabel.CENTER
        );
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        footer.setForeground(Color.GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));

        // Button events
        bookButton.addActionListener(e -> {
            new BookManagement(library);
            dispose();
        });

        studentButton.addActionListener(e -> {
            new StudentManagement(library);
            dispose();
        });

        issueButton.addActionListener(e -> {
            new IssueReturnManagement(library);
        });

        returnButton.addActionListener(e -> {
            new IssueReturnManagement(library);
        });

        viewButton.addActionListener(e -> {
            new BookManagement(library);
        });

        logoutButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame();
            }
        });

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(center, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    // Load Live Statistics from MySQL
private void loadStatistics(
        JLabel totalBooksLabel,
        JLabel totalStudentsLabel,
        JLabel issuedBooksLabel,
        JLabel availableBooksLabel) {

    String sql =
        "SELECT "
        + "(SELECT COUNT(*) FROM books) AS total_books, "
        + "(SELECT COUNT(*) FROM students) AS total_students, "
        + "(SELECT COUNT(*) FROM issue_records "
        + "WHERE status = 'ISSUED') AS issued_books, "
        + "(SELECT COUNT(*) FROM books "
        + "WHERE available = TRUE) AS available_books";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        if (rs.next()) {
            totalBooksLabel.setText(
                "<html><center><b>Total Books</b><br><font size='6'>"
                + rs.getInt("total_books") + "</font></center></html>");

            totalStudentsLabel.setText(
                "<html><center><b>Total Students</b><br><font size='6'>"
                + rs.getInt("total_students") + "</font></center></html>");

            issuedBooksLabel.setText(
                "<html><center><b>Issued Books</b><br><font size='6'>"
                + rs.getInt("issued_books") + "</font></center></html>");

            availableBooksLabel.setText(
                "<html><center><b>Available Books</b><br><font size='6'>"
                + rs.getInt("available_books") + "</font></center></html>");
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Statistics Error: " + ex.getMessage());
    }
}
    
    // Button design method
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);

        button.setFont(new Font("Segoe UI", Font.BOLD, 17));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);

        button.setIconTextGap(15);
        button.setHorizontalTextPosition(SwingConstants.RIGHT);
        
        return button;
    
    }

    // Statistics Card Design
    private JLabel createStatCard(String title, String value) {

        JLabel label = new JLabel(
            "<html><center><b>" + title
            + "</b><br><font size='6'>" + value
            + "</font></center></html>",
            JLabel.CENTER
        );

        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(new Color(15, 45, 85));
        label.setBackground(Color.WHITE);
        label.setOpaque(true);

        label.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 220, 235)),
            BorderFactory.createEmptyBorder(15, 5, 15, 5)
        ));

        return label;
    }
}
