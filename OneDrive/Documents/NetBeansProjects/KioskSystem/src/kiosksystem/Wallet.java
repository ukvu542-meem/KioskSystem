package kiosksystem;

import java.sql.*;

public class Wallet {
    private double balance;

    public Wallet(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deductAmount(double amount, String username) {
        if (balance >= amount) {
            balance -= amount;
            updateBalanceInDatabase(username);
            return true;
        }
        return false;
    }

    public void addFunds(double amount, String username) {
        balance += amount;
        updateBalanceInDatabase(username);
    }

    public void updateBalanceInDatabase(String username) {
        try (Connection conn = Conn.getConnection()) {
            String updateQuery = "UPDATE users SET balance = ? WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(updateQuery);
            stmt.setDouble(1, balance);
            stmt.setString(2, username);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Optional: Static method to load from DB
    public static Wallet loadFromDatabase(String username) {
        try (Connection conn = Conn.getConnection()) {
            String query = "SELECT balance FROM users WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Wallet(rs.getDouble("balance"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return new Wallet(0.0); // default if not found
    }
}
