package com.textile.view.login;

import java.awt.BorderLayout;
import javax.swing.JFrame;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Textile Management System");
        setSize(1800, 950);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        HeroPanel heroPanel = new HeroPanel();
        heroPanel.setPreferredSize(new java.awt.Dimension(820, 950));

        add(heroPanel, BorderLayout.WEST);
        add(new LoginPanel(), BorderLayout.CENTER);
    }
}