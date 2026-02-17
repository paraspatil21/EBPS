package com.ebps;

import com.ebps.ui.LoginFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Set Look and Feel to System Default (Windows) or Metal if preferred,
        // User requested "default Java Swing appearance" which usually implies Metal
        // (CrossPlatform)
        // or just no custom specific theme libs.
        // "Use default Java Swing appearance only." -> Metal is the default.
        try {
            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }



        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
