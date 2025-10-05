package dao;

import model.SanPham;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SanPhamDAO {

    public List<SanPham> getAllSanPham() {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT code,name,category,price,stock FROM products";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new SanPham(
                        rs.getString("code"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean insertSanPham(SanPham sp) {
        String sql = "INSERT INTO products(code,name,category,price,stock) VALUES (?,?,?,?,?)";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, sp.getMaSP());
            ps.setString(2, sp.getTenSP());
            ps.setString(3, sp.getLoai());
            ps.setDouble(4, sp.getGia());
            ps.setInt(5, sp.getSoLuong());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public boolean updateSanPham(SanPham sp) {
        String sql = "UPDATE products SET name=?, category=?, price=?, stock=? WHERE code=?";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, sp.getTenSP());
            ps.setString(2, sp.getLoai());
            ps.setDouble(3, sp.getGia());
            ps.setInt(4, sp.getSoLuong());
            ps.setString(5, sp.getMaSP());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public boolean deleteSanPham(String code) {
        String sql = "DELETE FROM products WHERE code=?";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, code);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public SanPham findByCode(String code) {
        String sql = "SELECT code,name,category,price,stock FROM products WHERE code=?";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new SanPham(
                            rs.getString("code"),
                            rs.getString("name"),
rs.getString("category"),
                            rs.getDouble("price"),
                            rs.getInt("stock"));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public boolean decreaseStock(String code, int qty) {
        String sql = "UPDATE products SET stock = stock - ? WHERE code=? AND stock >= ?";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, qty);
            ps.setString(2, code);
            ps.setInt(3, qty);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }
}