/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package gui;

import java.awt.*;
import javax.swing.*;

public class SplashScreen extends JWindow {

    private JProgressBar progressBar;

    public SplashScreen() {
        setSize(500, 300);
        setLocationRelativeTo(null);

        JPanel content = new JPanel();
        content.setLayout(new BorderLayout());
        content.setBackground(new Color(15, 23, 42));
        content.setBorder(BorderFactory.createLineBorder(new Color(59, 130, 246), 2));

        JLabel title = new JLabel("CIVICVERSE", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Community Management System", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(148, 163, 184));

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);
        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(title);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        centerPanel.add(subtitle);
        centerPanel.add(Box.createVerticalGlue());

        progressBar = new JProgressBar();
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(16, 185, 129));
        progressBar.setBackground(new Color(30, 41, 59));
        progressBar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        progressBar.setPreferredSize(new Dimension(500, 20));

        content.add(centerPanel, BorderLayout.CENTER);
        content.add(progressBar, BorderLayout.SOUTH);

        setContentPane(content);
    }

    public void startLoading() {
        setVisible(true);
        try {
            for (int i = 0; i <= 100; i += 5) {
                Thread.sleep(50);
                progressBar.setValue(i);
                progressBar.setString("Loading... " + i + "%");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        dispose();
        new WelcomePage().setVisible(true);
    }
}
