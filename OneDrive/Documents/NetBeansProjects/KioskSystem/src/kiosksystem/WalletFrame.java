package kiosksystem;

import javax.swing.*;
import java.awt.*;

public class WalletFrame extends JFrame {
    private kioskSystemm kioskSystem;

    public WalletFrame(User user, kioskSystemm kioskSystem) {
        this.kioskSystem = kioskSystem;
        kioskSystem.setVisible(false);

        setTitle("Wallet");
        setSize(450, 450);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        
        ImageIcon bgIcon = new ImageIcon("C:\\Users\\eshal\\Downloads\\walletframe.gif"); // <-- Change path if needed
        JLabel background = new JLabel(bgIcon);
        background.setLayout(null); 
        setContentPane(background);

       
        JLabel balanceLabel = new JLabel("Balance: $" + String.format("%.2f", user.getWallet().getBalance()));
        balanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        balanceLabel.setForeground(Color.WHITE); 
        balanceLabel.setBounds(140, 30, 300, 30);
        background.add(balanceLabel);

        
        JLabel amountLabel = new JLabel("Enter amount to add:");
        amountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        amountLabel.setForeground(Color.WHITE);
        amountLabel.setBounds(80, 80, 160, 25);
        background.add(amountLabel);

        JTextField amountField = new JTextField();
        amountField.setBounds(240, 80, 100, 25);
        background.add(amountField);

       
        JButton addFundsBtn = new JButton("Add Funds");
        addFundsBtn.setBounds(150, 130, 130, 30);
        styleButton(addFundsBtn);
        background.add(addFundsBtn);

      addFundsBtn.addActionListener(e -> {
    try {
        double amt = Double.parseDouble(amountField.getText());
        if (amt <= 0) throw new NumberFormatException();

        // Call the new DB-updating method
        user.getWallet().addFunds(amt, user.getUsername());

        balanceLabel.setText("Balance: $" + String.format("%.2f", user.getWallet().getBalance()));
        kioskSystem.updateBalanceDisplay();
        amountField.setText("");
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Enter a valid positive number.");
    }
});


        
        JButton backBtn = new JButton("Back");
        backBtn.setBounds(150, 180, 130, 30);
        styleButton(backBtn);
        background.add(backBtn);
        backBtn.addActionListener(e -> {
            kioskSystem.setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(117, 95, 154));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
    }
}
