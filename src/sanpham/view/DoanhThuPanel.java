package sanpham.view;

import dao.HoaDonDAO;

import javax.swing.*;
import java.awt.*;

public class DoanhThuPanel extends JPanel {
    private final HoaDonDAO dao = new HoaDonDAO();
    private final JTextField txtFrom = new JTextField(10);
    private final JTextField txtTo   = new JTextField(10);
    private final JLabel lbTotal = new JLabel("0", SwingConstants.CENTER);

    public DoanhThuPanel(){
        setOpaque(false);
        setLayout(new BorderLayout(12,12));
        add(UITheme.title("Doanh thu"), BorderLayout.NORTH);

        JPanel top = UITheme.card(new FlowLayout(FlowLayout.LEFT,12,8));
        top.add(new JLabel("Từ (yyyy-MM-dd):"));
        top.add(txtFrom);
        top.add(new JLabel("Đến:"));
        top.add(txtTo);
        JButton b = UITheme.pill("Tính doanh thu", UITheme.PRIMARY);
        top.add(b);
        add(top, BorderLayout.CENTER);

        JPanel center = UITheme.card(new BorderLayout());
        lbTotal.setFont(lbTotal.getFont().deriveFont(Font.BOLD, 24f));
        center.add(lbTotal, BorderLayout.CENTER);
        add(center, BorderLayout.SOUTH);

        b.addActionListener(e -> calc());
    }
    private void calc(){
        String from = txtFrom.getText().trim();
        String to   = txtTo.getText().trim();
        double total = dao.sumTotalBetween(from, to);
        lbTotal.setText(String.format("Tổng doanh thu: %,.0f VND", total));
    }
}

