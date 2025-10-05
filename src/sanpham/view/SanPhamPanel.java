package sanpham.view;

import dao.SanPhamDAO;
import model.SanPham;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SanPhamPanel extends JPanel {
    private final SanPhamDAO dao = new SanPhamDAO();

    private DefaultTableModel model;
    private JTable table;

    private JTextField txtMa   = new JTextField();
    private JTextField txtTen  = new JTextField();
    private JComboBox<String> cbLoai =
            new JComboBox<>(new String[]{"Áo sơ mi","Áo thun","Áo khoác","Quần jean","Váy","Khác"});
    private JTextField txtGia  = new JTextField();
    private JTextField txtSL   = new JTextField();

    public SanPhamPanel() {
        setOpaque(false);
        setLayout(new BorderLayout(12,12));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(UITheme.title("Quản lý sản phẩm"), BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // Table card
        model = new DefaultTableModel(new String[]{"Mã SP","Tên SP","Loại","Giá","Số lượng"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        UITheme.styleTable(table);

        JPanel tableCard = UITheme.card(new BorderLayout());
        tableCard.add(new JScrollPane(table), BorderLayout.CENTER);
        add(tableCard, BorderLayout.CENTER);

        // Form + buttons card
        JPanel form = new JPanel(new GridLayout(2,5,10,10));
        form.setOpaque(false);
        form.add(label("Mã SP"));     form.add(label("Tên SP"));
        form.add(label("Loại"));      form.add(label("Giá"));
        form.add(label("Số lượng"));
        form.add(txtMa); form.add(txtTen); form.add(cbLoai); form.add(txtGia); form.add(txtSL);

        JButton bLoad = UITheme.pill("Tải dữ liệu", UITheme.PRIMARY);
        JButton bAdd  = UITheme.pill("➕ Thêm",      UITheme.SUCCESS);
        JButton bUpd  = UITheme.pill("✏ Sửa",       UITheme.WARNING);
        JButton bDel  = UITheme.pill("🗑 Xóa",       UITheme.DANGER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT,10,0));
        btns.setOpaque(false);
        btns.add(bLoad); btns.add(bAdd); btns.add(bUpd); btns.add(bDel);

        JPanel southCard = UITheme.card(new BorderLayout(10,10));
        southCard.add(form, BorderLayout.CENTER);
        southCard.add(btns, BorderLayout.SOUTH);
        add(southCard, BorderLayout.SOUTH);

        // Events
        bLoad.addActionListener(e -> loadData());
        bAdd.addActionListener(e -> addSP());
        bUpd.addActionListener(e -> updateSP());
        bDel.addActionListener(e -> deleteSP());

        table.getSelectionModel().addListSelectionListener(e -> {
            int r = table.getSelectedRow();
            if (!e.getValueIsAdjusting() && r >= 0) {
txtMa.setText(model.getValueAt(r,0).toString());
                txtTen.setText(model.getValueAt(r,1).toString());
                cbLoai.setSelectedItem(model.getValueAt(r,2).toString());
                txtGia.setText(model.getValueAt(r,3).toString());
                txtSL.setText(model.getValueAt(r,4).toString());
            }
        });

        loadData();
    }

    private JLabel label(String t) {
        JLabel lb = new JLabel(t);
        lb.setForeground(new Color(105, 115, 125));
        return lb;
    }

    private void loadData() {
        model.setRowCount(0);
        List<SanPham> list = (List<SanPham>) dao.getAllSanPham();
        for (SanPham sp : list) {
            model.addRow(new Object[]{ sp.getMaSP(), sp.getTenSP(), sp.getLoai(), sp.getGia(), sp.getSoLuong() });
        }
        table.clearSelection();
    }

    private boolean validForm() {
        if (txtMa.getText().trim().isEmpty() || txtTen.getText().trim().isEmpty()
                || txtGia.getText().trim().isEmpty() || txtSL.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đủ Mã, Tên, Giá, Số lượng!");
            return false;
        }
        try { Double.parseDouble(txtGia.getText().trim()); Integer.parseInt(txtSL.getText().trim()); }
        catch (Exception e) { JOptionPane.showMessageDialog(this, "Giá/Số lượng không hợp lệ!"); return false; }
        return true;
    }

    private void addSP() {
        if (!validForm()) return;
        SanPham sp = new SanPham(
                txtMa.getText().trim(),
                txtTen.getText().trim(),
                cbLoai.getSelectedItem().toString(),
                Double.parseDouble(txtGia.getText().trim()),
                Integer.parseInt(txtSL.getText().trim()));
        if (dao.insertSanPham(sp)) { loadData(); clear(); JOptionPane.showMessageDialog(this,"Đã thêm!"); }
        else JOptionPane.showMessageDialog(this,"Thêm thất bại (trùng mã?)");
    }

    private void updateSP() {
        if (!validForm()) return;
        SanPham sp = new SanPham(
                txtMa.getText().trim(),
                txtTen.getText().trim(),
                cbLoai.getSelectedItem().toString(),
                Double.parseDouble(txtGia.getText().trim()),
                Integer.parseInt(txtSL.getText().trim()));
        if (dao.updateSanPham(sp)) { loadData(); JOptionPane.showMessageDialog(this,"Đã cập nhật!"); }
        else JOptionPane.showMessageDialog(this,"Cập nhật thất bại!");
    }

    private void deleteSP() {
        int r = table.getSelectedRow();
        if (r < 0) { JOptionPane.showMessageDialog(this,"Chọn 1 dòng để xóa"); return; }
        String code = model.getValueAt(r,0).toString();
        if (dao.deleteSanPham(code)) { loadData(); clear(); JOptionPane.showMessageDialog(this,"Đã xóa!"); }
        else JOptionPane.showMessageDialog(this,"Xóa thất bại!");
    }

    private void clear() {
txtMa.setText(""); txtTen.setText(""); txtGia.setText(""); txtSL.setText("");
        cbLoai.setSelectedIndex(0); table.clearSelection();
    }
}

