package ui;

import javax.swing.*;
import java.awt.*;
import dao.StudentDAO;
import dao.CompanyDAO;

public class LoginPage extends JDialog {

    private Dashboard parent;

    public LoginPage(Dashboard parent) {
        super(parent, "Login - PlacementManager", true);
        this.parent = parent;

        setSize(600, 700);
        setLocationRelativeTo(parent);
        setLayout(null);
        setResizable(false);

        // ================= BACKGROUND GRADIENT =================
        JPanel bgPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(10, 25, 60),
                    0, getHeight(), new Color(0, 102, 204)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bgPanel.setLayout(null);
        bgPanel.setBounds(0, 0, 600, 700);
        add(bgPanel);

        // ================= WHITE CARD (PERFECTLY CENTERED) =================
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        card.setLayout(null);
        card.setOpaque(false);
        card.setBounds(75, 50, 450, 560); // CENTERED: (600-450)/2 = 75
        bgPanel.add(card);

        // ================= LOGO ICON (LOCK ICON FOR LOGIN) =================
        JPanel logoPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw circular background
                g2.setColor(new Color(0, 123, 255));
                g2.fillOval(0, 0, 70, 70);
            }
        };
        logoPanel.setBounds(190, 25, 70, 70); // CENTERED: (450-70)/2 = 190
        logoPanel.setOpaque(false);
        logoPanel.setLayout(new BorderLayout());

        // Login Lock Icon
        JLabel logoIcon = new JLabel("\uD83D\uDD12", SwingConstants.CENTER); // 🔒 Unicode
        logoIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        logoIcon.setForeground(Color.WHITE);
        logoPanel.add(logoIcon);
        
        card.add(logoPanel);

        // ================= TITLE =================
        JLabel title = new JLabel("Welcome Back!", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(10, 25, 60));
        title.setBounds(95, 105, 260, 35);
        card.add(title);

        JLabel subtitle = new JLabel("Login to continue", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(135, 140, 180, 20);
        card.add(subtitle);

        // ================= USER TYPE SELECTION WITH DYNAMIC ICON =================
        JLabel typeLabel = new JLabel("Login As:");
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        typeLabel.setForeground(new Color(60, 60, 60));
        typeLabel.setBounds(60, 185, 100, 25);
        card.add(typeLabel);

        // User Type Panel with Dynamic Icon
        JPanel typePanel = new JPanel(new BorderLayout(10, 0));
        typePanel.setBounds(60, 210, 330, 40);
        typePanel.setBackground(Color.WHITE);
        typePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        // Dynamic Icon Label
        JLabel userTypeIcon = new JLabel("\uD83D\uDC68\u200D\uD83C\uDF93", SwingConstants.CENTER); // 👨‍🎓 Student (default)
        userTypeIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));

        String[] userTypes = {"Student", "Company"};
        JComboBox<String> typeBox = new JComboBox<>(userTypes);
        typeBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        typeBox.setBackground(Color.WHITE);
        typeBox.setBorder(null);
        typeBox.setFocusable(false);

        // Change Icon on Selection
        typeBox.addActionListener(e -> {
            String selected = typeBox.getSelectedItem().toString();
            if (selected.equals("Student")) {
                userTypeIcon.setText("\uD83D\uDC68\u200D\uD83C\uDF93"); // 👨‍🎓 Student
            } else {
                userTypeIcon.setText("\uD83C\uDFE2"); // 🏢 Company
            }
        });

        typePanel.add(userTypeIcon, BorderLayout.WEST);
        typePanel.add(typeBox, BorderLayout.CENTER);
        card.add(typePanel);

        // ================= EMAIL FIELD =================
        JLabel emailLabel = new JLabel("Email Address");
        emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        emailLabel.setForeground(new Color(60, 60, 60));
        emailLabel.setBounds(60, 265, 150, 25);
        card.add(emailLabel);

        // Email Panel with Icon
        JPanel emailPanel = new JPanel(new BorderLayout(10, 0));
        emailPanel.setBounds(60, 290, 330, 42);
        emailPanel.setBackground(Color.WHITE);
        emailPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        JLabel emailIcon = new JLabel("\u2709", SwingConstants.CENTER); // ✉ Email icon
        emailIcon.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
        emailIcon.setForeground(new Color(100, 100, 100));

        JTextField emailField = new JTextField();
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        emailField.setBorder(null);
        emailField.setForeground(Color.GRAY);
        emailField.setText("Enter your email");
        
        emailField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (emailField.getText().equals("Enter your email")) {
                    emailField.setText("");
                    emailField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (emailField.getText().isEmpty()) {
                    emailField.setForeground(Color.GRAY);
                    emailField.setText("Enter your email");
                }
            }
        });

        emailPanel.add(emailIcon, BorderLayout.WEST);
        emailPanel.add(emailField, BorderLayout.CENTER);
        card.add(emailPanel);

        // ================= PASSWORD FIELD =================
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        passLabel.setForeground(new Color(60, 60, 60));
        passLabel.setBounds(60, 345, 150, 25);
        card.add(passLabel);

        // Password Panel with Icon
        JPanel passPanel = new JPanel(new BorderLayout(10, 0));
        passPanel.setBounds(60, 370, 330, 42);
        passPanel.setBackground(Color.WHITE);
        passPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        JLabel passIcon = new JLabel("\uD83D\uDD11", SwingConstants.CENTER); // 🔑 Key icon
        passIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

        JPasswordField passField = new JPasswordField();
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        passField.setBorder(null);
        passField.setEchoChar('●');

        passPanel.add(passIcon, BorderLayout.WEST);
        passPanel.add(passField, BorderLayout.CENTER);
        card.add(passPanel);

        // ================= SHOW PASSWORD CHECKBOX =================
        JCheckBox showPass = new JCheckBox("Show Password");
        showPass.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        showPass.setForeground(Color.GRAY);
        showPass.setBounds(60, 420, 150, 20);
        showPass.setOpaque(false);
        showPass.setFocusPainted(false);
        showPass.addActionListener(e -> {
            if (showPass.isSelected()) {
                passField.setEchoChar((char) 0);
            } else {
                passField.setEchoChar('●');
            }
        });
        card.add(showPass);

        // ================= FORGOT PASSWORD LINK =================
        JLabel forgotPass = new JLabel("Forgot Password?");
        forgotPass.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        forgotPass.setForeground(new Color(0, 102, 255));
        forgotPass.setBounds(270, 420, 120, 20);
        forgotPass.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JOptionPane.showMessageDialog(LoginPage.this, 
                    "Please contact admin:\nadmin@placementmanager.com", 
                    "Forgot Password", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                forgotPass.setText("<html><u>Forgot Password?</u></html>");
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                forgotPass.setText("Forgot Password?");
            }
        });
        card.add(forgotPass);

        // ================= LOGIN BUTTON =================
        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setBackground(new Color(0, 102, 255));
        loginBtn.setBounds(60, 460, 330, 45);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        loginBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(new Color(0, 85, 212));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(new Color(0, 102, 255));
            }
        });
        card.add(loginBtn);

        // ================= REGISTER LINK =================
        JPanel registerPanel = new JPanel();
        registerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
        registerPanel.setOpaque(false);
        registerPanel.setBounds(95, 520, 260, 30);

        JLabel newUser = new JLabel("New user?");
        newUser.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        newUser.setForeground(Color.GRAY);

        JLabel registerLink = new JLabel("Register here");
        registerLink.setFont(new Font("Segoe UI", Font.BOLD, 14));
        registerLink.setForeground(new Color(0, 102, 255));
        registerLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        registerLink.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dispose();
                new RegisterForm(parent);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                registerLink.setText("<html><u>Register here</u></html>");
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                registerLink.setText("Register here");
            }
        });

        registerPanel.add(newUser);
        registerPanel.add(registerLink);
        card.add(registerPanel);

        // ================= LOGIN LOGIC =================
        loginBtn.addActionListener(e -> {
            String email = emailField.getText().trim();
            String password = new String(passField.getPassword()).trim();
            String userType = typeBox.getSelectedItem().toString();

            // Validation
            if (email.isEmpty() || email.equals("Enter your email")) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter your email!", 
                    "Email Required", 
                    JOptionPane.WARNING_MESSAGE);
                emailField.requestFocus();
                return;
            }

            if (password.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter your password!", 
                    "Password Required", 
                    JOptionPane.WARNING_MESSAGE);
                passField.requestFocus();
                return;
            }

            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter a valid email address!", 
                    "Invalid Email", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Login based on user type
            if (userType.equals("Student")) {
                StudentDAO dao = new StudentDAO();
                if (dao.login(email, password)) {
                    JOptionPane.showMessageDialog(this, 
                        "Welcome back, Student!", 
                        "Login Successful", 
                        JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    new StudentDashboard(email);
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Invalid email or password!\nPlease try again.", 
                        "Login Failed", 
                        JOptionPane.ERROR_MESSAGE);
                }
            } else {
                CompanyDAO dao = new CompanyDAO();
                if (dao.login(email, password)) {
                    JOptionPane.showMessageDialog(this, 
                        "Welcome back, Company!", 
                        "Login Successful", 
                        JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    new CompanyDashboard(email);
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Invalid email or password!\nPlease try again.", 
                        "Login Failed", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Enter key support
        passField.addActionListener(e -> loginBtn.doClick());

        setVisible(true);
    }

    public static void main(String[] args) {
        System.setProperty("sun.java2d.uiScale", "1.0");
        SwingUtilities.invokeLater(() -> {
            Dashboard d = new Dashboard();
            new LoginPage(d);
        });
    }
}