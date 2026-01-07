package kiosksystem;

import java.sql.*;
import java.util.ArrayList;

public class Cart {
    private ArrayList<Item> items;

    public Cart() {
        items = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public double getTotalAmount() {
        double total = 0;
        for (Item item : items) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }

    // ✅ Save cart items to the database (replace or insert logic)
    public void saveToDatabase(String username) {
        try (Connection conn = Conn.getConnection()) {
            String insertQuery = "INSERT INTO cart_items (username, item_name, price, quantity) " +
                                 "VALUES (?, ?, ?, ?) " +
                                 "ON DUPLICATE KEY UPDATE quantity = quantity + VALUES(quantity)";
            PreparedStatement stmt = conn.prepareStatement(insertQuery);

            for (Item item : items) {
                stmt.setString(1, username);
                stmt.setString(2, item.getName());
                stmt.setDouble(3, item.getPrice());
                stmt.setInt(4, item.getQuantity());
                stmt.addBatch();
            }

            stmt.executeBatch();
        } catch (SQLException e) {
            System.err.println("❌ Failed to save cart items: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ✅ Load cart items for a given user from the database
    public void loadFromDatabase(String username) {
        items.clear();
        try (Connection conn = Conn.getConnection()) {
            String query = "SELECT item_name, price, quantity FROM cart_items WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String name = rs.getString("item_name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");
                items.add(new Item(name, price, quantity));
            }
        } catch (SQLException e) {
            System.err.println("❌ Failed to load cart: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ✅ Clear user's cart after checkout
    public void clearDatabaseCart(String username) {
        try (Connection conn = Conn.getConnection()) {
            String query = "DELETE FROM cart_items WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("❌ Failed to clear cart: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
