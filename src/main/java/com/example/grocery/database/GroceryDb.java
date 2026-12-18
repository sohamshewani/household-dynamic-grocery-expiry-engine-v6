package com.example.grocery.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GroceryDb {
    private static final String DB_URL = "jdbc:sqlite:grocery.db";

    public void saveItem(String item) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            PreparedStatement pstmt = conn.prepareStatement("INSERT INTO items (name) VALUES (?)");
            pstmt.setString(1, item);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveBarcode(String barcode) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            PreparedStatement pstmt = conn.prepareStatement("INSERT INTO barcodes (barcode) VALUES (?)");
            pstmt.setString(1, barcode);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateExpiryDate(int id, java.util.Date expiryDate) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            PreparedStatement pstmt = conn.prepareStatement("UPDATE items SET expiry_date = ? WHERE id = ?");
            pstmt.setDate(1, new java.sql.Date(expiryDate.getTime()));
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveForecast(int id, double forecast) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            PreparedStatement pstmt = conn.prepareStatement("INSERT INTO forecasts (item_id, forecast) VALUES (?, ?)");
            pstmt.setInt(1, id);
            pstmt.setDouble(2, forecast);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> getItems() {
        List<String> items = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            PreparedStatement pstmt = conn.prepareStatement("SELECT name FROM items");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                items.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return items;
    }
}