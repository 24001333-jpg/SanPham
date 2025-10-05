package sanpham.view;

import javax.swing.*;
import java.awt.*;

public class App {
    public static void main(String[] args) {
        // Nimbus + font
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName()); break;
                }
            }
        } catch (Exception ignored) {}
        UIManager.put("defaultFont", new Font("Segoe UI", Font.PLAIN, 13));

        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}