/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package gui;

import java.awt.*;
import javax.swing.*;

public class WelcomePage extends JFrame {

    public WelcomePage() {
        setTitle("CivicVerse - Community Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        BackgroundPanel backgroundPanel = new BackgroundPanel();
        backgroundPanel.setLayout(new BorderLayout());

        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setOpaque(false);
        headerBar.setBorder(BorderFactory.createEmptyBorder(20, 40, 10, 40));

        JPanel brandPanel = new JPanel();
        brandPanel.setOpaque(false);
        brandPanel.setLayout(new BoxLayout(brandPanel, BoxLayout.Y_AXIS));

        JLabel brandLabel = new JLabel("CIVICVERSE");
        brandLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        brandLabel.setForeground(new Color(255, 215, 0));
        brandLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel taglineLabel = new JLabel("A Smart Civic Management System");
        taglineLabel.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 20));
        taglineLabel.setForeground(Color.WHITE);
        taglineLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        brandPanel.add(brandLabel);
        brandPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        brandPanel.add(taglineLabel);

        JButton adminLoginBtn = createTopRightButton("Admin Login");

        JPanel dummyPanel = new JPanel();
        dummyPanel.setOpaque(false);
        dummyPanel.setPreferredSize(new Dimension(140, 40));

        headerBar.add(dummyPanel, BorderLayout.WEST);
        headerBar.add(brandPanel, BorderLayout.CENTER);
        headerBar.add(adminLoginBtn, BorderLayout.EAST);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridBagLayout());
        centerPanel.setOpaque(false);

        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(15, 23, 42, 180));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2d.setColor(new Color(255, 255, 255, 50));
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
                g2d.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(45, 60, 45, 60));

        JLabel mainHeading = new JLabel("Building Better Communities");
        mainHeading.setFont(new Font("Segoe UI", Font.BOLD, 40));
        mainHeading.setForeground(Color.WHITE);
        mainHeading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subHeadingLine1 = new JLabel("Empowering citizens to report local civic issues and track resolutions.");
        subHeadingLine1.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subHeadingLine1.setForeground(new Color(241, 245, 249));
        subHeadingLine1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subHeadingLine2 = new JLabel("Participate in community events, volunteer, and earn rewards together.");
        subHeadingLine2.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subHeadingLine2.setForeground(new Color(241, 245, 249));
        subHeadingLine2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel buttonGroup = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonGroup.setOpaque(false);

        JButton signInBtn = createModernButton("Sign In", new Color(16, 185, 129));
        JButton createAccountBtn = createModernButton("Create an Account", new Color(59, 130, 246));

        buttonGroup.add(signInBtn);
        buttonGroup.add(createAccountBtn);

        card.add(mainHeading);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        card.add(subHeadingLine1);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(subHeadingLine2);
        card.add(Box.createRigidArea(new Dimension(0, 35)));
        card.add(buttonGroup);

        centerPanel.add(card);

        // Explicit routing to separate Login and Admin screens
        signInBtn.addActionListener(e -> new LoginFrame("LOGIN").setVisible(true));
        createAccountBtn.addActionListener(e -> new LoginFrame("REGISTER").setVisible(true));
        adminLoginBtn.addActionListener(e -> new AdminLoginFrame().setVisible(true));

        backgroundPanel.add(headerBar, BorderLayout.NORTH);
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);

        setContentPane(backgroundPanel);
    }

    private JButton createTopRightButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(239, 68, 68));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(140, 40));
        return btn;
    }

    private JButton createModernButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(200, 48));
        return btn;
    }

    private class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel() {
            try {
                java.net.URL imgURL = getClass().getResource("/images/civic_bg.png");
                if (imgURL != null) {
                    backgroundImage = new ImageIcon(imgURL).getImage();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                Graphics2D g2d = (Graphics2D) g.create();
                
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.85f));
                g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.50f));
                g2d.setColor(new Color(15, 23, 42));
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                g2d.dispose();
            } else {
                setBackground(new Color(15, 23, 42));
            }
        }
    }
}