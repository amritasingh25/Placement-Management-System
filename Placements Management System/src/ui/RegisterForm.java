package ui;

import javax.swing.*;
import java.awt.*;
import dao.StudentDAO;
import dao.CompanyDAO;

public class RegisterForm extends JDialog {

    private Dashboard parent;

    public RegisterForm(Dashboard parent) {
        super(parent, "Register - PlacementManager", true);
        this.parent = parent;

        setSize(550, 750);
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

                // Gradient Background
                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(10, 25, 60),
                    0, getHeight(), new Color(0, 102, 204)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bgPanel.setLayout(null);
        bgPanel.setBounds(0, 0, 550, 750);
        add(bgPanel);

        // ================= WHITE CARD (ROUNDED) =================
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Rounded white card
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        card.setLayout(null);
        card.setOpaque(false);
        card.setBounds(40, 30, 470, 690);
        bgPanel.add(card);

        // ================= LOGO & TITLE =================
        JLabel logoIcon = new JLabel("📝", SwingConstants.CENTER);
        logoIcon.setFont(new Font("Segoe UI", Font.BOLD, 48));
        logoIcon.setBounds(185, 25, 100, 60);
        card.add(logoIcon);

        JLabel title = new JLabel("Create Account", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(10, 25, 60));
        title.setBounds(100, 90, 270, 35);
        card.add(title);

        JLabel subtitle = new JLabel("Join us today!", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(150, 125, 170, 20);
        card.add(subtitle);

        // ================= USER TYPE SELECTION =================
        JLabel typeLabel = new JLabel("Register As:");
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        typeLabel.setForeground(new Color(60, 60, 60));
        typeLabel.setBounds(60, 165, 120, 25);
        card.add(typeLabel);

        String[] userTypes = {"👨‍🎓 Student", "🏢 Company"};
        JComboBox<String> typeBox = new JComboBox<>(userTypes);
        typeBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        typeBox.setBounds(60, 190, 350, 40);
        typeBox.setBackground(Color.WHITE);
        typeBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        card.add(typeBox);

        // ================= FULL NAME =================
        JLabel nameLabel = new JLabel("Full Name");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setForeground(new Color(60, 60, 60));
        nameLabel.setBounds(60, 245, 150, 25);
        card.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        nameField.setBounds(60, 270, 350, 42);
        nameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        
        // Placeholder
        nameField.setForeground(Color.GRAY);
        nameField.setText("Enter your full name");
        nameField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (nameField.getText().equals("Enter your full name")) {
                    nameField.setText("");
                    nameField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (nameField.getText().isEmpty()) {
                    nameField.setForeground(Color.GRAY);
                    nameField.setText("Enter your full name");
                }
            }
        });
        card.add(nameField);

        // ================= EMAIL =================
        JLabel emailLabel = new JLabel("Email Address");
        emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        emailLabel.setForeground(new Color(60, 60, 60));
        emailLabel.setBounds(60, 325, 150, 25);
        card.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        emailField.setBounds(60, 350, 350, 42);
        emailField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        
        // Placeholder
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
        card.add(emailField);

        // ================= PASSWORD =================
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        passLabel.setForeground(new Color(60, 60, 60));
        passLabel.setBounds(60, 405, 150, 25);
        card.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        passField.setBounds(60, 430, 350, 42);
        passField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        passField.setEchoChar('●');
        card.add(passField);

        // ================= CONFIRM PASSWORD =================
        JLabel confirmLabel = new JLabel("Confirm Password");
        confirmLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        confirmLabel.setForeground(new Color(60, 60, 60));
        confirmLabel.setBounds(60, 485, 150, 25);
        card.add(confirmLabel);

        JPasswordField confirmField = new JPasswordField();
        confirmField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        confirmField.setBounds(60, 510, 350, 42);
        confirmField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        confirmField.setEchoChar('●');
        card.add(confirmField);

        // Show Password Checkbox
        JCheckBox showPass = new JCheckBox("Show Passwords");
        showPass.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        showPass.setForeground(Color.GRAY);
        showPass.setBounds(60, 560, 150, 20);
        showPass.setOpaque(false);
        showPass.setFocusPainted(false);
        showPass.addActionListener(e -> {
            if (showPass.isSelected()) {
                passField.setEchoChar((char) 0);
                confirmField.setEchoChar((char) 0);
            } else {
                passField.setEchoChar('●');
                confirmField.setEchoChar('●');
            }
        });
        card.add(showPass);

        // ================= REGISTER BUTTON =================
        JButton registerBtn = new JButton("CREATE ACCOUNT");
        registerBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setBackground(new Color(0, 204, 102)); // Green
        registerBtn.setBounds(60, 590, 350, 45);
        registerBtn.setFocusPainted(false);
        registerBtn.setBorderPainted(false);
        registerBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        registerBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                registerBtn.setBackground(new Color(0, 180, 90));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                registerBtn.setBackground(new Color(0, 204, 102));
            }
        });
        card.add(registerBtn);

        // ================= LOGIN LINK =================
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
        loginPanel.setOpaque(false);
        loginPanel.setBounds(110, 645, 250, 30);

        JLabel haveAccount = new JLabel("Already have an account?");
        haveAccount.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        haveAccount.setForeground(Color.GRAY);

        JLabel loginLink = new JLabel("Login");
        loginLink.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginLink.setForeground(new Color(0, 102, 255));
        loginLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        loginLink.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dispose();
                new LoginPage(parent);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginLink.setText("<html><u>Login</u></html>");
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginLink.setText("Login");
            }
        });

        loginPanel.add(haveAccount);
        loginPanel.add(loginLink);
        card.add(loginPanel);

        // ================= REGISTER LOGIC =================
        registerBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String password = new String(passField.getPassword()).trim();
            String confirmPassword = new String(confirmField.getPassword()).trim();
            String userType = typeBox.getSelectedItem().toString();

            // ===== VALIDATIONS =====
            
            // 1. Name validation
            if (name.isEmpty() || name.equals("Enter your full name")) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter your full name!", 
                    "Name Required", 
                    JOptionPane.WARNING_MESSAGE);
                nameField.requestFocus();
                return;
            }

            if (name.length() < 3) {
                JOptionPane.showMessageDialog(this, 
                    "Name must be at least 3 characters!", 
                    "Invalid Name", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 2. Email validation
            if (email.isEmpty() || email.equals("Enter your email")) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter your email!", 
                    "Email Required", 
                    JOptionPane.WARNING_MESSAGE);
                emailField.requestFocus();
                return;
            }

            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter a valid email address!", 
                    "Invalid Email", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 3. Password validation
            if (password.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter a password!", 
                    "Password Required", 
                    JOptionPane.WARNING_MESSAGE);
                passField.requestFocus();
                return;
            }

            if (password.length() < 6) {
                JOptionPane.showMessageDialog(this, 
                    "Password must be at least 6 characters!", 
                    "Weak Password", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 4. Confirm password
            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, 
                    "Passwords do not match!", 
                    "Password Mismatch", 
                    JOptionPane.ERROR_MESSAGE);
                confirmField.requestFocus();
                return;
            }

            // ===== REGISTER USER =====
            if (userType.equals("👨‍🎓 Student")) {

                StudentDAO dao = new StudentDAO();
                dao.register(name, email, password);

                JOptionPane.showMessageDialog(this,
                    "Student Account Created Successfully!\nPlease login to continue.",
                    "Registration Successful",
                    JOptionPane.INFORMATION_MESSAGE);

                dispose();
                new LoginPage(parent);

            } else {

                CompanyDAO dao = new CompanyDAO();

                boolean success = dao.register(name, email, password, "Technology");

                if (success) {

                    JOptionPane.showMessageDialog(this,
                        "Company Account Created Successfully!\nPlease login to continue.",
                        "Registration Successful",
                        JOptionPane.INFORMATION_MESSAGE);

                    dispose();
                    new LoginPage(parent);

                } else {

                    JOptionPane.showMessageDialog(this,
                        "Company Registration Failed!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }


        });

        // Enter key press for register
        confirmField.addActionListener(e -> registerBtn.doClick());

        setVisible(true);
    }

    // ================= TESTING =================
    public static void main(String[] args) {
        System.setProperty("sun.java2d.uiScale", "1.0");
        SwingUtilities.invokeLater(() -> {
            Dashboard d = new Dashboard();
            new RegisterForm(d);
        });
    }
}