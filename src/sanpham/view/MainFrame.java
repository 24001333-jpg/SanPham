package sanpham.view;

import javax.swing.*;
import java.awt.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Quản lý cửa hàng quần áo");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(UITheme.BG_SOFT);

       JTabbedPane tabs = new JTabbedPane();
tabs.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
tabs.add("Sản phẩm",   new SanPhamPanel());
tabs.add("Khách hàng", new KhachHangPanel());
tabs.add("Bán hàng",   new BanHangPanel());
tabs.add("Hóa đơn",    new HoaDonPanel());
tabs.add("Doanh thu",  new DoanhThuPanel());
add(tabs, BorderLayout.CENTER);

    }

    public void setVisible(boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

