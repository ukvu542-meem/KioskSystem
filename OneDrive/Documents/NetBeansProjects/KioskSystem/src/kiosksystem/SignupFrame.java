package kiosksystem;


import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.HashMap;
import java.sql.*;

public class SignupFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField balanceField;
    private JButton registerButton, backButton;
    private LoginSignupFrame loginFrame;

    public SignupFrame(LoginSignupFrame loginFrame) {
        this.loginFrame = loginFrame;

        setTitle("Signup");
        setSize(450, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        String bgPath = "C:\\Users\\eshal\\Downloads\\signup.jpeg"; 
        ImageIcon originalIcon = new ImageIcon(bgPath);
        Image scaledImage = originalIcon.getImage().getScaledInstance(450, 450, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(scaledImage));
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        // 🔷 Transparent Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        formPanel.setPreferredSize(new Dimension(300, 300));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 6, 8, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 2;

        // 🔷 Input components
        usernameField = new JTextField(12);
        passwordField = new JPasswordField(12);
        balanceField = new JTextField(12);
        styleField(usernameField);
        styleField(passwordField);
        styleField(balanceField);

        // 🔷 Labels (slightly smaller)
        JLabel userLabel = createStyledLabel("Username:");
        JLabel passLabel = createStyledLabel("Password:");
        JLabel balanceLabel = createStyledLabel("Wallet Balance:");

        // 🔷 Buttons (slightly smaller)
        registerButton = new JButton("Register");
        backButton = new JButton("Back");
        styleButton(registerButton);
        styleButton(backButton);

        // 🔷 Add components
        gbc.gridy = 0;
        formPanel.add(userLabel, gbc);
        gbc.gridy++;
        formPanel.add(usernameField, gbc);
        gbc.gridy++;
        formPanel.add(passLabel, gbc);
        gbc.gridy++;
        formPanel.add(passwordField, gbc);
        gbc.gridy++;
        formPanel.add(balanceLabel, gbc);
        gbc.gridy++;
        formPanel.add(balanceField, gbc);
        gbc.gridy++;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(registerButton);
        buttonPanel.add(backButton);
        formPanel.add(buttonPanel, gbc);

        background.add(formPanel);

        // 🔷 Actions
        registerButton.addActionListener(e -> handleSignup());
        backButton.addActionListener(e -> {
            loginFrame.setVisible(true);
            this.dispose();
        });

        getContentPane().setBackground(Color.decode("#c6e2e9"));
        setVisible(true);
    }

    private void handleSignup() {
       
    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword()).trim();
    String balanceStr = balanceField.getText().trim();

    if (username.isEmpty() || password.isEmpty() || balanceStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill all fields.");
        return;
    }

    try {
        double balance = Double.parseDouble(balanceStr);

        try (Connection conn = Conn.getConnection()) {
            // Check if username already exists
            String checkQuery = "SELECT username FROM users WHERE username = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Username already exists!");
            } else {
                // Insert new user
                String insertQuery = "INSERT INTO users (username, password, balance) VALUES (?, ?, ?)";
                PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
                insertStmt.setString(1, username);
                insertStmt.setString(2, password);
                insertStmt.setDouble(3, balance);
                insertStmt.executeUpdate();

                JOptionPane.showMessageDialog(this, "Signup successful! Please login.");
                loginFrame.setVisible(true);
                this.dispose();
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid balance amount.");
    }
}
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13)); // Slightly smaller
        label.setOpaque(true);
        label.setBackground(new Color(0, 0, 0, 90));
        label.setBorder(new EmptyBorder(3, 8, 3, 8));
        return label;
    }

    private void styleField(JTextField field) {
        field.setBackground(new Color(255, 255, 255, 220));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(new CompoundBorder(
                new LineBorder(new Color(117, 95, 154), 1),
                new EmptyBorder(4, 8, 4, 8)
        ));
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(117, 95, 154));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12)); // Smaller font
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(6, 12, 6, 12));
    }
}
