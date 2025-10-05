package dao;

import model.SanPham;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class dao {

    // Lấy toàn bộ sản phẩm
    public List<SanPham> findAll() {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT code,name,category,price,stock FROM products ORDER BY id DESC";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new SanPham(
                        rs.getString("code"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                ));
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        return list;
    }

    // Thêm sản phẩm
    public boolean insert(SanPham sp) {
        String sql = "INSERT INTO products(code,name,category,price,stock) VALUES(?,?,?,?,?)";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, sp.getMaSP());
            ps.setString(2, sp.getTenSP());
            ps.setString(3, sp.getLoai());
            ps.setDouble(4, sp.getGia());
            ps.setInt(5, sp.getSoLuong());
            return ps.executeUpdate() > 0;
        } catch (Exception ex) { ex.printStackTrace(); return false; }
    }

    // Cập nhật theo code
    public boolean update(SanPham sp) {
        String sql = "UPDATE products SET name=?, category=?, price=?, stock=? WHERE code=?";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, sp.getTenSP());
            ps.setString(2, sp.getLoai());
            ps.setDouble(3, sp.getGia());
            ps.setInt(4, sp.getSoLuong());
            ps.setString(5, sp.getMaSP());
            return ps.executeUpdate() > 0;
        } catch (Exception ex) { ex.printStackTrace(); return false; }
    }

    // Xoá theo code
    public boolean deleteByCode(String code) {
        String sql = "DELETE FROM products WHERE code=?";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, code);
            return ps.executeUpdate() > 0;
        } catch (Exception ex) { ex.printStackTrace(); return false; }
    }
}
