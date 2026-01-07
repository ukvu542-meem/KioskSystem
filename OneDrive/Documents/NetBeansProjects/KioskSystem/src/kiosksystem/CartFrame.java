package kiosksystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public class CartFrame extends JFrame {
    private kioskSystemm kioskSystem;

    public CartFrame(User user, kioskSystemm kioskSystem) {
        this.kioskSystem = kioskSystem;
        kioskSystem.setVisible(false);

        setTitle("Your Cart");
        setSize(450, 450);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        String bg = "C:\\Users\\eshal\\Downloads\\forcartframe.jpeg";
        JLabel background = new JLabel(new ImageIcon(bg));
        background.setLayout(new BorderLayout());
        setContentPane(background);

        JEditorPane cartArea = new JEditorPane();
        cartArea.setContentType("text/html");
        cartArea.setEditable(false);
        cartArea.setOpaque(false);
        cartArea.setForeground(Color.WHITE);
        cartArea.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cartArea.setBorder(new EmptyBorder(20, 20, 20, 20));

        updateCart(cartArea, user);

        JScrollPane sp = new JScrollPane(cartArea);
        sp.setOpaque(false);
        sp.getViewport().setOpaque(false);
        sp.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        background.add(sp, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottom.setOpaque(false);

        JButton checkoutBtn = createStyledButton("Checkout");
        JButton backBtn = createStyledButton("Back");

        checkoutBtn.addActionListener(e -> {
            double total = user.getCart().getTotalAmount();
            if (total <= 0) {
                JOptionPane.showMessageDialog(this, "Cart is empty.");
                return;
            }

            if (user.getWallet().deductAmount(total, user.getUsername())) {
                // Save each item in purchases table
                try (Connection conn = Conn.getConnection()) {
                    String insertPurchase = "INSERT INTO purchases (username, item_name, price) VALUES (?, ?, ?)";
                    PreparedStatement stmt = conn.prepareStatement(insertPurchase);

                    for (Item item : user.getCart().getItems()) {
                        stmt.setString(1, user.getUsername());
                        stmt.setString(2, item.getName());
                        stmt.setDouble(3, item.getPrice());
                        stmt.addBatch();
                    }
                    stmt.executeBatch();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Failed to store purchase in database.");
                }

                // UI updates
                kioskSystem.updateBalanceDisplay();
                user.getCart().getItems().clear();
                updateCart(cartArea, user);

                BillingSystem bs = new BillingSystem();
                bs.processPurchase("Receipt...\nTotal: $" + total);
                JOptionPane.showMessageDialog(this, "Payment successful.");
            } else {
                JOptionPane.showMessageDialog(this, "Not enough funds!");
            }
        });

        backBtn.addActionListener(e -> {
            kioskSystem.setVisible(true);
            dispose();
        });

        bottom.add(checkoutBtn);
        bottom.add(backBtn);
        background.add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }

   private void updateCart(JEditorPane cartArea, User user) {
    StringBuilder sb = new StringBuilder("<html><center><h2>Your Cart</h2><br>");
    double total = 0;
    List<Item> items = user.getCart().getItems();

    for (Item item : items) {
        double itemTotal = item.getPrice() * item.getQuantity();
        sb.append(item.getName()).append(" (x").append(item.getQuantity())
          .append(") - $").append(String.format("%.2f", itemTotal)).append("<br>");
        total += itemTotal;
    }

    sb.append("<br><b>Total: $").append(String.format("%.2f", total)).append("</b></center></html>");
    cartArea.setText(sb.toString());
}


    private JButton createStyledButton(String t) {
        JButton btn = new JButton(t);
        btn.setBackground(new Color(117, 95, 154));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        return btn;
    }
}
