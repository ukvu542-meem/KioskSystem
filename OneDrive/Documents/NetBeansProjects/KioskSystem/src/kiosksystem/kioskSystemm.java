package kiosksystem;

import javax.swing.*;
import java.awt.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class kioskSystemm extends JFrame {
    private User user;
    private JLabel balanceLabel;

    public kioskSystemm(User user) {
        this.user = user;
        setTitle("Kiosk System - Home");
        setSize(450, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        Color bgColor = Color.decode("#a7bed3");

        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(bgColor);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 10, 20));

        JLabel welcomeLabel = new JLabel("Welcome, " + user.getUsername());
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(welcomeLabel);

        balanceLabel = new JLabel("Balance: $" + String.format("%.2f", user.getWallet().getBalance()));
        balanceLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        balanceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(balanceLabel);

        add(mainPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 0, 0));
        buttonPanel.setPreferredSize(new Dimension(450, 200));
        buttonPanel.setBackground(bgColor); 

       
        JButton walletBtn = createLargeImageButton("C:\\Users\\eshal\\Downloads\\wallet.jpeg", "Wallet");
        walletBtn.addActionListener(e -> new WalletFrame(user, this));

        JButton viewItemsBtn = createLargeImageButton("C:\\Users\\eshal\\Downloads\\items.jpeg", "Items");
        viewItemsBtn.addActionListener(e -> new ItemsFrame(user, this));

        JButton cartBtn = createLargeImageButton("C:\\Users\\eshal\\Downloads\\carttt.jpeg", "Cart");
        cartBtn.addActionListener(e -> new CartFrame(user, this));

        buttonPanel.add(walletBtn);
        buttonPanel.add(viewItemsBtn);
        buttonPanel.add(cartBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JButton createLargeImageButton(String imagePath, String tooltip) {
        ImageIcon icon = new ImageIcon(imagePath);
        Image scaled = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JButton button = new JButton(new ImageIcon(scaled));
        button.setToolTipText(tooltip);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        return button;
    }

    public void updateBalanceDisplay() {
        balanceLabel.setText("Balance: $" + String.format("%.2f", user.getWallet().getBalance()));
    }
}
