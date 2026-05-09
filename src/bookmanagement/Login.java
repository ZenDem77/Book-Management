package bookmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnClear, btnRegister;

    public Login() {
        setTitle("Login");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(30, 30, 80, 25);
        txtUsername = new JTextField();
        txtUsername.setBounds(120, 30, 150, 25);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(30, 70, 80, 25);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(120, 70, 150, 25);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(30, 120, 80, 25);

        btnClear = new JButton("Clear");
        btnClear.setBounds(120, 120, 80, 25);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(210, 120, 90, 25);

        add(lblUsername); add(txtUsername);
        add(lblPassword); add(txtPassword);
        add(btnLogin); add(btnClear); add(btnRegister);

        btnLogin.addActionListener(e -> btnLoginActionPerformed());
        btnClear.addActionListener(e -> btnClearActionPerformed());
        btnRegister.addActionListener(e -> btnRegisterActionPerformed());
    }

    private void btnLoginActionPerformed() {
        String user = txtUsername.getText();
        String pass = String.valueOf(txtPassword.getPassword());

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM tblusers WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                new BookRegistration().setVisible(true);
                this.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void btnClearActionPerformed() {
        txtUsername.setText("");
        txtPassword.setText("");
    }

    private void btnRegisterActionPerformed() {
        new Register().setVisible(true);
        this.setVisible(false);
    }

    public static void main(String[] args) {
        new Login().setVisible(true);
    }
}