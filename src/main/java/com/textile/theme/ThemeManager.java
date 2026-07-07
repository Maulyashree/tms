package com.textile.theme;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;

public class ThemeManager {

    private ThemeManager() {
    }

    public static void applyTheme() {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}