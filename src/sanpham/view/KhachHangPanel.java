package sanpham.view;

import dao.KhachHangDao;
import model.KhachHang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class KhachHangPanel extends JPanel {
    private final KhachHangDao dao = new KhachHangDao();
    private DefaultTableModel model;
    private JTable table;

    private JTextField txtMa = new JTextField();
    private JTextField txtTen = new JTextField();
    private JTextField txtSDT = new JTextField();

    public KhachHangPanel() {
        setOpaque(false);
        setLayout(new BorderLayout(12,12));

        // Tiêu đề
        add(UITheme.title("Quản lý khách hàng"), BorderLayout.NORTH);

        // Bảng
        model = new DefaultTableModel(new String[]{"Mã KH","Tên KH","SĐT"},0) {
            @Override public boolean isCellEditable(int r,int c){return false;}
        };
        table = new JTable(model);
        UITheme.styleTable(table);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Form nhập
        JPanel form = new JPanel(new GridLayout(2,3,10,10));
        form.setOpaque(false);
        form.add(new JLabel("Mã KH")); form.add(new JLabel("Tên KH")); form.add(new JLabel("SĐT"));
        form.add(txtMa); form.add(txtTen); form.add(txtSDT);

        JButton bLoad = UITheme.pill("Tải dữ liệu", UITheme.PRIMARY);
        JButton bAdd  = UITheme.pill("➕ Thêm", UITheme.SUCCESS);
        JButton bDel  = UITheme.pill("🗑 Xóa", UITheme.DANGER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btns.setOpaque(false);
        btns.add(bLoad); btns.add(bAdd); btns.add(bDel);

        JPanel south = new JPanel(new BorderLayout(10,10));
        south.setOpaque(false);
        south.add(form, BorderLayout.CENTER);
        south.add(btns, BorderLayout.SOUTH);
        add(south, BorderLayout.SOUTH);

        // Events
        bLoad.addActionListener(e -> loadData());
        bAdd.addActionListener(e -> addKH());
        bDel.addActionListener(e -> deleteKH());

        loadData();
    }

    private void loadData() {
        model.setRowCount(0);
        List<KhachHang> list = dao.getAll();
        for (KhachHang kh : list) {
            model.addRow(new Object[]{kh.getMaKH(), kh.getTenKH(), kh.getSdt()});
        }
    }

    private void addKH() {
        KhachHang kh = new KhachHang(txtMa.getText(), txtTen.getText(), txtSDT.getText());
        if (dao.insert(kh)) { loadData(); JOptionPane.showMessageDialog(this,"Đã thêm KH!"); }
        else JOptionPane.showMessageDialog(this,"Thêm thất bại!");
    }

    private void deleteKH() {
        int r = table.getSelectedRow();
        if (r<0) { JOptionPane.showMessageDialog(this,"Chọn KH để xóa!"); return; }
        String code = model.getValueAt(r,0).toString();
        if (dao.delete(code)) { loadData(); JOptionPane.showMessageDialog(this,"Đã xóa KH!"); }
    }
}
