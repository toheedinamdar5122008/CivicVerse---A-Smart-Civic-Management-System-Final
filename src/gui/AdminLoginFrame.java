/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package gui;

import db.DBConnection;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class AdminLoginFrame extends JFrame {

    private JTextField emailOrUserField;
    private JPasswordField passwordField;

    public AdminLoginFrame() {
        setTitle("CivicVerse - Municipal Admin Portal Login");
        setSize(450, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Background Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(15, 23, 42)); // Dark Slate
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Header Title
        JLabel titleLabel = new JLabel("Admin Login");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(255, 215, 0)); // Gold Accent
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subTitleLabel = new JLabel("Authorized Municipal Staff Only");
        subTitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subTitleLabel.setForeground(new Color(148, 163, 184));
        subTitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Form Fields
        emailOrUserField = createStyledTextField();
        passwordField = createStyledPasswordField();

        // Login Button
        JButton loginBtn = new JButton("Login to Portal");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginBtn.setBackground(new Color(37, 99, 235));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setOpaque(true);
        loginBtn.setMaximumSize(new Dimension(370, 42));
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Back Button
        JButton backBtn = new JButton("Back to Welcome");
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        backBtn.setBackground(new Color(51, 65, 85));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setBorderPainted(false);
        backBtn.setOpaque(true);
        backBtn.setMaximumSize(new Dimension(370, 35));
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Action Listeners
        loginBtn.addActionListener(e -> performAdminLogin());

        backBtn.addActionListener(e -> {
            this.dispose();
            new WelcomePage().setVisible(true);
        });

        // Assemble Components
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        mainPanel.add(subTitleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        mainPanel.add(createLabeledBlock("Email or Username:", emailOrUserField));
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        mainPanel.add(createLabeledBlock("Password:", passwordField));
        mainPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        mainPanel.add(loginBtn);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(backBtn);

        add(mainPanel);
    }

    private void performAdminLogin() {
        String inputUser = emailOrUserField.getText().trim();
        String inputPassword = new String(passwordField.getPassword()).trim();

        if (inputUser.isEmpty() || inputPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Email/Username and Password.", "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            // Case-insensitive check for role='ADMIN' or role='admin'
            String sql = "SELECT * FROM users WHERE (email = ? OR full_name = ?) AND password = ? AND LOWER(role) = 'admin'";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, inputUser);
            pst.setString(2, inputUser);
            pst.setString(3, inputPassword);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                int adminId = 1;
                try {
                    adminId = rs.getInt("id");
                } catch (Exception ex) {
                    try {
                        adminId = rs.getInt("user_id");
                    } catch (Exception e2) {
                        adminId = 1;
                    }
                }

                String adminName = rs.getString("full_name");

                JOptionPane.showMessageDialog(this, "Admin Authentication Successful! Welcome, " + adminName + ".");
                
                // Hide Login Frame and Open Dashboard smoothly
                this.dispose();
                
                final int finalAdminId = adminId;
                SwingUtilities.invokeLater(() -> {
                    AdminDashboard dashboard = new AdminDashboard(finalAdminId, adminName);
                    dashboard.setVisible(true);
                });

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Admin Credentials or Unauthorized Access.\n(Ensure user role is 'ADMIN' in the database)", "Access Denied", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel createLabeledBlock(String labelText, JComponent field) {
        JPanel block = new JPanel();
        block.setLayout(new BoxLayout(block, BoxLayout.Y_AXIS));
        block.setOpaque(false);
        block.setAlignmentX(Component.CENTER_ALIGNMENT);
        block.setMaximumSize(new Dimension(370, 60));

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(226, 232, 240));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        block.add(label);
        block.add(Box.createRigidArea(new Dimension(0, 4)));
        block.add(field);

        return block;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(370, 38));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return field;
    }

    private JPasswordField createStyledPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setMaximumSize(new Dimension(370, 38));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return field;
    }
}