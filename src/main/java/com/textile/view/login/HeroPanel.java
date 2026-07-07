package com.textile.view.login;

import com.textile.components.StatCard;
import com.textile.theme.AppColors;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class HeroPanel extends JPanel {

    public HeroPanel() {

        setBackground(AppColors.SIDEBAR);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(50,60,50,60));

        add(createTop(),BorderLayout.NORTH);
        add(createCenter(),BorderLayout.CENTER);
        add(createBottom(),BorderLayout.SOUTH);

    }

    private JPanel createTop(){

        JPanel panel=new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));

        JLabel logo=new JLabel("🧵 TextileMgmt");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI",Font.BOLD,36));

        JLabel version=new JLabel(" Enterprise ERP — v4.2.1 ");
        version.setOpaque(true);
        version.setBackground(new Color(70,72,170));
        version.setForeground(Color.WHITE);
        version.setFont(new Font("Segoe UI",Font.BOLD,16));

        panel.add(logo);
        panel.add(Box.createVerticalStrut(25));
        panel.add(version);

        return panel;

    }

    private JPanel createCenter(){

        JPanel panel=new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));

        panel.add(Box.createVerticalGlue());

        JLabel title1=new JLabel("Manage Your Textile");
        title1.setForeground(Color.WHITE);
        title1.setFont(new Font("Segoe UI",Font.BOLD,58));

        JLabel title2=new JLabel("Business Smarter");
        title2.setForeground(new Color(180,185,255));
        title2.setFont(new Font("Segoe UI",Font.BOLD,58));

        JLabel desc=new JLabel(
                "<html><div style='width:560px;'>"
                        +"A complete enterprise resource planning system for textile manufacturing—from raw materials to finished goods and beyond."
                        +"</div></html>");

        desc.setForeground(new Color(225,225,225));
        desc.setFont(new Font("Segoe UI",Font.PLAIN,24));

        panel.add(title1);
        panel.add(Box.createVerticalStrut(10));
        panel.add(title2);
        panel.add(Box.createVerticalStrut(35));
        panel.add(desc);

        panel.add(Box.createVerticalGlue());

        return panel;

    }

    private JPanel createBottom(){

        JPanel panel=new JPanel(new FlowLayout(FlowLayout.LEFT,20,0));
        panel.setOpaque(false);

        panel.add(new StatCard("1,248","Products Tracked"));
        panel.add(new StatCard("347","Employees"));
        panel.add(new StatCard("$3.45M","Annual Revenue"));

        return panel;

    }

}