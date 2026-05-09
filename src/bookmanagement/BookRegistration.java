package bookmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BookRegistration extends JFrame {
    private JTextField txtBookID, txtTitle, txtAuthor, txtCategory, txtStatus, txtSearch;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnRefresh;
    private JTable tblBooks;
    private JScrollPane scrollPane;

    public BookRegistration() {
        setTitle("Book Registration");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Labels and Fields
        JLabel lblBookID = new JLabel("Book ID:");
        lblBookID.setBounds(20, 20, 80, 25);
        txtBookID = new JTextField();
        txtBookID.setBounds(110, 20, 150, 25);

        JLabel lblTitle = new JLabel("Title:");
        lblTitle.setBounds(20, 55, 80, 25);
        txtTitle = new JTextField();
        txtTitle.setBounds(110, 55, 150, 25);

        JLabel lblAuthor = new JLabel("Author:");
        lblAuthor.setBounds(20, 90, 80, 25);
        txtAuthor = new JTextField();
        txtAuthor.setBounds(110, 90, 150, 25);

        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setBounds(20, 125, 80, 25);
        txtCategory = new JTextField();
        txtCategory.setBounds(110, 125, 150, 25);

        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setBounds(20, 160, 80, 25);
        txtStatus = new JTextField();
        txtStatus.setBounds(110, 160, 150, 25);

        JLabel lblSearch = new JLabel("Search:");
        lblSearch.setBounds(20, 195, 80, 25);
        txtSearch = new JTextField();
        txtSearch.setBounds(110, 195, 150, 25);

        // Buttons
        btnAdd = new JButton("ADD");
        btnAdd.setBounds(20, 230, 80, 25);

        btnUpdate = new JButton("UPDATE");
        btnUpdate.setBounds(110, 230, 90, 25);

        btnDelete = new JButton("DELETE");
        btnDelete.setBounds(210, 230, 80, 25);

        btnClear = new JButton("CLEAR");
        btnClear.setBounds(300, 230, 80, 25);

        btnRefresh = new JButton("REFRESH");
        btnRefresh.setBounds(390, 230, 90, 25);

        // Table
        tblBooks = new JTable();
        tblBooks.setModel(new DefaultTableModel(
                new Object[]{"Book ID", "Title", "Author", "Category", "Status"}, 0
        ));
        scrollPane = new JScrollPane(tblBooks);
        scrollPane.setBounds(20, 270, 640, 180);

        // Add to frame
        add(lblBookID); add(txtBookID);
        add(lblTitle); add(txtTitle);
        add(lblAuthor); add(txtAuthor);
        add(lblCategory); add(txtCategory);
        add(lblStatus); add(txtStatus);
        add(lblSearch); add(txtSearch);
        add(btnAdd); add(btnUpdate);
        add(btnDelete); add(btnClear);
        add(btnRefresh); add(scrollPane);

        // Action Listeners
        btnAdd.addActionListener(e -> btnAddActionPerformed());
        btnUpdate.addActionListener(e -> btnUpdateActionPerformed());
        btnDelete.addActionListener(e -> btnDeleteActionPerformed());
        btnClear.addActionListener(e -> btnClearActionPerformed());
        btnRefresh.addActionListener(e -> btnRefreshActionPerformed());

        tblBooks.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                tblBooksMouseClicked();
            }
        });

        txtSearch.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                txtSearchKeyReleased();
            }
        });

        loadBooks();
    }

    private void loadBooks() {
        try {
            DefaultTableModel model = (DefaultTableModel) tblBooks.getModel();
            model.setRowCount(0);
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM tblbooks";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("bookid"), rs.getString("title"),
                        rs.getString("author"), rs.getString("category"), rs.getString("status")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void btnAddActionPerformed() {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO tblbooks (title, author, category, status) VALUES (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtTitle.getText());
            ps.setString(2, txtAuthor.getText());
            ps.setString(3, txtCategory.getText());
            ps.setString(4, txtStatus.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Book added!");
            loadBooks();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void btnUpdateActionPerformed() {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "UPDATE tblbooks SET title=?, author=?, category=?, status=? WHERE bookid=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtTitle.getText());
            ps.setString(2, txtAuthor.getText());
            ps.setString(3, txtCategory.getText());
            ps.setString(4, txtStatus.getText());
            ps.setInt(5, Integer.parseInt(txtBookID.getText()));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Book updated!");
            loadBooks();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void btnDeleteActionPerformed() {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "DELETE FROM tblbooks WHERE bookid=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(txtBookID.getText()));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Book deleted!");
            loadBooks();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void btnClearActionPerformed() {
        txtBookID.setText("");
        txtTitle.setText("");
        txtAuthor.setText("");
        txtCategory.setText("");
        txtStatus.setText("");
    }

    private void btnRefreshActionPerformed() {
        txtSearch.setText("");
        loadBooks();
    }

    private void tblBooksMouseClicked() {
        int row = tblBooks.getSelectedRow();
        txtBookID.setText(tblBooks.getValueAt(row, 0).toString());
        txtTitle.setText(tblBooks.getValueAt(row, 1).toString());
        txtAuthor.setText(tblBooks.getValueAt(row, 2).toString());
        txtCategory.setText(tblBooks.getValueAt(row, 3).toString());
        txtStatus.setText(tblBooks.getValueAt(row, 4).toString());
    }

    private void txtSearchKeyReleased() {
        try {
            DefaultTableModel model = (DefaultTableModel) tblBooks.getModel();
            model.setRowCount(0);
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM tblbooks WHERE title LIKE ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + txtSearch.getText() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("bookid"), rs.getString("title"),
                        rs.getString("author"), rs.getString("category"), rs.getString("status")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}