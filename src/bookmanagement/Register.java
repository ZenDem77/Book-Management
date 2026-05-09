package bookmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Register extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword, txtConfirm;
    private JButton btnSubmit, btnClear;

    public Register() {
        setTitle("Register");
        setSize(350, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(30, 30, 90, 25);
        txtUsername = new JTextField();
        txtUsername.setBounds(130, 30, 150, 25);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(30, 70, 90, 25);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(130, 70, 150, 25);

        JLabel lblConfirm = new JLabel("Confirm Pass:");
        lblConfirm.setBounds(30, 110, 90, 25);
        txtConfirm = new JPasswordField();
        txtConfirm.setBounds(130, 110, 150, 25);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(60, 160, 90, 25);

        btnClear = new JButton("Clear");
        btnClear.setBounds(170, 160, 90, 25);

        add(lblUsername); add(txtUsername);
        add(lblPassword); add(txtPassword);
        add(lblConfirm); add(txtConfirm);
        add(btnSubmit); add(btnClear);

        btnSubmit.addActionListener(e -> btnSubmitActionPerformed());
        btnClear.addActionListener(e -> btnClearActionPerformed());
    }

    private void btnSubmitActionPerformed() {
        String user = txtUsername.getText();
        String pass = String.valueOf(txtPassword.getPassword());
        String confirm = String.valueOf(txtConfirm.getPassword());

        if (!pass.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
            return;
        }

        try {
            Connection conn = DBConnection.getConnection();

            String check = "SELECT * FROM tblusers WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(check);
            ps.setString(1, user);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Username already exists!");
            } else {
                String sql = "INSERT INTO tblusers (username, password) VALUES (?,?)";
                PreparedStatement ps2 = conn.prepareStatement(sql);
                ps2.setString(1, user);
                ps2.setString(2, pass);
                ps2.executeUpdate();
                JOptionPane.showMessageDialog(this, "Registered successfully!");
                new Login().setVisible(true);
                this.setVisible(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void btnClearActionPerformed() {
        txtUsername.setText("");
        txtPassword.setText("");
        txtConfirm.setText("");
    }
}