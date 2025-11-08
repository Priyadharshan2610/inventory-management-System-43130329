package com.inventory.dao;

import java.sql.*;
import java.util.*;
import com.inventory.model.Inventory;

public class InventoryDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/inventorydb";
    private String jdbcUsername = "root";
    private String jdbcPassword = "root";

    private static final String INSERT_SQL = "INSERT INTO inventory (product_name, sku, category, quantity, supplier, price, location) VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String SELECT_ALL = "SELECT * FROM inventory";
    private static final String SELECT_BY_ID = "SELECT * FROM inventory WHERE id=?";
    private static final String UPDATE_SQL = "UPDATE inventory SET product_name=?, sku=?, category=?, quantity=?, supplier=?, price=?, location=? WHERE id=?";
    private static final String DELETE_SQL = "DELETE FROM inventory WHERE id=?";

    protected Connection getConnection() throws SQLException {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return conn;
    }

    public void insertItem(Inventory item) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setString(1, item.getProductName());
            ps.setString(2, item.getSku());
            ps.setString(3, item.getCategory());
            ps.setInt(4, item.getQuantity());
            ps.setString(5, item.getSupplier());
            ps.setDouble(6, item.getPrice());
            ps.setString(7, item.getLocation());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Inventory> selectAllItems() {
        List<Inventory> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Inventory i = new Inventory();
                i.setId(rs.getInt("id"));
                i.setProductName(rs.getString("product_name"));
                i.setSku(rs.getString("sku"));
                i.setCategory(rs.getString("category"));
                i.setQuantity(rs.getInt("quantity"));
                i.setSupplier(rs.getString("supplier"));
                i.setPrice(rs.getDouble("price"));
                i.setLocation(rs.getString("location"));
                list.add(i);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public Inventory selectItem(int id) {
        Inventory item = null;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                item = new Inventory();
                item.setId(id);
                item.setProductName(rs.getString("product_name"));
                item.setSku(rs.getString("sku"));
                item.setCategory(rs.getString("category"));
                item.setQuantity(rs.getInt("quantity"));
                item.setSupplier(rs.getString("supplier"));
                item.setPrice(rs.getDouble("price"));
                item.setLocation(rs.getString("location"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return item;
    }

    public boolean updateItem(Inventory item) {
        boolean updated = false;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, item.getProductName());
            ps.setString(2, item.getSku());
            ps.setString(3, item.getCategory());
            ps.setInt(4, item.getQuantity());
            ps.setString(5, item.getSupplier());
            ps.setDouble(6, item.getPrice());
            ps.setString(7, item.getLocation());
            ps.setInt(8, item.getId());
            updated = ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return updated;
    }

    public boolean deleteItem(int id) {
        boolean deleted = false;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            deleted = ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return deleted;
    }
}
