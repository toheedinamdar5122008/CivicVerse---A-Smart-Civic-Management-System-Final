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

public class LoginFrame extends JFrame {

    private String currentMode; // "LOGIN" or "REGISTER"

    private JTextField nameField;
    private JTextField dobField;
    private JTextField emailField;
    private JPasswordField passwordField;

    private JLabel titleLabel;
    private JLabel subLabel;
    private JButton mainActionButton;
    private JButton switchModeButton;

    private JPanel formPanel;

    public LoginFrame() {
        this("LOGIN");
    }

    public LoginFrame(String initialMode) {
        this.currentMode = initialMode;

        setTitle("CivicVerse - Citizen Portal");
        setSize(480, 580);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(15, 23, 42));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));

        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setOpaque(false);

        titleLabel = new JLabel("Citizen Portal");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        subLabel = new JLabel("Welcome! Please enter your details");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subLabel.setForeground(new Color(148, 163, 184));
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        headerPanel.add(subLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setOpaque(false);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);

        updateUI();
    }

    private void updateUI() {
        formPanel.removeAll();

        boolean isRegister = "REGISTER".equalsIgnoreCase(currentMode);

        if (isRegister) {
            titleLabel.setText("Create an Account");
            subLabel.setText("Sign up as a Citizen to participate");
        } else {
            titleLabel.setText("Citizen Login");
            subLabel.setText("Access your CivicVerse account");
        }

        if (isRegister) {
            nameField = createStyledTextField();
            formPanel.add(createFieldBlock("Full Name:", nameField));
            formPanel.add(Box.createRigidArea(new Dimension(0, 15)));

            dobField = createStyledTextField();
            dobField.setToolTipText("YYYY-MM-DD");
            formPanel.add(createFieldBlock("Date of Birth (YYYY-MM-DD):", dobField));
            formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        }

        emailField = createStyledTextField();
        formPanel.add(createFieldBlock("Email Address:", emailField));
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        passwordField = createStyledPasswordField();
        formPanel.add(createFieldBlock("Password:", passwordField));
        formPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        mainActionButton = createButton(isRegister ? "Create Account" : "Login", 
                isRegister ? new Color(59, 130, 246) : new Color(16, 185, 129));
        formPanel.add(mainActionButton);

        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        switchModeButton = createButton(isRegister ? "Already have an account? Login" : "Don't have an account? Register", 
                new Color(30, 41, 59));
        formPanel.add(switchModeButton);

        switchModeButton.addActionListener(e -> {
            currentMode = isRegister ? "LOGIN" : "REGISTER";
            updateUI();
        });

        mainActionButton.addActionListener(e -> {
            if (isRegister) {
                performRegistration();
            } else {
                performLogin();
            }
        });

        formPanel.revalidate();
        formPanel.repaint();
    }

    private JPanel createFieldBlock(String labelText, JComponent field) {
        JPanel block = new JPanel();
        block.setLayout(new BoxLayout(block, BoxLayout.Y_AXIS));
        block.setOpaque(false);
        block.setAlignmentX(Component.CENTER_ALIGNMENT);
        block.setMaximumSize(new Dimension(380, 65));

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(226, 232, 240));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        block.add(label);
        block.add(Box.createRigidArea(new Dimension(0, 5)));
        block.add(field);

        return block;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(380, 38));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return field;
    }

    private JPasswordField createStyledPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setMaximumSize(new Dimension(380, 38));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return field;
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setMaximumSize(new Dimension(380, 42));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }

    private void performLogin() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Email and Password.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM users WHERE email = ? AND password = ? AND role = 'CITIZEN'";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, email);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                int userId = rs.getInt(1); // Column 1 is Primary Key
                String userName = "Citizen";
                try {
                    userName = rs.getString("full_name");
                    if (userName == null) userName = rs.getString("name");
                } catch (Exception ex) {
                    try { userName = rs.getString("name"); } catch (Exception e2) {}
                }

                JOptionPane.showMessageDialog(this, "Welcome " + userName + "!");
                this.dispose();

                new CitizenDashboard(userId, userName).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Email or Password for Citizen account.", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void performRegistration() {
        String name = nameField.getText().trim();
        String dob = dobField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (name.isEmpty() || dob.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO users (full_name, email, password, role) VALUES (?, ?, ?, 'CITIZEN')";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, email);
            pst.setString(3, password);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Account Created Successfully! Please Login.");
            currentMode = "LOGIN";
            updateUI();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Registration Failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}