package kiosksystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class ItemsFrame extends JFrame {
    private kioskSystemm kioskSystem;
    private JPanel productsPanel;

    public ItemsFrame(User user, kioskSystemm kioskSystem) {
        this.kioskSystem = kioskSystem;
        kioskSystem.setVisible(false);

        setTitle("Food Items");
        setSize(450, 450);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Background color
        getContentPane().setBackground(Color.decode("#AA94D0"));

        // Product display area
        productsPanel = new JPanel(new GridBagLayout());
        productsPanel.setBackground(Color.decode("#AA94D0"));
        JScrollPane productsScrollPane = new JScrollPane(productsPanel);
        add(productsScrollPane, BorderLayout.CENTER);

        // Bottom control panel
        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(Color.decode("#AA94D0"));

        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> {
            kioskSystem.setVisible(true);
            dispose();
        });

        JButton viewCartButton = createStyledButton("View Cart");
        viewCartButton.addActionListener(e -> {
            new CartFrame(user, kioskSystem);
            dispose();
        });

        controlPanel.add(backButton);
        controlPanel.add(viewCartButton);
        add(controlPanel, BorderLayout.SOUTH);

        // Load products from database
        loadProductsFromDatabase(user);

        setVisible(true);
    }

    private void loadProductsFromDatabase(User user) {
        List<Item> items = Item.loadAllItems(); // This comes from your DB-connected Item.java

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);

        for (Item item : items) {
            JPanel productPanel = createProductPanel(item, user);
            productsPanel.add(productPanel, gbc);
            gbc.gridy++;
        }
    }

    private JPanel createProductPanel(Item item, User user) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        panel.setBackground(Color.decode("#4F3A72"));

        JLabel nameLabel = new JLabel(item.getName(), JLabel.CENTER);
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel priceLabel = new JLabel("$" + item.getPrice(), JLabel.CENTER);
        priceLabel.setForeground(Color.WHITE);

        // Placeholder image (you can assign based on item.getName() if needed)
        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setIcon(new ImageIcon(
            new ImageIcon("C:\\Users\\eshal\\Downloads\\placeholder.jpeg")
                .getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH)
        ));

        JButton addButton = createStyledButton("Add to Cart");
        addButton.addActionListener((ActionEvent e) -> {
            user.getCart().addItem(new Item(item.getName(), item.getPrice(), 1));
            JOptionPane.showMessageDialog(this, item.getName() + " added to cart!");
        });

        panel.add(nameLabel, BorderLayout.NORTH);
        panel.add(imageLabel, BorderLayout.CENTER);
        panel.add(priceLabel, BorderLayout.WEST);
        panel.add(addButton, BorderLayout.SOUTH);

        return panel;
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(Color.decode("#755F9A"));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(120, 35));
        return button;
    }
}
