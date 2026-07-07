package com.textile.components;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class StatCard extends JPanel {

    public StatCard(String value, String title) {

        setOpaque(true);
        setBackground(new Color(255,255,255,0));
        setPreferredSize(new Dimension(190, 110));
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 34));
        lblValue.setForeground(Color.WHITE);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblTitle.setForeground(new Color(220,220,220));

        add(lblValue, BorderLayout.CENTER);
        add(lblTitle, BorderLayout.SOUTH);
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(new Color(255,255,255,18));

        g2.fillRoundRect(
                0,
                0,
                getWidth(),
                getHeight(),
                28,
                28);

        g2.setColor(new Color(255,255,255,35));

        g2.drawRoundRect(
                0,
                0,
                getWidth()-1,
                getHeight()-1,
                28,
                28);

        g2.dispose();

        super.paintComponent(g);
    }

}