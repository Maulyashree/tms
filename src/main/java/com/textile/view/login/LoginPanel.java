package com.textile.view.login;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginPanel extends JPanel {

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JCheckBox chkRemember;
    private JButton btnLogin;
    private JButton btnCreateAccount;
    private JLabel lblForgot;

    public LoginPanel() {

        setBackground(new Color(245,247,250));
        setLayout(new GridBagLayout());

        JPanel card = createLoginCard();

        add(card);

    }

    private JPanel createLoginCard() {

        JPanel card = new JPanel(new MigLayout(
                "wrap 1,fillx,insets 40 45 40 45",
                "[grow,fill]"
        ));

        card.setPreferredSize(new Dimension(560,650));
        card.setBackground(Color.WHITE);

        JLabel title = new JLabel("Welcome Back");
        title.setFont(new Font("Segoe UI",Font.BOLD,34));

        JLabel subtitle = new JLabel("Sign in to your enterprise account");
        subtitle.setForeground(Color.GRAY);
        subtitle.setFont(new Font("Segoe UI",Font.PLAIN,18));

        JLabel lblEmail = new JLabel("Email Address");
        lblEmail.setFont(new Font("Segoe UI",Font.BOLD,16));

        txtEmail = new JTextField();
        txtEmail.setPreferredSize(new Dimension(100,45));
        txtEmail.setFont(new Font("Segoe UI",Font.PLAIN,16));

        JPanel passwordHeader = new JPanel(new BorderLayout());
        passwordHeader.setOpaque(false);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Segoe UI",Font.BOLD,16));

        lblForgot = new JLabel("Forgot Password?");
        lblForgot.setForeground(new Color(93,63,211));

        passwordHeader.add(lblPassword,BorderLayout.WEST);
        passwordHeader.add(lblForgot,BorderLayout.EAST);

        txtPassword = new JPasswordField();
        txtPassword.setPreferredSize(new Dimension(100,45));
        txtPassword.setFont(new Font("Segoe UI",Font.PLAIN,16));

        chkRemember = new JCheckBox("Remember me for 30 days");
        chkRemember.setBackground(Color.WHITE);

        btnLogin = new JButton("Sign In to Dashboard");
        btnLogin.setPreferredSize(new Dimension(100,50));
        btnLogin.setBackground(new Color(93,63,211));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setFont(new Font("Segoe UI",Font.BOLD,17));

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER,5,0));
        bottom.setOpaque(false);

        JLabel lbl = new JLabel("Don't have an account?");

        btnCreateAccount = new JButton("Create Account");
        btnCreateAccount.setBorderPainted(false);
        btnCreateAccount.setContentAreaFilled(false);
        btnCreateAccount.setForeground(new Color(93,63,211));
        btnCreateAccount.setFont(new Font("Segoe UI",Font.BOLD,15));

        bottom.add(lbl);
        bottom.add(btnCreateAccount);

        JLabel footer = new JLabel(
                "© 2026 Textile Management System • All Rights Reserved",
                SwingConstants.CENTER);

        footer.setForeground(Color.GRAY);

       card.add(title);
       card.add(subtitle, "gapbottom 20");
       card.add(lblEmail);
       card.add(txtEmail, "growx");
       card.add(passwordHeader, "gaptop 10");
       card.add(txtPassword, "growx");
       card.add(chkRemember, "gaptop 10");
       card.add(btnLogin, "growx, gaptop 20");
       card.add(bottom, "gaptop 20, align center");
       card.add(footer, "gaptop 35, align center");
       
       return card;

    }

    public JButton getBtnLogin() {
        return btnLogin;
    }

    public JButton getBtnCreateAccount() {
        return btnCreateAccount;
    }

    public JTextField getTxtEmail() {
        return txtEmail;
    }

    public JPasswordField getTxtPassword() {
        return txtPassword;
    }

    public JCheckBox getChkRemember() {
        return chkRemember;
    }

    public JLabel getLblForgot() {
        return lblForgot;
    }
}