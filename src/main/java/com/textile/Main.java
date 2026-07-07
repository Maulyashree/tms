package com.textile;

import com.textile.theme.ThemeManager;
import com.textile.view.login.LoginFrame;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        ThemeManager.applyTheme();

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });

    }
}