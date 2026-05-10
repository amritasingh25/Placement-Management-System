package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import dao.CompanyDAO;
import javax.swing.table.DefaultTableModel;

public class CompanyDashboard extends JFrame {

    private String companyEmail;
    private String companyName;
    private int companyId;
    private CompanyDAO dao;
    private JPanel mainContentArea;

    public CompanyDashboard(String email) {
        this.companyEmail = email;
        this.dao = new CompanyDAO();
        
        this.companyId = dao.getCompanyId(email);
        this.companyName = dao.getCompanyName(email);

        setTitle("Company Dashboard - PlacementManager");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createNavbar(), BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);

        mainContentArea = new JPanel();
        mainContentArea.setLayout(new BorderLayout());
        mainContentArea.setBackground(new Color(245, 247, 250));
        
        showDashboardHome();

        add(mainContentArea, BorderLayout.CENTER);

        setVisible(true);
    }

    // ================= GET EMAIL METHOD (IMPORTANT - ADD THIS) =================
    public String getCompanyEmail() {
        return companyEmail;
    }

    // ================= NAVBAR =================
    private JPanel createNavbar() {
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(new Color(10, 25, 60));
        navbar.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        JLabel logo = new JLabel("📋 PlacementManager - Company Portal");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        rightPanel.setOpaque(false);

        JLabel profileIcon = new JLabel("🏢 " + companyName);
        profileIcon.setForeground(Color.WHITE);
        profileIcon.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBackground(new Color(220, 53, 69));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        logoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        logoutBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to logout?", 
                "Confirm Logout", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new Dashboard();
            }
        });

        rightPanel.add(profileIcon);
        rightPanel.add(logoutBtn);

        navbar.add(logo, BorderLayout.WEST);
        navbar.add(rightPanel, BorderLayout.EAST);

        return navbar;
    }

    // ================= SIDEBAR =================
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(30, 40, 60));
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        String[] menuItems = {
            "🏠 Dashboard",
            "🏢 Company Profile",
            "➕ Post New Job",
            "💼 My Job Posts",
            "📝 All Applications",
            "✅ Shortlisted",
            "📅 Scheduled Interviews",
            "⚙️ Settings"
        };

        for (String item : menuItems) {
            JButton btn = createSidebarButton(item);
            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(5));
        }

        return sidebar;
    }

    private JButton createSidebarButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(250, 45));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(30, 40, 60));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 20));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(0, 102, 255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(30, 40, 60));
            }
        });

        btn.addActionListener(e -> {
            if (text.contains("Dashboard")) {
                showDashboardHome();
            } else if (text.contains("Company Profile")) {
                showCompanyProfile();
            } else if (text.contains("Post New Job")) {
                showPostJobForm();
            } else if (text.contains("My Job Posts")) {
                showMyJobs();
            } else if (text.contains("All Applications")) {
                showAllApplications();
            } else if (text.contains("Shortlisted")) {
                showShortlisted();
            } else if (text.contains("Scheduled")) {
                showScheduledInterviews();
            } else if (text.contains("Settings")) {
                showSettings();
            }
        });

        return btn;
    }

    // ================= DASHBOARD HOME =================
    public void showDashboardHome() {  // ✅ Made PUBLIC
        mainContentArea.removeAll();
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(245, 247, 250));

        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BorderLayout());
        welcomePanel.setBackground(new Color(245, 247, 250));
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 20, 40));
        welcomePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        JLabel welcome = new JLabel("Welcome, " + companyName + "! 🏢");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcome.setForeground(new Color(30, 30, 30));

        JLabel subtitle = new JLabel("Manage your job postings and find the best talent");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(Color.GRAY);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        textPanel.add(welcome);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(subtitle);

        welcomePanel.add(textPanel, BorderLayout.WEST);

        JPanel statsPanel = createDashboardCards();
        JPanel recentJobsPanel = createRecentJobsPanel();

        content.add(welcomePanel);
        content.add(statsPanel);
        content.add(recentJobsPanel);

        JScrollPane scroll = new JScrollPane(content);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setBorder(null);

        mainContentArea.add(scroll);
        mainContentArea.revalidate();
        mainContentArea.repaint();
    }

    // ================= DASHBOARD CARDS =================
    private JPanel createDashboardCards() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 20, 0));
        panel.setBackground(new Color(245, 247, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 30, 40));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        int jobsPosted = dao.getTotalJobsPosted(companyId);
        int totalApplications = dao.getTotalApplications(companyId);
        int shortlisted = dao.getShortlistedCount(companyId);
        int selected = dao.getSelectedCount(companyId);

        panel.add(createStatCard("📝", "Jobs Posted", String.valueOf(jobsPosted), new Color(52, 152, 219)));
        panel.add(createStatCard("📋", "Applications", String.valueOf(totalApplications), new Color(46, 204, 113)));
        panel.add(createStatCard("✅", "Shortlisted", String.valueOf(shortlisted), new Color(241, 196, 15)));
        panel.add(createStatCard("🎯", "Selected", String.valueOf(selected), new Color(231, 76, 60)));

        return panel;
    }

    private JPanel createStatCard(String icon, String label, String value, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(15, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(25, 20, 25, 20)
        ));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        iconLabel.setOpaque(true);
        iconLabel.setBackground(color);
        iconLabel.setForeground(Color.WHITE);
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        iconLabel.setPreferredSize(new Dimension(70, 70));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLabel.setForeground(new Color(30, 30, 30));

        JLabel labelText = new JLabel(label);
        labelText.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        labelText.setForeground(Color.GRAY);

        textPanel.add(valueLabel);
        textPanel.add(labelText);

        card.add(iconLabel, BorderLayout.WEST);
        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }

    // ================= RECENT JOBS PANEL =================
    private JPanel createRecentJobsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(245, 247, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 40, 40, 40));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        header.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        JLabel title = new JLabel("Your Recent Job Postings");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(30, 30, 30));

        JButton postBtn = new JButton("+ Post New Job");
        postBtn.setBackground(new Color(0, 102, 255));
        postBtn.setForeground(Color.WHITE);
        postBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        postBtn.setFocusPainted(false);
        postBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        postBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        postBtn.addActionListener(e -> showPostJobForm());

        header.add(title, BorderLayout.WEST);
        header.add(postBtn, BorderLayout.EAST);
        panel.add(header);

        try {
            ResultSet rs = dao.getCompanyJobs(companyId);
            int count = 0;
            while (rs != null && rs.next() && count < 5) {
                JPanel jobCard = createJobCard(
                    rs.getInt("id"),
                    rs.getString("job_title"),
                    rs.getString("location") != null ? rs.getString("location") : "Not specified",
                    rs.getString("status"),
                    dao.getApplicationCount(rs.getInt("id"))
                );
                panel.add(jobCard);
                panel.add(Box.createVerticalStrut(15));
                count++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return panel;
    }

    private JPanel createJobCard(int jobId, String title, String location, String status, int applications) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(20, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setOpaque(false);

        JLabel jobTitle = new JLabel(title);
        jobTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jobTitle.setForeground(new Color(30, 30, 30));

        JLabel loc = new JLabel("📍 " + location);
        loc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loc.setForeground(Color.GRAY);

        JLabel appCount = new JLabel("📝 " + applications + " Applications");
        appCount.setFont(new Font("Segoe UI", Font.BOLD, 14));
        appCount.setForeground(new Color(0, 102, 255));

        JLabel statusLabel = new JLabel("Status: " + status);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        statusLabel.setForeground(status.equals("Active") ? new Color(46, 204, 113) : Color.GRAY);

        leftPanel.add(jobTitle);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(loc);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(appCount);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(statusLabel);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.X_AXIS));
        rightPanel.setOpaque(false);

        JButton viewBtn = new JButton("View");
        viewBtn.setBackground(new Color(0, 102, 255));
        viewBtn.setForeground(Color.WHITE);
        viewBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        viewBtn.setFocusPainted(false);
        viewBtn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        viewBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        viewBtn.addActionListener(e -> showJobApplications(jobId, title));

        rightPanel.add(viewBtn);
        rightPanel.add(Box.createHorizontalStrut(10));

        JButton editBtn = new JButton("Edit");
        editBtn.setBackground(new Color(241, 196, 15));
        editBtn.setForeground(Color.WHITE);
        editBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        editBtn.setFocusPainted(false);
        editBtn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        editBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        editBtn.addActionListener(e -> editJob(jobId));

        rightPanel.add(editBtn);
        rightPanel.add(Box.createHorizontalStrut(10));

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBackground(new Color(231, 76, 60));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        deleteBtn.setFocusPainted(false);
        deleteBtn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        deleteBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        deleteBtn.addActionListener(e -> deleteJob(jobId));

        rightPanel.add(deleteBtn);

        card.add(leftPanel, BorderLayout.CENTER);
        card.add(rightPanel, BorderLayout.EAST);

        return card;
    }

    // ================= POST JOB FORM =================
    private void showPostJobForm() {
        new PostJobForm(companyId, this);  // ✅ CORRECT
    }

    private void editJob(int jobId) {
        new PostJobForm(companyId, this, jobId, true);  // ✅ CORRECT
    }

    private void deleteJob(int jobId) {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this job?\nAll applications will be lost!",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            dao.deleteJob(jobId);
            JOptionPane.showMessageDialog(this, "Job deleted successfully!");
            showDashboardHome();
        }
    }

    // ================= COMPANY PROFILE =================
    private void showCompanyProfile() {
        JOptionPane.showMessageDialog(this, "Company Profile - Coming Soon!");
    }

    // ================= MY JOBS =================
    private void showMyJobs() {
        JOptionPane.showMessageDialog(this, "My Jobs - Coming Soon!");
    }

    // ================= JOB APPLICATIONS =================
    private void showJobApplications(int jobId, String jobTitle) {
        JOptionPane.showMessageDialog(this, "Applications for: " + jobTitle + "\n(Feature coming soon)");
    }

    // ================= SCHEDULE INTERVIEW =================
    private void scheduleInterview(int applicationId, String studentName) {
        JOptionPane.showMessageDialog(this, "Schedule Interview for: " + studentName + "\n(Feature coming soon)");
    }

    // ================= ALL APPLICATIONS =================
    private void showAllApplications() {
        JOptionPane.showMessageDialog(this, "All Applications - Coming Soon!");
    }

    // ================= SHORTLISTED =================
    private void showShortlisted() {
        JOptionPane.showMessageDialog(this, "Shortlisted Students - Coming Soon!");
    }

    // ================= SCHEDULED INTERVIEWS =================
    private void showScheduledInterviews() {
        JOptionPane.showMessageDialog(this, "Scheduled Interviews - Coming Soon!");
    }

    // ================= SETTINGS =================
    private void showSettings() {
        JOptionPane.showMessageDialog(this, "Settings - Coming Soon!");
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        System.setProperty("sun.java2d.uiScale", "1.0");
        SwingUtilities.invokeLater(() -> new CompanyDashboard("test@company.com"));
    }
}