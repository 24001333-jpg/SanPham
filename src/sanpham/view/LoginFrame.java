package sanpham.view;

import dao.UserDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class LoginFrame extends JFrame {
    private final JTextField txtUser = new JTextField();
    private final JPasswordField txtPass = new JPasswordField();
    private final JLabel lbMsg = new JLabel(" ", SwingConstants.CENTER);
    private final UserDAO userDAO = new UserDAO();

    public LoginFrame() {
        setTitle("Đăng nhập hệ thống");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 300);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.BG_SOFT);

        JPanel card = UITheme.card(new BorderLayout(12,12));

        JLabel title = UITheme.title("Đăng nhập");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2,2,10,12));
        form.setOpaque(false);
        form.add(new JLabel("Tên đăng nhập:"));
        form.add(txtUser);
        form.add(new JLabel("Mật khẩu:"));
        form.add(txtPass);
        card.add(form, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER,10,0));
        actions.setOpaque(false);
        JButton btnLogin = UITheme.pill("Đăng nhập", UITheme.PRIMARY);
        JButton btnExit  = UITheme.pill("Thoát", UITheme.DANGER);
        actions.add(btnLogin); actions.add(btnExit);

        lbMsg.setForeground(new Color(200,0,0));
        card.add(lbMsg, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);

        // hành vi
        btnLogin.addActionListener(e -> doLogin());
        btnExit.addActionListener(e -> System.exit(0));

        // Enter để login
        KeyAdapter enter = new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) doLogin();
            }
        };
        txtUser.addKeyListener(enter);
        txtPass.addKeyListener(enter);

        txtUser.requestFocusInWindow();
    }

    private void doLogin() {
        String u = txtUser.getText().trim();
        String p = String.valueOf(txtPass.getPassword());
        if (u.isEmpty() || p.isEmpty()) {
            lbMsg.setText("Vui lòng nhập đủ tên đăng nhập và mật khẩu.");
            return;
        }
        String fullName = userDAO.verify(u, p);
        if (fullName != null) {
            // đăng nhập OK → mở MainFrame
            SwingUtilities.invokeLater(() -> {
                new MainFrame().setVisible(true);
                dispose();
            });
        } else {
            lbMsg.setText("Sai tài khoản hoặc mật khẩu.");
            txtPass.setText("");
            txtPass.requestFocusInWindow();
        }
    }
}