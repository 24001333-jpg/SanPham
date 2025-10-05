package sanpham.view;

import dao.HoaDonDAO;
import dao.KhachHangDao;
import dao.SanPhamDAO;
import model.HoaDon;
import model.HoaDonItem;
import model.KhachHang;
import model.SanPham;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class BanHangPanel extends JPanel {
    private final SanPhamDAO spDAO = new SanPhamDAO();
    private final KhachHangDao khDAO = new KhachHangDao();
    private final HoaDonDAO  hdDAO = new HoaDonDAO();

    private DefaultTableModel mSP, mCart;
    private JTable tSP, tCart;
    private JComboBox<String> cbKhach;
    private JSpinner spQty;

    // mục trong giỏ
    static class CartItem {
        String code, name; int qty; double price;
        CartItem(String c, String n, int q, double p){ code=c; name=n; qty=q; price=p; }
        double total(){ return price * qty; }
    }
    private final List<CartItem> cart = new ArrayList<>();

    public BanHangPanel() {
        setOpaque(false);
        setLayout(new BorderLayout(12,12));

        add(UITheme.title("Bán hàng"), BorderLayout.NORTH);

        // ==== BẢNG SẢN PHẨM (bên trái)
        mSP = new DefaultTableModel(new String[]{"Mã","Tên","Loại","Giá","Tồn"},0){
            @Override public boolean isCellEditable(int r,int c){return false;}
        };
        tSP = new JTable(mSP);
        UITheme.styleTable(tSP);
        JPanel left = UITheme.card(new BorderLayout());
        left.add(new JScrollPane(tSP), BorderLayout.CENTER);
        add(left, BorderLayout.CENTER);

        // ==== GIỎ HÀNG + HÀNH ĐỘNG (bên phải)
        mCart = new DefaultTableModel(new String[]{"Mã","Tên","SL","Giá","Thành tiền"},0){
            @Override public boolean isCellEditable(int r,int c){return false;}
        };
        tCart = new JTable(mCart);
        UITheme.styleTable(tCart);

        JPanel right = new JPanel(new BorderLayout(8,8));
        right.setOpaque(false);

        JPanel cartCard = UITheme.card(new BorderLayout());
        cartCard.add(new JLabel("Giỏ hàng", SwingConstants.CENTER), BorderLayout.NORTH);
        cartCard.add(new JScrollPane(tCart), BorderLayout.CENTER);
        right.add(cartCard, BorderLayout.CENTER);

        JPanel actCard = UITheme.card(new GridLayout(0,1,8,8));
        cbKhach = new JComboBox<>();
        spQty   = new JSpinner(new SpinnerNumberModel(1,1,1000,1));
        JButton bAdd    = UITheme.pill("➕ Thêm vào giỏ", UITheme.SUCCESS);
        JButton bRemove = UITheme.pill("🗑 Xóa khỏi giỏ", UITheme.DANGER);
        JButton bPay    = UITheme.pill("💳 Thanh toán", UITheme.PRIMARY);

        actCard.add(new JLabel("Khách hàng:"));
        actCard.add(cbKhach);
        actCard.add(new JLabel("Số lượng:"));
        actCard.add(spQty);
        actCard.add(bAdd);
        actCard.add(bRemove);
        actCard.add(bPay);
right.add(actCard, BorderLayout.SOUTH);
        add(right, BorderLayout.EAST);

        // ==== SỰ KIỆN
        bAdd.addActionListener(e -> addToCart());
        bRemove.addActionListener(e -> removeFromCart());
        bPay.addActionListener(e -> checkout());

        loadProducts();
        loadCustomers();
    }

    // ====== NẠP DỮ LIỆU ======
    private void loadProducts(){
        mSP.setRowCount(0);
        for (SanPham sp : spDAO.getAllSanPham()) {
            mSP.addRow(new Object[]{ sp.getMaSP(), sp.getTenSP(), sp.getLoai(), sp.getGia(), sp.getSoLuong() });
        }
    }
    private void loadCustomers(){
        cbKhach.removeAllItems();
        for (KhachHang kh : khDAO.getAll())
            cbKhach.addItem(kh.getMaKH()+" - "+kh.getTenKH());
    }

    // ====== GIỎ HÀNG ======
    private void addToCart(){
        int r = tSP.getSelectedRow();
        if (r<0){ JOptionPane.showMessageDialog(this,"Chọn sản phẩm!"); return; }
        String code  = mSP.getValueAt(r,0).toString();
        String name  = mSP.getValueAt(r,1).toString();
        double price = Double.parseDouble(mSP.getValueAt(r,3).toString());
        int stock    = Integer.parseInt(mSP.getValueAt(r,4).toString());
        int qty      = (Integer) spQty.getValue();
        if (qty > stock){ JOptionPane.showMessageDialog(this,"Vượt quá tồn kho!"); return; }

        for (CartItem it : cart){
            if (it.code.equals(code)){
                if (it.qty + qty > stock){ JOptionPane.showMessageDialog(this,"Vượt quá tồn kho!"); return; }
                it.qty += qty; refreshCart(); return;
            }
        }
        cart.add(new CartItem(code, name, qty, price));
        refreshCart();
    }
    private void removeFromCart(){
        int r = tCart.getSelectedRow(); if (r<0) return;
        cart.remove(r); refreshCart();
    }
    private void refreshCart(){
        mCart.setRowCount(0);
        for (CartItem it : cart)
            mCart.addRow(new Object[]{ it.code, it.name, it.qty, it.price, it.total() });
    }

    // ====== THANH TOÁN + IN HÓA ĐƠN ======
    private void checkout(){
        if (cart.isEmpty()){ JOptionPane.showMessageDialog(this,"Giỏ hàng trống!"); return; }
        if (cbKhach.getItemCount()==0){ JOptionPane.showMessageDialog(this,"Chưa có khách hàng!"); return; }
        String customerCode = cbKhach.getSelectedItem().toString().split(" - ")[0];

        String code = "HD" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        double total = cart.stream().mapToDouble(CartItem::total).sum();
        HoaDon hd = new HoaDon(code, customerCode, LocalDateTime.now(), total);

        // Convert sang items
        List<HoaDonItem> items = new ArrayList<>();
        for (CartItem it : cart) items.add(new HoaDonItem(code, it.code, it.qty, it.price));

        // trừ tồn kho trước
        for (CartItem it : cart) {
if (!spDAO.decreaseStock(it.code, it.qty)) {
                JOptionPane.showMessageDialog(this,"Không đủ tồn kho cho: " + it.name);
                loadProducts(); return;
            }
        }

        if (hdDAO.createInvoice(hd, items)) {
            // ✅ hiện & in hóa đơn
            showInvoice(code, customerCode, new ArrayList<>(cart), total);

            // dọn giỏ
            cart.clear(); refreshCart(); loadProducts();
        } else {
            JOptionPane.showMessageDialog(this,"Lỗi thanh toán!");
        }
    }

    /** Hiển thị dialog hóa đơn + nút in */
    private void showInvoice(String code, String customerCode, List<CartItem> items, double total) {
        String receipt = buildReceiptText(code, customerCode, items, total);

        JDialog dlg = new JDialog(SwingUtilities.getWindowAncestor(this), "Hóa đơn " + code,
                Dialog.ModalityType.APPLICATION_MODAL);

        JTextArea ta = new JTextArea(receipt);
        ta.setEditable(false);
        ta.setFont(new Font("Consolas", Font.PLAIN, 13));
        JScrollPane sp = new JScrollPane(ta);

        JButton btnPrint = UITheme.pill("🖨 In hóa đơn", UITheme.PRIMARY);
        JButton btnClose = UITheme.pill("Đóng", UITheme.DANGER);

        btnPrint.addActionListener(ev -> {
            try {
                boolean ok = ta.print(); // mở hộp thoại chọn máy in
                if (!ok) JOptionPane.showMessageDialog(dlg, "Đã hủy in.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dlg, "In lỗi: " + ex.getMessage());
            }
        });
        btnClose.addActionListener(ev -> dlg.dispose());

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT,10,10));
        south.add(btnPrint); south.add(btnClose);

        dlg.getContentPane().setLayout(new BorderLayout(10,10));
        dlg.getContentPane().add(sp, BorderLayout.CENTER);
        dlg.getContentPane().add(south, BorderLayout.SOUTH);
        dlg.setSize(520, 600);
        dlg.setLocationRelativeTo(this);
        dlg.setVisible(true);
    }

    /** Dựng text hóa đơn (kiểu receipt 58–80mm) để in đẹp */
    private String buildReceiptText(String code, String customerCode, List<CartItem> items, double total) {
        String store = "CUA HANG QUAN AO";
        String addr  = "120 Cau Giay, TP.Ha Noi";
        String phone = "0123 456 789";
        String date  = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        StringBuilder sb = new StringBuilder();
        sb.append(center(store, 38)).append('\n');
        sb.append(center(addr, 38)).append('\n');
        sb.append(center("Tel: " + phone, 38)).append('\n');
        sb.append(repeat('-', 38)).append('\n');
        sb.append(String.format("HD: %-12s  Ngay: %s%n", code, date));
        sb.append(String.format("KH: %s%n", customerCode));
        sb.append(repeat('-', 38)).append('\n');
sb.append(String.format("%-6s %-14s %4s %6s %7s%n", "Ma", "Ten", "SL", "Gia", "TTien"));
        sb.append(repeat('-', 38)).append('\n');

        for (CartItem it : items) {
            String ten = truncate(it.name, 14);
            sb.append(String.format("%-6s %-14s %4d %6.0f %7.0f%n",
                    it.code, ten, it.qty, it.price, it.total()));
        }
        sb.append(repeat('-', 38)).append('\n');
        sb.append(String.format("%-26s %,11.0f%n", "TONG CONG:", total));
        sb.append('\n').append(center("Cam on quy khach!", 38)).append('\n');
        return sb.toString();
    }

    // ===== Helpers định dạng text cho receipt =====
    private static String repeat(char ch, int n) {
        char[] a = new char[n]; java.util.Arrays.fill(a, ch); return new String(a);
    }
    private static String center(String s, int width) {
        if (s.length() >= width) return s;
        int pad = (width - s.length())/2;
        return " ".repeat(Math.max(0, pad)) + s;
    }
    private static String truncate(String s, int max) {
        return (s.length() > max) ? s.substring(0, max-1) + "…" : s;
    }
}
