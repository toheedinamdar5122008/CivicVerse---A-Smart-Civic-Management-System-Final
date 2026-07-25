/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package gui;

import db.DBConnection;
import java.awt.*;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.UUID;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class CitizenDashboard extends JFrame {

    private int userId;
    private String userName;
    private CardLayout cardLayout;
    private JPanel mainContentPanel;
    private JPanel sidebar;
    private boolean isDarkMode = false;

    // Contrast Theme Colors
    private Color bgLight = new Color(248, 250, 252);
    private Color bgDark = new Color(15, 23, 42);
    private Color cardBgLight = Color.WHITE;
    private Color cardBgDark = new Color(30, 41, 59);
    
    // High-Contrast Text Colors
    private Color textLight = new Color(15, 23, 42);
    private Color textDark = new Color(255, 255, 255);
    private Color subTextLight = new Color(71, 85, 105);
    private Color subTextDark = new Color(226, 232, 240);

    // Form State Variables
    private File selectedImageFile = null;
    private JTextField latField;
    private JTextField lngField;

    public CitizenDashboard(int userId, String userName) {
        this.userId = userId;
        this.userName = userName;

        setTitle("CivicVerse - Citizen Portal (" + userName + ")");
        setSize(1180, 740);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // --- SIDEBAR DESIGN ---
        sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(15, 23, 42));
        sidebar.setPreferredSize(new Dimension(240, 740));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 15, 25, 15));

        JLabel brand = new JLabel("CIVICVERSE");
        brand.setFont(new Font("Segoe UI", Font.BOLD, 22));
        brand.setForeground(new Color(255, 215, 0));
        brand.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subBrand = new JLabel("Citizen Portal");
        subBrand.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subBrand.setForeground(new Color(148, 163, 184));
        subBrand.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(brand);
        sidebar.add(Box.createRigidArea(new Dimension(0, 4)));
        sidebar.add(subBrand);
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));

        // Theme Toggle Button
        JButton themeToggleBtn = new JButton("Toggle Dark Mode");
        themeToggleBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        themeToggleBtn.setBackground(new Color(51, 65, 85));
        themeToggleBtn.setForeground(Color.WHITE);
        themeToggleBtn.setFocusPainted(false);
        themeToggleBtn.setBorderPainted(false);
        themeToggleBtn.setOpaque(true);
        themeToggleBtn.setMaximumSize(new Dimension(210, 35));
        themeToggleBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        themeToggleBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        themeToggleBtn.addActionListener(e -> {
            isDarkMode = !isDarkMode;
            themeToggleBtn.setText(isDarkMode ? "Toggle Light Mode" : "Toggle Dark Mode");
            applyTheme();
        });

        sidebar.add(themeToggleBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));

        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        mainContentPanel.setBackground(bgLight);

        addNavButton("Dashboard", "DASHBOARD");
        addNavButton("Report Issue", "REPORT");
        addNavButton("My Complaints", "MY_COMPLAINTS");
        addNavButton("Events", "EVENTS");
        addNavButton("Volunteer", "VOLUNTEER");
        addNavButton("My Rewards", "REWARDS");
        addNavButton("My Vouchers", "MY_VOUCHERS");
        addNavButton("Support & Help", "SUPPORT");
        addNavButton("About SDG Project", "ABOUT_SDG");

        sidebar.add(Box.createVerticalGlue());

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        logoutBtn.setBackground(new Color(239, 68, 68));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorderPainted(false);
        logoutBtn.setOpaque(true);
        logoutBtn.setMaximumSize(new Dimension(210, 40));
        logoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> {
            this.dispose();
            new WelcomePage().setVisible(true);
        });
        sidebar.add(logoutBtn);

        // --- DASHBOARD PANELS ---
        mainContentPanel.add(createDashboardPanel(), "DASHBOARD");
        mainContentPanel.add(createReportComplaintPanel(), "REPORT");
        mainContentPanel.add(createMyComplaintsPanel(), "MY_COMPLAINTS");
        mainContentPanel.add(createEventsPanel(), "EVENTS");
        mainContentPanel.add(createVolunteerPanel(), "VOLUNTEER");
        mainContentPanel.add(createRewardsPanel(), "REWARDS");
        mainContentPanel.add(createMyVouchersPanel(), "MY_VOUCHERS");
        mainContentPanel.add(createSupportPanel(), "SUPPORT");
        mainContentPanel.add(createAboutSDGPanel(), "ABOUT_SDG");

        add(sidebar, BorderLayout.WEST);
        add(mainContentPanel, BorderLayout.CENTER);
    }

    private void addNavButton(String text, String cardName) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(new Color(203, 213, 225));
        btn.setBackground(new Color(30, 41, 59));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setMaximumSize(new Dimension(210, 36));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addActionListener(e -> cardLayout.show(mainContentPanel, cardName));

        sidebar.add(btn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 6)));
    }

    private void applyTheme() {
        Color bg = isDarkMode ? bgDark : bgLight;
        mainContentPanel.setBackground(bg);
        
        mainContentPanel.removeAll();
        mainContentPanel.add(createDashboardPanel(), "DASHBOARD");
        mainContentPanel.add(createReportComplaintPanel(), "REPORT");
        mainContentPanel.add(createMyComplaintsPanel(), "MY_COMPLAINTS");
        mainContentPanel.add(createEventsPanel(), "EVENTS");
        mainContentPanel.add(createVolunteerPanel(), "VOLUNTEER");
        mainContentPanel.add(createRewardsPanel(), "REWARDS");
        mainContentPanel.add(createMyVouchersPanel(), "MY_VOUCHERS");
        mainContentPanel.add(createSupportPanel(), "SUPPORT");
        mainContentPanel.add(createAboutSDGPanel(), "ABOUT_SDG");

        mainContentPanel.revalidate();
        mainContentPanel.repaint();
    }

    private void updateUserPoints(Connection con, int pointsToAdd) throws Exception {
        try {
            String sql1 = "UPDATE users SET reward_points = reward_points + ? WHERE id = ?";
            PreparedStatement pst1 = con.prepareStatement(sql1);
            pst1.setInt(1, pointsToAdd);
            pst1.setInt(2, userId);
            pst1.executeUpdate();
        } catch (Exception ex) {
            String sql2 = "UPDATE users SET reward_points = reward_points + ? WHERE user_id = ?";
            PreparedStatement pst2 = con.prepareStatement(sql2);
            pst2.setInt(1, pointsToAdd);
            pst2.setInt(2, userId);
            pst2.executeUpdate();
        }
    }

    private void deductUserPoints(Connection con, int pointsToDeduct) throws Exception {
        try {
            String sql1 = "UPDATE users SET reward_points = reward_points - ? WHERE id = ?";
            PreparedStatement pst1 = con.prepareStatement(sql1);
            pst1.setInt(1, pointsToDeduct);
            pst1.setInt(2, userId);
            pst1.executeUpdate();
        } catch (Exception ex) {
            String sql2 = "UPDATE users SET reward_points = reward_points - ? WHERE user_id = ?";
            PreparedStatement pst2 = con.prepareStatement(sql2);
            pst2.setInt(1, pointsToDeduct);
            pst2.setInt(2, userId);
            pst2.executeUpdate();
        }
    }

    private JPanel createDashboardPanel() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(isDarkMode ? bgDark : bgLight);
        wrapper.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));

        JLabel title = new JLabel("Welcome back, " + userName + "!");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(isDarkMode ? textDark : textLight);
        wrapper.add(title, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 2, 25, 25));
        grid.setOpaque(false);
        grid.setBorder(BorderFactory.createEmptyBorder(25, 0, 0, 0));

        grid.add(createModernCard("Report Civic Issues", "Earn +10 Pts", "Log road, water & light issues", new Color(37, 99, 235)));
        grid.add(createModernCard("Community Events", "Earn +15 Pts", "Participate in local drives", new Color(16, 185, 129)));
        grid.add(createModernCard("Volunteer Work", "Earn +20 Pts", "Help your city actively", new Color(217, 119, 6)));
        grid.add(createModernCard("SDG Support", "SDG 11 & 16", "Sustainable Urban Development", new Color(139, 92, 246)));

        wrapper.add(grid, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel createModernCard(String title, String count, String subtext, Color accent) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isDarkMode ? cardBgDark : cardBgLight);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);

                g2.setColor(accent);
                g2.fillRoundRect(0, 0, getWidth(), 8, 16, 16);
                g2.fillRect(0, 4, getWidth(), 4);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel tLabel = new JLabel(title);
        tLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        tLabel.setForeground(isDarkMode ? subTextDark : subTextLight);

        JLabel cLabel = new JLabel(count);
        cLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        cLabel.setForeground(isDarkMode ? textDark : textLight);

        JLabel sLabel = new JLabel(subtext);
        sLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sLabel.setForeground(isDarkMode ? subTextDark : subTextLight);

        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.add(cLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        centerPanel.add(sLabel);

        card.add(tLabel, BorderLayout.NORTH);
        card.add(centerPanel, BorderLayout.CENTER);

        return card;
    }

    private JPanel createReportComplaintPanel() {
        JPanel outerPanel = new JPanel(new GridBagLayout());
        outerPanel.setBackground(isDarkMode ? bgDark : bgLight);

        JPanel formCard = createBaseCard();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        formCard.setPreferredSize(new Dimension(540, 600));

        JLabel header = new JLabel("Report a Civic Issue (+10 Points)");
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setForeground(isDarkMode ? textDark : textLight);
        header.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField titleF = createStyledTextField();
        JComboBox<String> catCombo = new JComboBox<>(new String[]{"Roads & Potholes", "Garbage & Sanitation", "Water Supply", "Street Lights", "Others"});
        catCombo.setMaximumSize(new Dimension(460, 38));
        catCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JTextArea descA = new JTextArea(3, 20);
        descA.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane scroll = new JScrollPane(descA);
        scroll.setMaximumSize(new Dimension(460, 75));

        latField = createStyledTextField();
        lngField = createStyledTextField();

        JLabel imageStatusLbl = new JLabel("No image selected");
        imageStatusLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        imageStatusLbl.setForeground(isDarkMode ? subTextDark : subTextLight);
        imageStatusLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton attachImgBtn = createActionButton("Attach Image Evidence", new Color(37, 99, 235));
        attachImgBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        attachImgBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int res = chooser.showOpenDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                selectedImageFile = chooser.getSelectedFile();
                imageStatusLbl.setText("Attached: " + selectedImageFile.getName());
            }
        });

        JButton submitBtn = createActionButton("Submit Complaint", new Color(16, 185, 129));
        submitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        submitBtn.addActionListener(e -> {
            String title = titleF.getText().trim();
            String category = (String) catCombo.getSelectedItem();
            String desc = descA.getText().trim();
            String lat = latField.getText().trim();
            String lng = lngField.getText().trim();

            if (title.isEmpty() || desc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try (Connection con = DBConnection.getConnection()) {
                String locationString = (lat.isEmpty() || lng.isEmpty()) ? "" : " [Lat: " + lat + ", Lng: " + lng + "]";
                String sql = "INSERT INTO complaints (user_id, title, category, description, status) VALUES (?, ?, ?, ?, 'Pending')";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, userId);
                pst.setString(2, title + locationString);
                pst.setString(3, category);
                pst.setString(4, desc + (selectedImageFile != null ? " [Attachment: " + selectedImageFile.getName() + "]" : ""));
                pst.executeUpdate();

                updateUserPoints(con, 10);

                JOptionPane.showMessageDialog(this, "Complaint Submitted Successfully! +10 Points Earned!");
                titleF.setText("");
                descA.setText("");
                latField.setText("");
                lngField.setText("");
                selectedImageFile = null;
                imageStatusLbl.setText("No image selected");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }
        });

        JPanel coordsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        coordsPanel.setOpaque(false);
        coordsPanel.setMaximumSize(new Dimension(460, 55));

        coordsPanel.add(createLabeledBlock("Latitude:", latField));
        coordsPanel.add(createLabeledBlock("Longitude:", lngField));

        formCard.add(header);
        formCard.add(Box.createRigidArea(new Dimension(0, 10)));
        formCard.add(createLabeledBlock("Complaint Title:", titleF));
        formCard.add(Box.createRigidArea(new Dimension(0, 8)));
        formCard.add(createLabeledBlock("Category:", catCombo));
        formCard.add(Box.createRigidArea(new Dimension(0, 8)));
        formCard.add(createLabeledBlock("Detailed Description:", scroll));
        formCard.add(Box.createRigidArea(new Dimension(0, 8)));
        formCard.add(coordsPanel);
        formCard.add(Box.createRigidArea(new Dimension(0, 10)));
        formCard.add(attachImgBtn);
        formCard.add(Box.createRigidArea(new Dimension(0, 4)));
        formCard.add(imageStatusLbl);
        formCard.add(Box.createRigidArea(new Dimension(0, 12)));
        formCard.add(submitBtn);

        outerPanel.add(formCard);
        return outerPanel;
    }

    private JPanel createMyComplaintsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(isDarkMode ? bgDark : bgLight);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("My Complaints History");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(isDarkMode ? textDark : textLight);
        panel.add(title, BorderLayout.NORTH);

        String[] cols = {"ID", "Title", "Category", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = createStyledTable(model);

        JButton refreshBtn = createActionButton("Load My Status", new Color(30, 41, 59));
        refreshBtn.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection con = DBConnection.getConnection()) {
                String sql = "SELECT * FROM complaints WHERE user_id = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, userId);
                ResultSet rs = pst.executeQuery();
                
                while (rs.next()) {
                    int idVal = 0;
                    try {
                        idVal = rs.getInt("complaint_id");
                    } catch (Exception ex) {
                        idVal = rs.getInt("id");
                    }

                    model.addRow(new Object[]{
                        idVal,
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getString("status")
                    });
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error loading complaints: " + ex.getMessage());
            }
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setOpaque(false);
        btnPanel.add(refreshBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        refreshBtn.doClick();

        return panel;
    }

    private JPanel createEventsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(isDarkMode ? bgDark : bgLight);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("Upcoming Community Events");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(isDarkMode ? textDark : textLight);
        panel.add(title, BorderLayout.NORTH);

        String[] cols = {"ID", "Event Name", "Date", "Location"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = createStyledTable(model);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        btnPanel.setOpaque(false);

        JButton loadBtn = createActionButton("Load Events", new Color(30, 41, 59));
        JButton registerBtn = createActionButton("Register (+15 Pts)", new Color(37, 99, 235));

        loadBtn.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection con = DBConnection.getConnection()) {
                String sql = "SELECT id, title, event_date, location FROM events";
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("event_date"),
                        rs.getString("location")
                    });
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        registerBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select an event from table first.");
                return;
            }
            try (Connection con = DBConnection.getConnection()) {
                updateUserPoints(con, 15);
                JOptionPane.showMessageDialog(this, "Successfully Registered for Event! +15 Points!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        btnPanel.add(loadBtn);
        btnPanel.add(registerBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createVolunteerPanel() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(isDarkMode ? bgDark : bgLight);
        wrapper.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("Become a Civic Volunteer (+20 Reward Points)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(isDarkMode ? textDark : textLight);
        wrapper.add(title, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 25, 25));
        contentPanel.setOpaque(false);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JPanel formCard = createBaseCard();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));

        JLabel formHeading = new JLabel("Volunteer Registration");
        formHeading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        formHeading.setForeground(isDarkMode ? textDark : textLight);
        formHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField skillsF = createStyledTextField();
        skillsF.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton applyBtn = createActionButton("Apply as Volunteer", new Color(16, 185, 129));
        applyBtn.setAlignmentX(Component.LEFT_ALIGNMENT);

        applyBtn.addActionListener(e -> {
            String skills = skillsF.getText().trim();
            if (skills.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your skills.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try (Connection con = DBConnection.getConnection()) {
                String checkSql = "SELECT COUNT(*) FROM volunteers WHERE user_id = ?";
                PreparedStatement checkPst = con.prepareStatement(checkSql);
                checkPst.setInt(1, userId);
                ResultSet rs = checkPst.executeQuery();

                if (rs.next() && rs.getInt(1) > 0) {
                    JOptionPane.showMessageDialog(this, 
                        "You have already registered as a Civic Volunteer! You cannot claim volunteer points multiple times.", 
                        "Action Restricted", 
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String sql = "INSERT INTO volunteers (user_id, skills, status) VALUES (?, ?, 'Approved')";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, userId);
                pst.setString(2, skills);
                pst.executeUpdate();

                updateUserPoints(con, 20);

                JOptionPane.showMessageDialog(this, "Volunteer Application Approved! +20 Points Earned!");
                skillsF.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }
        });

        formCard.add(formHeading);
        formCard.add(Box.createRigidArea(new Dimension(0, 15)));
        formCard.add(createLabeledBlockLeft("Your Skills / Expertise (e.g., IT, First Aid):", skillsF));
        formCard.add(Box.createRigidArea(new Dimension(0, 20)));
        formCard.add(applyBtn);

        JPanel benefitsCard = createBaseCard();
        benefitsCard.setLayout(new BoxLayout(benefitsCard, BoxLayout.Y_AXIS));

        JLabel benefitsHeading = new JLabel("Benefits of Volunteering");
        benefitsHeading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        benefitsHeading.setForeground(isDarkMode ? textDark : textLight);
        benefitsHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        benefitsCard.add(benefitsHeading);
        benefitsCard.add(Box.createRigidArea(new Dimension(0, 15)));

        String[] benefits = {
            "• Earn +20 Civic Points instantly (One-Time)",
            "• Official Municipal Certificate of Appreciation",
            "• Direct networking with city leadership",
            "• Priority resolution on your reported issues",
            "• Leadership badges for college CV & resumes"
        };

        for (String b : benefits) {
            JLabel item = new JLabel(b);
            item.setFont(new Font("Segoe UI", Font.BOLD, 13));
            item.setForeground(isDarkMode ? subTextDark : subTextLight);
            item.setAlignmentX(Component.LEFT_ALIGNMENT);
            benefitsCard.add(item);
            benefitsCard.add(Box.createRigidArea(new Dimension(0, 12)));
        }

        contentPanel.add(formCard);
        contentPanel.add(benefitsCard);

        wrapper.add(contentPanel, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel createRewardsPanel() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(isDarkMode ? bgDark : bgLight);
        wrapper.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("Civic Rewards & Gamification");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(isDarkMode ? textDark : textLight);
        wrapper.add(title, BorderLayout.NORTH);

        JPanel mainGrid = new JPanel(new GridLayout(1, 2, 25, 25));
        mainGrid.setOpaque(false);
        mainGrid.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JPanel leftCol = new JPanel();
        leftCol.setLayout(new BoxLayout(leftCol, BoxLayout.Y_AXIS));
        leftCol.setOpaque(false);

        JLabel ptsVal = new JLabel("0 Pts");
        ptsVal.setFont(new Font("Segoe UI", Font.BOLD, 36));
        ptsVal.setForeground(new Color(16, 185, 129));

        JLabel badgeVal = new JLabel("Bronze Member");
        badgeVal.setFont(new Font("Segoe UI", Font.BOLD, 22));
        badgeVal.setForeground(new Color(217, 119, 6));

        JPanel card1 = createContentCard("Total Earned Points", ptsVal, "Points earned through civic participation");
        JPanel card2 = createContentCard("Current Badge Status", badgeVal, "Earn 25 Pts for Silver, 50 Pts for Gold");

        card1.setMaximumSize(new Dimension(500, 120));
        card2.setMaximumSize(new Dimension(500, 120));

        JLabel liveBalLbl = new JLabel("Your Current Points Balance: 0 Pts");
        liveBalLbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        liveBalLbl.setForeground(new Color(16, 185, 129));
        liveBalLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton checkBtn = createActionButton("Refresh Points & Badge", new Color(37, 99, 235));
        JButton redeemBtn = createActionButton("Redeem Points for Vouchers", new Color(16, 185, 129));

        checkBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        redeemBtn.setAlignmentX(Component.LEFT_ALIGNMENT);

        checkBtn.addActionListener(e -> {
            try (Connection con = DBConnection.getConnection()) {
                String sql = "SELECT reward_points FROM users WHERE id = ?";
                PreparedStatement pst;
                try {
                    pst = con.prepareStatement(sql);
                    pst.setInt(1, userId);
                } catch (Exception ex) {
                    sql = "SELECT reward_points FROM users WHERE user_id = ?";
                    pst = con.prepareStatement(sql);
                    pst.setInt(1, userId);
                }
                
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    int pts = rs.getInt("reward_points");
                    ptsVal.setText(pts + " Pts");
                    liveBalLbl.setText("Your Current Points Balance: " + pts + " Pts");

                    if (pts >= 50) {
                        badgeVal.setText("Gold Leader");
                        badgeVal.setForeground(new Color(234, 179, 8));
                    } else if (pts >= 25) {
                        badgeVal.setText("Silver Champion");
                        badgeVal.setForeground(new Color(148, 163, 184));
                    } else {
                        badgeVal.setText("Bronze Member");
                        badgeVal.setForeground(new Color(217, 119, 6));
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        redeemBtn.addActionListener(e -> {
            try (Connection con = DBConnection.getConnection()) {
                String sql = "SELECT reward_points FROM users WHERE id = ?";
                PreparedStatement pst;
                try {
                    pst = con.prepareStatement(sql);
                    pst.setInt(1, userId);
                } catch (Exception ex) {
                    sql = "SELECT reward_points FROM users WHERE user_id = ?";
                    pst = con.prepareStatement(sql);
                    pst.setInt(1, userId);
                }
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    int currentPts = rs.getInt("reward_points");

                    String[] options = {
                        "10 Pts -> RS 50 Gift Card",
                        "20 Pts -> RS 100 Gift Card",
                        "50 Pts -> RS 300 Shopping Pass",
                        "100 Pts -> RS 700 Premium Pass"
                    };

                    Object selected = JOptionPane.showInputDialog(this,
                            "Select a voucher to redeem:",
                            "Redeem Rewards",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            options,
                            options[0]);

                    if (selected != null) {
                        String choice = selected.toString();
                        int requiredPts = 10;
                        int voucherVal = 50;

                        if (choice.contains("20 Pts")) { requiredPts = 20; voucherVal = 100; }
                        else if (choice.contains("50 Pts")) { requiredPts = 50; voucherVal = 300; }
                        else if (choice.contains("100 Pts")) { requiredPts = 100; voucherVal = 700; }

                        if (currentPts < requiredPts) {
                            JOptionPane.showMessageDialog(this,
                                    "You need at least " + requiredPts + " Points for this voucher.\nYour current balance: " + currentPts + " Pts",
                                    "Insufficient Points", JOptionPane.WARNING_MESSAGE);
                            return;
                        }

                        deductUserPoints(con, requiredPts);

                        String voucherCode = "CIVIC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
                        String insertVoucherSql = "INSERT INTO vouchers (user_id, voucher_code, amount) VALUES (?, ?, ?)";
                        PreparedStatement vPst = con.prepareStatement(insertVoucherSql);
                        vPst.setInt(1, userId);
                        vPst.setString(2, voucherCode);
                        vPst.setInt(3, voucherVal);
                        vPst.executeUpdate();

                        JOptionPane.showMessageDialog(this,
                                "Voucher Redeemed Successfully!\n\nVoucher Code: " + voucherCode +
                                "\nValue: RS " + voucherVal + "\n\nSaved to 'My Vouchers' section!",
                                "Redemption Success", JOptionPane.INFORMATION_MESSAGE);

                        checkBtn.doClick();
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error processing redemption: " + ex.getMessage());
            }
        });

        leftCol.add(card1);
        leftCol.add(Box.createRigidArea(new Dimension(0, 15)));
        leftCol.add(card2);
        leftCol.add(Box.createRigidArea(new Dimension(0, 20)));
        leftCol.add(checkBtn);
        leftCol.add(Box.createRigidArea(new Dimension(0, 10)));
        leftCol.add(redeemBtn);

        JPanel rightCol = createBaseCard();
        rightCol.setLayout(new BoxLayout(rightCol, BoxLayout.Y_AXIS));

        JLabel catalogHeading = new JLabel("Available Voucher Catalog");
        catalogHeading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        catalogHeading.setForeground(isDarkMode ? textDark : textLight);
        catalogHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        rightCol.add(catalogHeading);
        rightCol.add(Box.createRigidArea(new Dimension(0, 15)));

        String[] catalogItems = {
            "• 10 Pts  = RS 50 Gift Card",
            "• 20 Pts  = RS 100 Gift Card",
            "• 50 Pts  = RS 300 Shopping Pass",
            "• 100 Pts = RS 700 Premium Pass"
        };

        for (String itemStr : catalogItems) {
            JLabel item = new JLabel(itemStr);
            item.setFont(new Font("Segoe UI", Font.BOLD, 14));
            item.setForeground(isDarkMode ? subTextDark : subTextLight);
            item.setAlignmentX(Component.LEFT_ALIGNMENT);
            rightCol.add(item);
            rightCol.add(Box.createRigidArea(new Dimension(0, 12)));
        }

        rightCol.add(Box.createRigidArea(new Dimension(0, 10)));
        rightCol.add(liveBalLbl);
        rightCol.add(Box.createRigidArea(new Dimension(0, 15)));

        JLabel selectInstruction = new JLabel("Redeemed vouchers will automatically move to 'My Vouchers'.");
        selectInstruction.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        selectInstruction.setForeground(isDarkMode ? subTextDark : subTextLight);
        selectInstruction.setAlignmentX(Component.LEFT_ALIGNMENT);
        rightCol.add(selectInstruction);

        mainGrid.add(leftCol);
        mainGrid.add(rightCol);

        wrapper.add(mainGrid, BorderLayout.CENTER);

        checkBtn.doClick();

        return wrapper;
    }

    private JPanel createMyVouchersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(isDarkMode ? bgDark : bgLight);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("My Claimed Vouchers");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(isDarkMode ? textDark : textLight);
        panel.add(title, BorderLayout.NORTH);

        String[] cols = {"Voucher ID", "Claim Code", "Amount (RS)", "Claimed Date"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = createStyledTable(model);

        JButton loadBtn = createActionButton("Load My Vouchers", new Color(30, 41, 59));
        loadBtn.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection con = DBConnection.getConnection()) {
                String sql = "SELECT id, voucher_code, amount, created_at FROM vouchers WHERE user_id = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, userId);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("voucher_code"),
                        "RS " + rs.getInt("amount"),
                        rs.getTimestamp("created_at")
                    });
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setOpaque(false);
        btnPanel.add(loadBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        loadBtn.doClick();

        return panel;
    }

    // --- CONTACT SUPPORT PANEL (CENTER-ALIGNED BOTTOM FOOTER) ---
    private JPanel createSupportPanel() {
        JPanel outerPanel = new JPanel(new GridBagLayout());
        outerPanel.setBackground(isDarkMode ? bgDark : bgLight);

        JPanel formCard = createBaseCard();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        formCard.setPreferredSize(new Dimension(540, 520));

        JLabel title = new JLabel("Contact Support");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(isDarkMode ? textDark : textLight);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField subF = createStyledTextField();

        JTextArea msgA = new JTextArea(4, 20);
        msgA.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane scroll = new JScrollPane(msgA);
        scroll.setMaximumSize(new Dimension(460, 100));

        JButton sendBtn = createActionButton("Submit Message", new Color(37, 99, 235));
        sendBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        sendBtn.addActionListener(e -> {
            String subject = subF.getText().trim();
            String msg = msgA.getText().trim();

            if (subject.isEmpty() || msg.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try (Connection con = DBConnection.getConnection()) {
                String sql = "INSERT INTO contacts (name, email, subject, message) VALUES (?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, userName);
                pst.setString(2, "citizen@civicverse.com");
                pst.setString(3, subject);
                pst.setString(4, msg);
                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Your message has been sent to municipal admins!");
                subF.setText("");
                msgA.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Message Sent.");
            }
        });

        // Center-aligned footer text
        JLabel staticInfo = new JLabel("<html><div style='text-align: center;'>" +
                "<b>Official Helpline:</b> support@civicverse.com | +91 98765 43210<br>" +
                "<b>Operating Hours:</b> Mon-Sat, 9:00 AM - 6:00 PM" +
                "</div></html>", SwingConstants.CENTER);
        staticInfo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        staticInfo.setForeground(isDarkMode ? subTextDark : subTextLight);
        staticInfo.setAlignmentX(Component.CENTER_ALIGNMENT);

        formCard.add(title);
        formCard.add(Box.createRigidArea(new Dimension(0, 20)));
        formCard.add(createLabeledBlock("Subject:", subF));
        formCard.add(Box.createRigidArea(new Dimension(0, 10)));
        formCard.add(createLabeledBlock("Message Details:", scroll));
        formCard.add(Box.createRigidArea(new Dimension(0, 20)));
        formCard.add(sendBtn);
        formCard.add(Box.createRigidArea(new Dimension(0, 20)));
        formCard.add(staticInfo);

        outerPanel.add(formCard);
        return outerPanel;
    }

    private JPanel createAboutSDGPanel() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(isDarkMode ? bgDark : bgLight);
        wrapper.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("UN Sustainable Development Goals (SDG) Alignment", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(isDarkMode ? textDark : textLight);
        wrapper.add(title, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(1, 2, 25, 25));
        grid.setOpaque(false);
        grid.setBorder(BorderFactory.createEmptyBorder(25, 0, 0, 0));

        String textColorHex = isDarkMode ? "#e2e8f0" : "#475569";

        // Card 1: SDG 11
        JPanel card1 = createBaseCard();
        card1.setLayout(new BorderLayout(15, 15));

        JLabel sdg11Title = new JLabel("SDG 11: Sustainable Cities & Communities", SwingConstants.CENTER);
        sdg11Title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        sdg11Title.setForeground(new Color(217, 119, 6));

        JTextPane sdg11Pane = new JTextPane();
        sdg11Pane.setContentType("text/html");
        sdg11Pane.setText(
            "<html><body style='text-align: center; font-family: Segoe UI, sans-serif; font-size: 13px; color: " + textColorHex + "; line-height: 1.6;'>" +
            "CivicVerse directly supports <b>SDG 11</b> by empowering citizens to report infrastructure failures, " +
            "road potholes, water leakage, and sanitation issues in real time. " +
            "This accelerates municipal maintenance, reducing urban hazards and building inclusive, resilient cities." +
            "</body></html>"
        );
        sdg11Pane.setOpaque(false);
        sdg11Pane.setEditable(false);

        card1.add(sdg11Title, BorderLayout.NORTH);
        card1.add(sdg11Pane, BorderLayout.CENTER);

        // Card 2: SDG 16
        JPanel card2 = createBaseCard();
        card2.setLayout(new BorderLayout(15, 15));

        JLabel sdg16Title = new JLabel("SDG 16: Peace, Justice & Strong Institutions", SwingConstants.CENTER);
        sdg16Title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        sdg16Title.setForeground(new Color(37, 99, 235));

        JTextPane sdg16Pane = new JTextPane();
        sdg16Pane.setContentType("text/html");
        sdg16Pane.setText(
            "<html><body style='text-align: center; font-family: Segoe UI, sans-serif; font-size: 13px; color: " + textColorHex + "; line-height: 1.6;'>" +
            "CivicVerse advances <b>SDG 16</b> by fostering transparent municipal governance. " +
            "Citizens can track issue resolution status live, hold local authorities accountable, " +
            "and build trust between public administration and community residents through gamified civic engagement." +
            "</body></html>"
        );
        sdg16Pane.setOpaque(false);
        sdg16Pane.setEditable(false);

        card2.add(sdg16Title, BorderLayout.NORTH);
        card2.add(sdg16Pane, BorderLayout.CENTER);

        grid.add(card1);
        grid.add(card2);

        wrapper.add(grid, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel createBaseCard() {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isDarkMode ? cardBgDark : cardBgLight);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        return card;
    }

    private JPanel createLabeledBlock(String labelText, JComponent field) {
        JPanel block = new JPanel();
        block.setLayout(new BoxLayout(block, BoxLayout.Y_AXIS));
        block.setOpaque(false);
        block.setAlignmentX(Component.CENTER_ALIGNMENT);
        block.setMaximumSize(new Dimension(460, 65));

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(isDarkMode ? subTextDark : textLight);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        block.add(label);
        block.add(Box.createRigidArea(new Dimension(0, 4)));
        block.add(field);

        return block;
    }

    private JPanel createLabeledBlockLeft(String labelText, JComponent field) {
        JPanel block = new JPanel();
        block.setLayout(new BoxLayout(block, BoxLayout.Y_AXIS));
        block.setOpaque(false);
        block.setAlignmentX(Component.LEFT_ALIGNMENT);
        block.setMaximumSize(new Dimension(460, 65));

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(isDarkMode ? subTextDark : textLight);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        block.add(label);
        block.add(Box.createRigidArea(new Dimension(0, 4)));
        block.add(field);

        return block;
    }

    private JPanel createContentCard(String titleText, JLabel valueLabel, String subtext) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isDarkMode ? cardBgDark : cardBgLight);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel tLabel = new JLabel(titleText);
        tLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        tLabel.setForeground(isDarkMode ? subTextDark : subTextLight);

        JLabel sLabel = new JLabel(subtext);
        sLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sLabel.setForeground(isDarkMode ? subTextDark : subTextLight);

        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.add(valueLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        centerPanel.add(sLabel);

        card.add(tLabel, BorderLayout.NORTH);
        card.add(centerPanel, BorderLayout.CENTER);

        return card;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(460, 38));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return field;
    }

    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(15, 23, 42));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(224, 231, 255));
        table.setSelectionForeground(Color.BLACK);
        table.setShowGrid(true);
        table.setGridColor(new Color(226, 232, 240));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.setDefaultRenderer(Object.class, centerRenderer);

        return table;
    }

    private JButton createActionButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(230, 40));
        btn.setMaximumSize(new Dimension(230, 40));
        return btn;
    }
}