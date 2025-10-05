package sanpham.view;

import dao.HoaDonDAO;
import model.HoaDon;
import model.HoaDonItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HoaDonPanel extends JPanel {
    private final HoaDonDAO dao = new HoaDonDAO();
    private DefaultTableModel mInv, mItem;
    private JTable tInv, tItem;

    public HoaDonPanel(){
        setOpaque(false);
        setLayout(new BorderLayout(12,12));
        add(UITheme.title("Hóa đơn"), BorderLayout.NORTH);

        // danh sách hóa đơn
        mInv = new DefaultTableModel(new String[]{"Mã HD","Mã KH","Ngày tạo","Tổng"},0){
            @Override public boolean isCellEditable(int r,int c){return false;}
        };
        tInv = new JTable(mInv); UITheme.styleTable(tInv);

        JPanel top = UITheme.card(new BorderLayout());
        top.add(new JScrollPane(tInv), BorderLayout.CENTER);
        add(top, BorderLayout.CENTER);

        // chi tiết hóa đơn
        mItem = new DefaultTableModel(new String[]{"Mã SP","SL","Giá","Thành tiền"},0){
            @Override public boolean isCellEditable(int r,int c){return false;}
        };
        tItem = new JTable(mItem); UITheme.styleTable(tItem);

        JPanel bottom = UITheme.card(new BorderLayout());
        bottom.add(new JLabel("Chi tiết hóa đơn", SwingConstants.CENTER), BorderLayout.NORTH);
        bottom.add(new JScrollPane(tItem), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        tInv.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int r = tInv.getSelectedRow(); if (r<0) return;
            loadItems(mInv.getValueAt(r,0).toString());
        });

        loadInvoices();
    }

    private void loadInvoices(){
        mInv.setRowCount(0);
        List<HoaDon> list = dao.listAll();
        for (HoaDon h : list)
            mInv.addRow(new Object[]{h.getCode(), h.getCustomerCode(), h.getCreatedAt(), h.getTotal()});
        tInv.clearSelection(); mItem.setRowCount(0);
    }
    private void loadItems(String code){
        mItem.setRowCount(0);
        for (HoaDonItem it : dao.itemsOf(code))
            mItem.addRow(new Object[]{it.getProductCode(), it.getQty(), it.getPrice(), it.getLineTotal()});
    }
}
