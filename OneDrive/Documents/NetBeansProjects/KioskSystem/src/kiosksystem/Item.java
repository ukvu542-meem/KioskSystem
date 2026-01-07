package kiosksystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Item {

    private String name;
    private double price;
    private int quantity;

    public Item(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return name + " - $" + price + " (Stock: " + quantity + ")";
    }

    // ✅ Insert OR increase stock (ADMIN USE)
    public void saveOrRestock() {
        String sql = """
            INSERT INTO items (name, price, quantity)
            VALUES (?, ?, ?)
            ON DUPLICATE KEY UPDATE
            price = VALUES(price),
            quantity = quantity + VALUES(quantity)
        """;

        try (Connection conn = Conn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, quantity);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ✅ Load all items
    public static List<Item> loadAllItems() {
        List<Item> items = new ArrayList<>();

        try (Connection conn = Conn.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM items");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                items.add(new Item(
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    // ✅ CRITICAL FIX — Deduct stock safely
    public static boolean reduceStock(String itemName, int qty) {
        String sql = """
            UPDATE items
            SET quantity = quantity - ?
            WHERE name = ? AND quantity >= ?
        """;

        try (Connection conn = Conn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, qty);
            ps.setString(2, itemName);
            ps.setInt(3, qty);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
