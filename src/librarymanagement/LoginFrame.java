
package librarymanagement;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private Library library = new Library();

    public LoginFrame() {

        setTitle("Library Management System - Login");
        setSize(650, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 245, 252));

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(new Color(15, 45, 85));
        header.setPreferredSize(new Dimension(650, 120));

        JLabel heading = new JLabel(
            "LIBRARY MANAGEMENT SYSTEM",
            JLabel.CENTER
        );
        heading.setFont(new Font("Segoe UI", Font.BOLD, 27));
        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Read  |  Learn  |  Grow",
            JLabel.CENTER
        );
        subtitle.setFont(new Font("Segoe UI", Font.ITALIC, 17));
        subtitle.setForeground(new Color(220, 230, 245));

        header.add(heading);
        header.add(subtitle);

        // Library image
JLabel imageLabel = new JLabel();
imageLabel.setHorizontalAlignment(JLabel.CENTER);

java.net.URL imageURL = getClass().getResource(
    "/librarymanagement/library.png"
);

if (imageURL != null) {
    ImageIcon originalIcon = new ImageIcon(imageURL);

    Image scaledImage = originalIcon.getImage().getScaledInstance(
        350, 120, Image.SCALE_SMOOTH
    );

    imageLabel.setIcon(new ImageIcon(scaledImage));
}
        // Login form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 245, 252));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel welcome = new JLabel("Welcome Back!", JLabel.CENTER);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 25));
        welcome.setForeground(new Color(15, 45, 85));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formPanel.add(welcome, gbc);

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        formPanel.add(userLabel, gbc);

        usernameField = new JTextField(18);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        gbc.gridx = 1;
        gbc.gridy = 1;
        formPanel.add(usernameField, gbc);

        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(passLabel, gbc);

        passwordField = new JPasswordField(18);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        gbc.gridx = 1;
        gbc.gridy = 2;
        formPanel.add(passwordField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(new Color(240, 245, 252));

        JButton loginButton = createButton(
            "LOGIN", new Color(35, 105, 190)
        );

        JButton clearButton = createButton(
            "CLEAR", new Color(220, 145, 35)
        );

        JButton exitButton = createButton(
            "EXIT", new Color(190, 55, 65)
        );

        buttonPanel.add(loginButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);

        // Footer
        JLabel footer = new JLabel(
            "Library Management System",
            JLabel.CENTER
        );
        footer.setForeground(Color.GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));

        // Login event
        loginButton.addActionListener(e -> {

            String username = usernameField.getText();
            String password =
                new String(passwordField.getPassword());

            if (username.equals("admin")
                    && password.equals("1234")) {

                new Dashboard(library);
                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password!");
            }
        });

        // Clear event
        clearButton.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
        });

        // Exit event
        exitButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Do you want to exit?",
                "Exit",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        JPanel centerPanel = new JPanel(new BorderLayout());
centerPanel.setBackground(new Color(240, 245, 252));

centerPanel.add(imageLabel, BorderLayout.NORTH);
centerPanel.add(formPanel, BorderLayout.CENTER);

mainPanel.add(header, BorderLayout.NORTH);
mainPanel.add(centerPanel, BorderLayout.CENTER);
mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    // Button design
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(125, 42));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);

        return button;
    }
}
