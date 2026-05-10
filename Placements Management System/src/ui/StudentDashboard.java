package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import dao.StudentDAO;
import javax.swing.table.DefaultTableModel;
import java.io.File;

public class StudentDashboard extends JFrame {

    private String studentEmail;
    private String studentName;
    private int studentId;
    private StudentDAO dao;
    private JPanel mainContentArea;

    public StudentDashboard(String email) {
        this.studentEmail = email;
        this.dao = new StudentDAO();
        
        // Load student data
        this.studentId = dao.getStudentId(email);
        this.studentName = dao.getStudentName(email);

        setTitle("Student Dashboard - PlacementManager");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Check if profile is complete
        if (!dao.isProfileComplete(email)) {
            showProfileIncompleteWarning();
        }

        // Create UI
        add(createNavbar(), BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);

        // Main content area (dynamic)
        mainContentArea = new JPanel();
        mainContentArea.setLayout(new BorderLayout());
        mainContentArea.setBackground(new Color(245, 247, 250));
        
        showDashboardHome(); // Default view

        add(mainContentArea, BorderLayout.CENTER);

        setVisible(true);
    }

    // ================= NAVBAR =================
    private JPanel createNavbar() {
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(new Color(10, 25, 60));
        navbar.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        JLabel logo = new JLabel("📋 PlacementManager - Student Portal");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        rightPanel.setOpaque(false);

        JLabel profileIcon = new JLabel("👨‍🎓 " + studentName);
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
            "👤 My Profile",
            "💼 Browse Jobs",
            "🎯 Job Match",
            "📝 My Applications",
            "📊 Application History",
            "🔔 Notifications",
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
            } else if (text.contains("My Profile")) {
                showProfilePage();
            } else if (text.contains("Browse Jobs")) {
                showBrowseJobs();
            } else if (text.contains("Job Match")) {
                showJobMatching();
            } else if (text.contains("My Applications")) {
                showMyApplications();
            } else if (text.contains("History")) {
                showApplicationHistory();
            } else if (text.contains("Notifications")) {
                showNotifications();
            } else if (text.contains("Settings")) {
                showSettings();
            }
        });

        return btn;
    }

    // ================= DASHBOARD HOME =================
    private void showDashboardHome() {
        mainContentArea.removeAll();
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(245, 247, 250));

        // Welcome panel
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BorderLayout());
        welcomePanel.setBackground(new Color(245, 247, 250));
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 20, 40));
        welcomePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        JLabel welcome = new JLabel("Welcome back, " + studentName + "! 👋");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcome.setForeground(new Color(30, 30, 30));

        JLabel subtitle = new JLabel("Here's what's happening with your job search");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(Color.GRAY);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        textPanel.add(welcome);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(subtitle);

        welcomePanel.add(textPanel, BorderLayout.WEST);

        // Stats cards
        JPanel statsPanel = createDashboardCards();

        // Recent jobs
        JPanel jobsPanel = createRecentJobsPanel();

        content.add(welcomePanel);
        content.add(statsPanel);
        content.add(jobsPanel);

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

        int totalApplications = dao.getTotalApplications(studentId);
        int shortlisted = dao.getShortlistedCount(studentId);
        int selected = dao.getSelectedCount(studentId);
        
        // Count matching jobs
        String skills = dao.getStudentSkills(studentEmail);
        double cgpa = dao.getStudentCGPA(studentEmail);
        int matchingJobs = 0;
        try {
            ResultSet rs = dao.getMatchingJobs(skills, cgpa);
            while (rs != null && rs.next()) matchingJobs++;
        } catch (Exception e) {
            e.printStackTrace();
        }

        panel.add(createStatCard("💼", "Applied Jobs", String.valueOf(totalApplications), new Color(52, 152, 219)));
        panel.add(createStatCard("🎯", "Matching Jobs", String.valueOf(matchingJobs), new Color(155, 89, 182)));
        panel.add(createStatCard("📝", "Shortlisted", String.valueOf(shortlisted), new Color(241, 196, 15)));
        panel.add(createStatCard("✅", "Selected", String.valueOf(selected), new Color(46, 204, 113)));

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

        JLabel title = new JLabel("Recent Job Opportunities");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(30, 30, 30));

        header.add(title, BorderLayout.WEST);
        panel.add(header);

        try {
            ResultSet rs = dao.getAllActiveJobs();
            int count = 0;
            while (rs != null && rs.next() && count < 5) {
                JPanel jobCard = createJobCard(
                    rs.getInt("id"),
                    rs.getString("job_title"),
                    rs.getString("company_name"),
                    rs.getString("description"),
                    rs.getString("location"),
                    rs.getString("salary_package"),
                    rs.getDouble("min_cgpa")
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

    private JPanel createJobCard(int jobId, String title, String company, String desc, 
                                 String location, String salary, double minCgpa) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(20, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setOpaque(false);

        JLabel jobTitle = new JLabel(title);
        jobTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jobTitle.setForeground(new Color(30, 30, 30));

        JLabel companyLabel = new JLabel("🏢 " + company);
        companyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        companyLabel.setForeground(new Color(0, 102, 255));

        JLabel jobDesc = new JLabel("<html><div style='width:400px;'>" + 
            (desc != null && desc.length() > 100 ? desc.substring(0, 100) + "..." : desc) + 
            "</div></html>");
        jobDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        jobDesc.setForeground(Color.GRAY);

        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        infoPanel.setOpaque(false);

        JLabel loc = new JLabel("📍 " + location);
        loc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        loc.setForeground(Color.GRAY);

        JLabel sal = new JLabel("💰 " + salary);
        sal.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sal.setForeground(Color.GRAY);

        JLabel cgpa = new JLabel("📊 Min CGPA: " + minCgpa);
        cgpa.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cgpa.setForeground(Color.GRAY);

        infoPanel.add(loc);
        infoPanel.add(sal);
        infoPanel.add(cgpa);

        leftPanel.add(jobTitle);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(companyLabel);
        leftPanel.add(Box.createVerticalStrut(8));
        leftPanel.add(jobDesc);
        leftPanel.add(Box.createVerticalStrut(8));
        leftPanel.add(infoPanel);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setOpaque(false);

        JButton applyBtn = new JButton("Apply Now");
        applyBtn.setBackground(new Color(0, 102, 255));
        applyBtn.setForeground(Color.WHITE);
        applyBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        applyBtn.setFocusPainted(false);
        applyBtn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        applyBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        applyBtn.addActionListener(e -> applyForJob(jobId, title));

        rightPanel.add(applyBtn);

        card.add(leftPanel, BorderLayout.CENTER);
        card.add(rightPanel, BorderLayout.EAST);

        return card;
    }

    // ================= APPLY FOR JOB =================
    private void applyForJob(int jobId, String jobTitle) {

        // Confirmation popup
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Do you want to apply for this job?",
            "Job Application",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // Profile complete check
        if (!dao.isProfileComplete(studentEmail)) {

            JOptionPane.showMessageDialog(
                this,
                "Please complete your profile first!",
                "Profile Incomplete",
                JOptionPane.WARNING_MESSAGE
            );

            showProfilePage();
            return;
        }

        try {

            // Student data
            String studentSkills = dao.getStudentSkills(studentEmail);
            double studentCGPA = dao.getStudentCGPA(studentEmail);

            // Job eligibility check
            boolean eligible = dao.checkEligibility(
                jobId,
                studentSkills,
                studentCGPA
            );

            if (!eligible) {

                JOptionPane.showMessageDialog(
                    this,
                    "❌ You are not eligible for this job!",
                    "Not Eligible",
                    JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            // Apply
            boolean success = dao.applyForJob(jobId, studentId);

            if (success) {

                JOptionPane.showMessageDialog(
                    this,
                    "✅ You are eligible.\nApplication submitted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "You have already applied for this job!",
                    "Already Applied",
                    JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // ================= PROFILE PAGE =================
    private void showProfilePage() {
        mainContentArea.removeAll();
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel pageTitle = new JLabel("My Profile");
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        pageTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        content.add(pageTitle);
        content.add(Box.createVerticalStrut(30));

        // Profile Form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(10, 2, 20, 20));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));
        formPanel.setMaximumSize(new Dimension(800, 600));

        // Load existing data
        String phone = "", college = "", degree = "", branch = "", address = "", skills = "";
        int yearOfPassing = 0;
        double cgpa = 0.0;
        String resumePath = "";

        try {
            ResultSet rs = dao.getStudentProfile(studentEmail);
            if (rs != null && rs.next()) {
                phone = rs.getString("phone") != null ? rs.getString("phone") : "";
                college = rs.getString("college") != null ? rs.getString("college") : "";
                degree = rs.getString("degree") != null ? rs.getString("degree") : "";
                branch = rs.getString("branch") != null ? rs.getString("branch") : "";
                yearOfPassing = rs.getInt("passing_year");
                cgpa = rs.getDouble("cgpa");
                skills = rs.getString("skills") != null ? rs.getString("skills") : "";
                address = rs.getString("address") != null ? rs.getString("address") : "";
                resumePath = rs.getString("resume") != null ? rs.getString("resume") : "";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Form fields
        JLabel lblName = new JLabel("Name:");
        JTextField txtName = new JTextField(studentName);
        txtName.setEditable(false);
        txtName.setBackground(new Color(240, 240, 240));

        JLabel lblEmail = new JLabel("Email:");
        JTextField txtEmail = new JTextField(studentEmail);
        txtEmail.setEditable(false);
        txtEmail.setBackground(new Color(240, 240, 240));

        JLabel lblPhone = new JLabel("Phone:");
        JTextField txtPhone = new JTextField(phone);

        JLabel lblCollege = new JLabel("College:");
        JTextField txtCollege = new JTextField(college);

        JLabel lblDegree = new JLabel("Degree:");
        JTextField txtDegree = new JTextField(degree);

        JLabel lblBranch = new JLabel("Branch:");
        JTextField txtBranch = new JTextField(branch);

        JLabel lblYear = new JLabel("passing_year:");
        JTextField txtYear = new JTextField(String.valueOf(yearOfPassing));

        JLabel lblCGPA = new JLabel("CGPA:");
        JTextField txtCGPA = new JTextField(String.valueOf(cgpa));

        JLabel lblSkills = new JLabel("Skills (comma separated):");
        JTextField txtSkills = new JTextField(skills);

        JLabel lblAddress = new JLabel("Address:");
        JTextArea txtAddress = new JTextArea(address);
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        JScrollPane addressScroll = new JScrollPane(txtAddress);

        formPanel.add(lblName);
        formPanel.add(txtName);
        formPanel.add(lblEmail);
        formPanel.add(txtEmail);
        formPanel.add(lblPhone);
        formPanel.add(txtPhone);
        formPanel.add(lblCollege);
        formPanel.add(txtCollege);
        formPanel.add(lblDegree);
        formPanel.add(txtDegree);
        formPanel.add(lblBranch);
        formPanel.add(txtBranch);
        formPanel.add(lblYear);
        formPanel.add(txtYear);
        formPanel.add(lblCGPA);
        formPanel.add(txtCGPA);
        formPanel.add(lblSkills);
        formPanel.add(txtSkills);
        formPanel.add(lblAddress);
        formPanel.add(addressScroll);

        content.add(formPanel);
        content.add(Box.createVerticalStrut(20));

        // Resume Upload Section
        JPanel resumePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        resumePanel.setBackground(Color.WHITE);
        resumePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        resumePanel.setMaximumSize(new Dimension(800, 80));

        JLabel resumeLabel = new JLabel("Resume: ");
        resumeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel resumeStatus = new JLabel(resumePath.isEmpty() ? "Not uploaded" : "✅ " + new File(resumePath).getName());
        resumeStatus.setForeground(resumePath.isEmpty() ? Color.RED : new Color(46, 204, 113));

        JButton uploadBtn = new JButton("📁 Upload Resume");
        uploadBtn.setBackground(new Color(0, 123, 255));
        uploadBtn.setForeground(Color.WHITE);
        uploadBtn.setFocusPainted(false);
        uploadBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        uploadBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        final String[] finalResumePath = {resumePath};

        uploadBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select Resume (PDF)");
            int result = fileChooser.showOpenDialog(this);
            
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                finalResumePath[0] = selectedFile.getAbsolutePath();
                resumeStatus.setText("✅ " + selectedFile.getName());
                resumeStatus.setForeground(new Color(46, 204, 113));
                
                // Save to database
                dao.uploadResume(studentEmail, finalResumePath[0]);
                JOptionPane.showMessageDialog(this, "Resume uploaded successfully!");
            }
        });

        resumePanel.add(resumeLabel);
        resumePanel.add(resumeStatus);
        resumePanel.add(uploadBtn);

        content.add(resumePanel);
        content.add(Box.createVerticalStrut(20));

        // Save Button
        JButton saveBtn = new JButton("💾 Save Profile");
        saveBtn.setBackground(new Color(46, 204, 113));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        saveBtn.setFocusPainted(false);
        saveBtn.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));
        saveBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        saveBtn.setAlignmentX(Component.LEFT_ALIGNMENT);

        saveBtn.addActionListener(e -> {
            try {
                int year = Integer.parseInt(txtYear.getText());
                double cgpaVal = Double.parseDouble(txtCGPA.getText());
                
                dao.updateProfile(
                    studentEmail,
                    txtPhone.getText(),
                    txtCollege.getText(),
                    txtDegree.getText(),
                    txtBranch.getText(),
                    year,
                    cgpaVal,
                    txtSkills.getText(),
                    txtAddress.getText()
                );
                
                JOptionPane.showMessageDialog(this, 
                    "Profile updated successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                showDashboardHome();
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter valid numbers for Year and CGPA!", 
                    "Invalid Input", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        content.add(saveBtn);

        JScrollPane scroll = new JScrollPane(content);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setBorder(null);

        mainContentArea.add(scroll);
        mainContentArea.revalidate();
        mainContentArea.repaint();
    }

    // ================= BROWSE JOBS =================
    private void showBrowseJobs() {
        mainContentArea.removeAll();
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel pageTitle = new JLabel("Browse All Jobs");
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        pageTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        content.add(pageTitle);
        content.add(Box.createVerticalStrut(30));

        try {
            ResultSet rs = dao.getAllActiveJobs();
            while (rs != null && rs.next()) {
                JPanel jobCard = createJobCard(
                    rs.getInt("id"),
                    rs.getString("job_title"),
                    rs.getString("company_name"),
                    rs.getString("description"),
                    rs.getString("location"),
                    rs.getString("salary_package"),
                    rs.getDouble("min_cgpa")
                );
                content.add(jobCard);
                content.add(Box.createVerticalStrut(15));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane scroll = new JScrollPane(content);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setBorder(null);

        mainContentArea.add(scroll);
        mainContentArea.revalidate();
        mainContentArea.repaint();
    }

    // ================= JOB MATCHING =================
    private void showJobMatching() {
        mainContentArea.removeAll();
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel pageTitle = new JLabel("🎯 Jobs Matching Your Profile");
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        pageTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        content.add(pageTitle);
        content.add(Box.createVerticalStrut(10));

        // Show student skills and CGPA
        String skills = dao.getStudentSkills(studentEmail);
        double cgpa = dao.getStudentCGPA(studentEmail);

        JLabel profileInfo = new JLabel(
            "<html>Based on your profile:<br>" +
            "Skills: <b>" + (skills.isEmpty() ? "Not specified" : skills) + "</b><br>" +
            "CGPA: <b>" + (cgpa > 0 ? cgpa : "Not specified") + "</b></html>"
        );
        profileInfo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        profileInfo.setForeground(Color.GRAY);
        profileInfo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        content.add(profileInfo);
        content.add(Box.createVerticalStrut(30));

        if (skills.isEmpty() || cgpa == 0) {
            JLabel warning = new JLabel("⚠️ Please complete your profile to see matching jobs");
            warning.setFont(new Font("Segoe UI", Font.BOLD, 16));
            warning.setForeground(new Color(220, 53, 69));
            warning.setAlignmentX(Component.LEFT_ALIGNMENT);
            content.add(warning);
            
            JButton goToProfile = new JButton("Complete Profile");
            goToProfile.setBackground(new Color(0, 123, 255));
            goToProfile.setForeground(Color.WHITE);
            goToProfile.setFocusPainted(false);
            goToProfile.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            goToProfile.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            goToProfile.setAlignmentX(Component.LEFT_ALIGNMENT);
            goToProfile.addActionListener(e -> showProfilePage());
            
            content.add(Box.createVerticalStrut(15));
            content.add(goToProfile);
        } else {
            try {
                ResultSet rs = dao.getMatchingJobs(skills, cgpa);
                int count = 0;
                while (rs != null && rs.next()) {
                    JPanel jobCard = createJobCard(
                        rs.getInt("id"),
                        rs.getString("job_title"),
                        rs.getString("company_name"),
                        rs.getString("description"),
                        rs.getString("location"),
                        rs.getString("salary_package"),
                        rs.getDouble("min_cgpa")
                    );
                    content.add(jobCard);
                    content.add(Box.createVerticalStrut(15));
                    count++;
                }
                
                if (count == 0) {
                    JLabel noMatch = new JLabel("No matching jobs found at this time.");
                    noMatch.setFont(new Font("Segoe UI", Font.PLAIN, 16));
                    noMatch.setForeground(Color.GRAY);
                    noMatch.setAlignmentX(Component.LEFT_ALIGNMENT);
                    content.add(noMatch);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        JScrollPane scroll = new JScrollPane(content);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setBorder(null);

        mainContentArea.add(scroll);
        mainContentArea.revalidate();
        mainContentArea.repaint();
    }

    // ================= MY APPLICATIONS =================
    private void showMyApplications() {
        mainContentArea.removeAll();
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel pageTitle = new JLabel("📝 My Applications");
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        pageTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        content.add(pageTitle);
        content.add(Box.createVerticalStrut(30));

        // Create table
        String[] columns = {"Job Title", "Company_name", "Location", "Salary", "Status", "Applied Date"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try {
            ResultSet rs = dao.getMyApplications(studentId);
            while (rs != null && rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("job_title"),
                    rs.getString("company_name"),
                    rs.getString("location"),
                    rs.getString("salary_package"),
                    rs.getString("status"),
                    rs.getTimestamp("applied_date")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JTable table = new JTable(model);
        table.setRowHeight(40);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(10, 25, 60));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 500));

        content.add(tableScroll);

        JScrollPane scroll = new JScrollPane(content);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setBorder(null);

        mainContentArea.add(scroll);
        mainContentArea.revalidate();
        mainContentArea.repaint();
    }

    // ================= APPLICATION HISTORY =================
    private void showApplicationHistory() {
        showMyApplications(); // Same as My Applications for now
    }

    // ================= NOTIFICATIONS =================
    private void showNotifications() {
        mainContentArea.removeAll();
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel pageTitle = new JLabel("🔔 Notifications");
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        pageTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        content.add(pageTitle);
        content.add(Box.createVerticalStrut(30));

        try {
            ResultSet rs = dao.getNotifications();
            while (rs != null && rs.next()) {
                JPanel notifCard = new JPanel();
                notifCard.setLayout(new BoxLayout(notifCard, BoxLayout.Y_AXIS));
                notifCard.setBackground(Color.WHITE);
                notifCard.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                    BorderFactory.createEmptyBorder(20, 20, 20, 20)
                ));
                notifCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
                notifCard.setAlignmentX(Component.LEFT_ALIGNMENT);

                JLabel titleLabel = new JLabel(rs.getString("title"));
                titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
                titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

                JLabel messageLabel = new JLabel("<html>" + rs.getString("message") + "</html>");
                messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                messageLabel.setForeground(Color.GRAY);
                messageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

                JLabel dateLabel = new JLabel(rs.getTimestamp("created_at").toString());
                dateLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
                dateLabel.setForeground(Color.LIGHT_GRAY);
                dateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

                notifCard.add(titleLabel);
                notifCard.add(Box.createVerticalStrut(8));
                notifCard.add(messageLabel);
                notifCard.add(Box.createVerticalStrut(8));
                notifCard.add(dateLabel);

                content.add(notifCard);
                content.add(Box.createVerticalStrut(15));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane scroll = new JScrollPane(content);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setBorder(null);

        mainContentArea.add(scroll);
        mainContentArea.revalidate();
        mainContentArea.repaint();
    }

    // ================= SETTINGS =================
    private void showSettings() {
        mainContentArea.removeAll();
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel pageTitle = new JLabel("⚙️ Settings");
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        pageTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        content.add(pageTitle);
        content.add(Box.createVerticalStrut(30));

        JLabel comingSoon = new JLabel("Settings page coming soon!");
        comingSoon.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        comingSoon.setForeground(Color.GRAY);
        comingSoon.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        content.add(comingSoon);

        mainContentArea.add(content);
        mainContentArea.revalidate();
        mainContentArea.repaint();
    }

    // ================= PROFILE INCOMPLETE WARNING =================
    private void showProfileIncompleteWarning() {
        Timer timer = new javax.swing.Timer(1000, e -> {
            int response = JOptionPane.showConfirmDialog(this,
                "⚠️ Your profile is incomplete!\n\n" +
                "Please complete your profile to:\n" +
                "• Apply for jobs\n" +
                "• Get job recommendations\n" +
                "• Receive notifications\n\n" +
                "Complete profile now?",
                "Profile Incomplete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (response == JOptionPane.YES_OPTION) {
                showProfilePage();
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        System.setProperty("sun.java2d.uiScale", "1.0");
        SwingUtilities.invokeLater(() -> new StudentDashboard("test@student.com"));
    }
}