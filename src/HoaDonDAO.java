import dao.Database;
import model.HoaDonItem;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import model.HoaDon;

public class HoaDonDAO {

    // tạo hoá đơn + items (transaction)
    public boolean createInvoice(HoaDon hd, List<HoaDonItem> items) {
        String sqlInvoice = "INSERT INTO invoices(code, customer_code, created_at, total) VALUES(?,?,?,?)";
        String sqlItem = "INSERT INTO invoice_items(invoice_code, product_code, qty, price) VALUES(?,?,?,?)";
        Connection cn = null;
        try {
            cn = Database.getConnection();
            cn.setAutoCommit(false);

            try (PreparedStatement psInv = cn.prepareStatement(sqlInvoice)) {
                psInv.setString(1, hd.getCode());
                psInv.setString(2, hd.getCustomerCode());
                psInv.setTimestamp(3, Timestamp.valueOf(hd.getCreatedAt()));
                psInv.setDouble(4, hd.getTotal());
                psInv.executeUpdate();
            }
            try (PreparedStatement psItem = cn.prepareStatement(sqlItem)) {
                for (HoaDonItem it : items) {
                    psItem.setString(1, it.getInvoiceCode());
                    psItem.setString(2, it.getProductCode());
                    psItem.setInt(3, it.getQty());
                    psItem.setDouble(4, it.getPrice());
                    psItem.addBatch();
                }
                psItem.executeBatch();
            }
            cn.commit();
            return true;
        } catch (Exception e) {
            try { if (cn != null) cn.rollback(); } catch (Exception ignore) {}
            e.printStackTrace();
            return false;
        } finally {
            try { if (cn != null) { cn.setAutoCommit(true); cn.close(); } } catch (Exception ignore) {}
        }
    }

    // danh sách hóa đơn
    public List<HoaDon> listAll() {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT code, customer_code, created_at, total FROM invoices ORDER BY id DESC";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new HoaDon(
                        rs.getString("code"),
                        rs.getString("customer_code"),
                        rs.getTimestamp("created_at").toLocalDateTime(),
                        rs.getDouble("total")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // dòng hàng của 1 hóa đơn
    public List<HoaDonItem> itemsOf(String invoiceCode) {
        List<HoaDonItem> list = new ArrayList<>();
        String sql = "SELECT invoice_code, product_code, qty, price FROM invoice_items WHERE invoice_code=?";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
ps.setString(1, invoiceCode);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new HoaDonItem(
                            rs.getString("invoice_code"),
                            rs.getString("product_code"),
                            rs.getInt("qty"),
                            rs.getDouble("price")));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // tổng doanh thu theo khoảng ngày (yyyy-MM-dd)
    public double sumTotalBetween(String from, String to) {
        String sql = "SELECT COALESCE(SUM(total),0) FROM invoices WHERE DATE(created_at) BETWEEN ? AND ?";
        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, from);
            ps.setString(2, to);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble(1);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }
}
