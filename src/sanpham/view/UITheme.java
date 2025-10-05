package sanpham.view;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;

public final class UITheme {
    public static final Color PRIMARY   = new Color( 25, 118, 210);
    public static final Color SUCCESS   = new Color( 46, 204, 113);
    public static final Color WARNING   = new Color(241, 196,  15);
    public static final Color DANGER    = new Color(231,  76,  60);
    public static final Color BG_SOFT   = new Color(248, 250, 252);
    public static final Color HEADER_BG = new Color( 25, 118, 210);
    public static final Color HEADER_FG = Color.WHITE;

    private UITheme() {}

    /** Nút bo tròn, nền màu */
    public static JButton pill(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(8,16,8,16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(new CompoundBorder(new LineBorder(bg.darker(), 0, true),
                                       new EmptyBorder(6,14,6,14)));
        return b;
    }

    /** Card panel bo tròn, có đổ bóng nhẹ */
    public static JPanel card(LayoutManager layout) {
        JPanel p = new JPanel(layout) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0,0,getWidth(),getHeight(),16,16);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(14,14,14,14));
        return p;
    }

    /** Style bảng: header xanh, zebra row */
    public static void styleTable(JTable t) {
        t.setRowHeight(26);
        t.setShowGrid(false);
        t.setIntercellSpacing(new Dimension(0,0));
        JTableHeader hd = t.getTableHeader();
        hd.setBackground(HEADER_BG);
        hd.setForeground(HEADER_FG);
        hd.setReorderingAllowed(false);
        hd.setFont(hd.getFont().deriveFont(Font.BOLD));
        // zebra
        t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245,248,252));
                setBorder(new EmptyBorder(6,10,6,10));
                return c;
            }
        });
    }

    /** Tiêu đề trang */
    public static JLabel title(String text) {
JLabel lb = new JLabel(text, SwingConstants.LEFT);
        lb.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lb.setForeground(PRIMARY);
        return lb;
    }
}

