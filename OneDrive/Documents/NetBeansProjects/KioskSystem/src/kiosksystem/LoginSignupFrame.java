package kiosksystem;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.HashMap;
import java.sql.*;

public class LoginSignupFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton, signupButton;

    public LoginSignupFrame() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        
        String bgPath = "C:\\Users\\eshal\\Downloads\\WhatsApp Image 2025-06-27 at 5.42.31 AM.jpeg";
        ImageIcon bgIcon = new ImageIcon(bgPath);
        JLabel background = new JLabel(bgIcon);
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        formPanel.setPreferredSize(new Dimension(320, 250));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        
        JLabel userLabel = createStyledLabel("Username:");
        JLabel passLabel = createStyledLabel("Password:");

        
        usernameField = new JTextField(12);
        passwordField = new JPasswordField(12);
        styleTextField(usernameField);
        styleTextField(passwordField);

        
        loginButton = new JButton("Login");
        signupButton = new JButton("Signup");
        styleButton(loginButton);
        styleButton(signupButton);

        
        gbc.gridy = 0;
        formPanel.add(userLabel, gbc);
        gbc.gridy++;
        formPanel.add(usernameField, gbc);
        gbc.gridy++;
        formPanel.add(passLabel, gbc);
        gbc.gridy++;
        formPanel.add(passwordField, gbc);

        gbc.gridy++;
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(loginButton);
        buttonPanel.add(signupButton);
        formPanel.add(buttonPanel, gbc);

        background.add(formPanel); 

        
        loginButton.addActionListener(e -> handleLogin());
        signupButton.addActionListener(e -> {
            new SignupFrame(this).setVisible(true);
            this.setVisible(false);
        });

        setVisible(true);
    }

    private void handleLogin() {
    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword()).trim();

    if (username.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill all fields.");
        return;
    }

    try (Connection conn = Conn.getConnection()) {
        String query = "SELECT password, balance FROM users WHERE username = ?";
        PreparedStatement stmt = conn.prepareStatement(query);
        stmt.setString(1, username);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            String dbPassword = rs.getString("password");
            double balance = rs.getDouble("balance");

            if (dbPassword.equals(password)) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                User user = new User(username, password, balance);
                new kioskSystemm(user);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Incorrect password.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "User does not exist.");
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
    }
}

    
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setOpaque(true);
        label.setBackground(new Color(0, 0, 0, 120)); 
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setBorder(new EmptyBorder(4, 8, 4, 8));
        return label;
    }

    
    private void styleTextField(JTextField field) {
        field.setBackground(new Color(255, 255, 255, 230)); 
        field.setBorder(new CompoundBorder(
                new LineBorder(new Color(117, 95, 154), 1),
                new EmptyBorder(4, 8, 4, 8)
        ));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    }

    
    private void styleButton(JButton button) {
        button.setBackground(new Color(117, 95, 154));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBorder(new EmptyBorder(6, 15, 6, 15));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginSignupFrame::new);
    }
}