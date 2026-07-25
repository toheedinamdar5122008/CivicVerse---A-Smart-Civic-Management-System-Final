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
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class AdminDashboard extends JFrame {

    private int adminId;
    private String adminName;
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

    // Default Constructor Fallback
    public AdminDashboard() {
        this(1, "Admin");
    }

    // Main Constructor invoked by AdminLoginFrame
    public AdminDashboard(int adminId, String adminName) {
        this.adminId = adminId;
        this.adminName = adminName;

        setTitle("CivicVerse - Municipal Admin Portal (" + adminName + ")");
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

        JLabel subBrand = new JLabel("Admin Control Center");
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

        addNavButton("Dashboard Overview", "OVERVIEW");
        addNavButton("Complaints Management", "COMPLAINTS");
        addNavButton("Events Management", "EVENTS");
        addNavButton("Registered Citizens", "CITIZENS");
        addNavButton("Volunteers List", "VOLUNTEERS");
        addNavButton("Support Tickets", "SUPPORT");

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
        mainContentPanel.add(createOverviewPanel(), "OVERVIEW");
        mainContentPanel.add(createComplaintsPanel(), "COMPLAINTS");
        mainContentPanel.add(createEventsPanel(), "EVENTS");
        mainContentPanel.add(createCitizensPanel(), "CITIZENS");
        mainContentPanel.add(createVolunteersPanel(), "VOLUNTEERS");
        mainContentPanel.add(createSupportPanel(), "SUPPORT");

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
        btn.setMaximumSize(new Dimension(210, 38));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addActionListener(e -> cardLayout.show(mainContentPanel, cardName));

        sidebar.add(btn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 8)));
    }

    private void applyTheme() {
        Color bg = isDarkMode ? bgDark : bgLight;
        mainContentPanel.setBackground(bg);

        mainContentPanel.removeAll();
        mainContentPanel.add(createOverviewPanel(), "OVERVIEW");
        mainContentPanel.add(createComplaintsPanel(), "COMPLAINTS");
        mainContentPanel.add(createEventsPanel(), "EVENTS");
        mainContentPanel.add(createCitizensPanel(), "CITIZENS");
        mainContentPanel.add(createVolunteersPanel(), "VOLUNTEERS");
        mainContentPanel.add(createSupportPanel(), "SUPPORT");

        mainContentPanel.revalidate();
        mainContentPanel.repaint();
    }

    private JPanel createOverviewPanel() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(isDarkMode ? bgDark : bgLight);
        wrapper.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));

        JLabel title = new JLabel("Welcome Admin, " + adminName + "!");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(isDarkMode ? textDark : textLight);
        wrapper.add(title, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 2, 25, 25));
        grid.setOpaque(false);
        grid.setBorder(BorderFactory.createEmptyBorder(25, 0, 0, 0));

        int citizens = getCountFromDB("SELECT COUNT(*) FROM users WHERE LOWER(role) = 'citizen'");
        int complaints = getCountFromDB("SELECT COUNT(*) FROM complaints");
        int events = getCountFromDB("SELECT COUNT(*) FROM events");
        int volunteers = getCountFromDB("SELECT COUNT(*) FROM volunteers");

        grid.add(createModernCard("Total Citizens", String.valueOf(citizens), "Registered active users", new Color(37, 99, 235)));
        grid.add(createModernCard("Pending & Total Issues", String.valueOf(complaints), "Logged civic complaints", new Color(239, 68, 68)));
        grid.add(createModernCard("Active Events", String.valueOf(events), "Published civic drives", new Color(16, 185, 129)));
        grid.add(createModernCard("Civic Volunteers", String.valueOf(volunteers), "Approved community volunteers", new Color(217, 119, 6)));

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
        cLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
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

    private JPanel createComplaintsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(isDarkMode ? bgDark : bgLight);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("Civic Complaints Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(isDarkMode ? textDark : textLight);
        panel.add(title, BorderLayout.NORTH);

        String[] cols = {"ID", "User ID", "Title", "Category", "Description", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = createStyledTable(model);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        btnPanel.setOpaque(false);

        JButton loadBtn = createActionButton("Load Complaints", new Color(30, 41, 59));
        JButton resolveBtn = createActionButton("Mark as Resolved", new Color(16, 185, 129));

        loadBtn.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection con = DBConnection.getConnection()) {
                if (con == null) return;
                String sql = "SELECT * FROM complaints";
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    int cId = 0;
                    try { cId = rs.getInt("complaint_id"); } catch (Exception ex) { cId = rs.getInt("id"); }

                    model.addRow(new Object[]{
                        cId,
                        rs.getInt("user_id"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getString("description"),
                        rs.getString("status")
                    });
                }
            } catch (Exception ex) {
                System.err.println("Error loading complaints: " + ex.getMessage());
            }
        });

        resolveBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a complaint from table first.");
                return;
            }
            int complaintId = (int) table.getValueAt(row, 0);
            try (Connection con = DBConnection.getConnection()) {
                if (con == null) return;
                String sql = "UPDATE complaints SET status = 'Resolved' WHERE id = ? OR complaint_id = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, complaintId);
                pst.setInt(2, complaintId);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Complaint #" + complaintId + " marked as Resolved!");
                loadBtn.doClick();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        btnPanel.add(loadBtn);
        btnPanel.add(resolveBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        loadBtn.doClick();
        return panel;
    }

    private JPanel createEventsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(isDarkMode ? bgDark : bgLight);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("Civic Events Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(isDarkMode ? textDark : textLight);

        String[] cols = {"ID", "Event Name", "Date", "Location"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = createStyledTable(model);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(title, BorderLayout.NORTH);

        JPanel formCard = createBaseCard();
        formCard.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));

        JTextField nameF = new JTextField(12);
        JTextField dateF = new JTextField(10);
        JTextField locF = new JTextField(12);
        JButton addBtn = createActionButton("Publish Event", new Color(37, 99, 235));

        JLabel lbl1 = new JLabel("Title:");
        lbl1.setForeground(isDarkMode ? textDark : textLight);
        JLabel lbl2 = new JLabel("Date (YYYY-MM-DD):");
        lbl2.setForeground(isDarkMode ? textDark : textLight);
        JLabel lbl3 = new JLabel("Location:");
        lbl3.setForeground(isDarkMode ? textDark : textLight);

        formCard.add(lbl1);
        formCard.add(nameF);
        formCard.add(lbl2);
        formCard.add(dateF);
        formCard.add(lbl3);
        formCard.add(locF);
        formCard.add(addBtn);

        topPanel.add(formCard, BorderLayout.SOUTH);
        panel.add(topPanel, BorderLayout.NORTH);

        JButton loadBtn = createActionButton("Load Events", new Color(30, 41, 59));
        
        loadBtn.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection con = DBConnection.getConnection()) {
                if (con == null) return;
                String sql = "SELECT * FROM events";
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    int eId = 0;
                    try { eId = rs.getInt("id"); } 
                    catch (Exception ex) { 
                        try { eId = rs.getInt("event_id"); } 
                        catch (Exception ex2) { eId = 1; }
                    }

                    String eventTitle = "";
                    try { eventTitle = rs.getString("title"); } 
                    catch (Exception ex) {
                        try { eventTitle = rs.getString("event_name"); } 
                        catch (Exception ex2) {
                            try { eventTitle = rs.getString("name"); } 
                            catch (Exception ex3) {
                                try { eventTitle = rs.getString("description"); }
                                catch (Exception ex4) { eventTitle = "N/A"; }
                            }
                        }
                    }

                    String eventDate = "";
                    try { eventDate = rs.getString("event_date"); } 
                    catch (Exception ex) {
                        try { eventDate = rs.getString("date"); } 
                        catch (Exception ex2) { eventDate = "N/A"; }
                    }

                    String eventLoc = "";
                    try { eventLoc = rs.getString("location"); } 
                    catch (Exception ex) { eventLoc = "N/A"; }

                    model.addRow(new Object[]{ eId, eventTitle, eventDate, eventLoc });
                }
            } catch (Exception ex) {
                System.err.println("Error loading events: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        addBtn.addActionListener(e -> {
            String name = nameF.getText().trim();
            String date = dateF.getText().trim();
            String loc = locF.getText().trim();

            if (name.isEmpty() || date.isEmpty() || loc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all event fields.");
                return;
            }

            try (Connection con = DBConnection.getConnection()) {
                if (con == null) return;
                
                boolean inserted = false;
                
                String[] insertQueries = {
                    "INSERT INTO events (title, event_date, location) VALUES (?, ?, ?)",
                    "INSERT INTO events (event_name, event_date, location) VALUES (?, ?, ?)",
                    "INSERT INTO events (name, date, location) VALUES (?, ?, ?)",
                    "INSERT INTO events (title, date, location) VALUES (?, ?, ?)"
                };

                for (String sql : insertQueries) {
                    try {
                        PreparedStatement pst = con.prepareStatement(sql);
                        pst.setString(1, name);
                        pst.setString(2, date);
                        pst.setString(3, loc);
                        pst.executeUpdate();
                        inserted = true;
                        break;
                    } catch (Exception ex) {
                        // try next sql query string
                    }
                }

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "New Event Published Successfully!");
                    nameF.setText(""); 
                    dateF.setText(""); 
                    locF.setText("");
                    loadBtn.doClick();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to publish event. Check database table columns for 'events'.");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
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

    private JPanel createCitizensPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(isDarkMode ? bgDark : bgLight);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("Registered Citizens Directory");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(isDarkMode ? textDark : textLight);
        panel.add(title, BorderLayout.NORTH);

        String[] cols = {"User ID", "Full Name", "Email", "Role", "Reward Points"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = createStyledTable(model);

        JButton loadBtn = createActionButton("Refresh Citizens Data", new Color(30, 41, 59));
        loadBtn.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection con = DBConnection.getConnection()) {
                if (con == null) return;
                String sql = "SELECT * FROM users WHERE LOWER(role) = 'citizen'";
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    int idVal = 0;
                    try { idVal = rs.getInt("id"); } catch (Exception ex) { idVal = rs.getInt("user_id"); }
                    
                    model.addRow(new Object[]{
                        idVal,
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getInt("reward_points")
                    });
                }
            } catch (Exception ex) {
                System.err.println("Error loading citizens: " + ex.getMessage());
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

    private JPanel createVolunteersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(isDarkMode ? bgDark : bgLight);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("Approved Volunteers Roster");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(isDarkMode ? textDark : textLight);
        panel.add(title, BorderLayout.NORTH);

        String[] cols = {"Record ID", "User ID", "Skills / Expertise", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = createStyledTable(model);

        JButton loadBtn = createActionButton("Refresh Volunteers Data", new Color(30, 41, 59));
        loadBtn.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection con = DBConnection.getConnection()) {
                if (con == null) return;
                String sql = "SELECT * FROM volunteers";
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    int vId = 0;
                    try { vId = rs.getInt("id"); } catch (Exception ex) { vId = rs.getInt("volunteer_id"); }

                    model.addRow(new Object[]{
                        vId,
                        rs.getInt("user_id"),
                        rs.getString("skills"),
                        rs.getString("status")
                    });
                }
            } catch (Exception ex) {
                System.err.println("Error loading volunteers: " + ex.getMessage());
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

    private JPanel createSupportPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(isDarkMode ? bgDark : bgLight);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("Citizen Support Tickets");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(isDarkMode ? textDark : textLight);
        panel.add(title, BorderLayout.NORTH);

        String[] cols = {"Ticket ID", "Name", "Email", "Subject", "Message"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = createStyledTable(model);

        JButton loadBtn = createActionButton("Load Messages", new Color(30, 41, 59));
        loadBtn.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection con = DBConnection.getConnection()) {
                if (con == null) return;
                String sql = "SELECT * FROM contacts";
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    int cId = 0;
                    try { cId = rs.getInt("id"); } catch (Exception ex) { cId = rs.getInt("contact_id"); }

                    model.addRow(new Object[]{
                        cId,
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("subject"),
                        rs.getString("message")
                    });
                }
            } catch (Exception ex) {
                System.err.println("Error loading support tickets: " + ex.getMessage());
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

    private int getCountFromDB(String sql) {
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return 0;
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception ex) {
            System.err.println("Overview count query skipped: " + ex.getMessage());
        }
        return 0;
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
        btn.setPreferredSize(new Dimension(200, 40));
        return btn;
    }
}