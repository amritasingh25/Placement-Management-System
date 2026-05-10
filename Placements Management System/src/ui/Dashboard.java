package ui;

import javax.swing.*;
import java.awt.*;
import javax.swing.Timer;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Placement Management System - Your Career, Our Priority");
        setExtendedState(JFrame.MAXIMIZED_BOTH);   //for Window full Screen
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= NAVBAR =================
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(new Color(10, 25, 60));  //blue color
        navbar.setBorder(BorderFactory.createEmptyBorder(5, 50, 5, 50));

        // LEFT: Logo Panel
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));          // Components is align in one line.
        logoPanel.setOpaque(false);

        ImageIcon logoIcon = new ImageIcon("images/logo.png");

        Image scaledLogo = logoIcon.getImage().getScaledInstance(
                190,
                80,
                Image.SCALE_SMOOTH
        );

        JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));   // resize the images

        logoPanel.add(logoLabel);

        JLabel brandName = new JLabel("<html>Placement <span style='color:#FF8C00;'>Management System</span></html>");
        brandName.setForeground(Color.WHITE);
        brandName.setFont(new Font("Segoe UI", Font.BOLD, 22));
        logoPanel.add(brandName);

        JLabel tagline = new JLabel("Your Career, Our Priority");
        tagline.setForeground(new Color(150, 170, 200));
        tagline.setFont(new Font("Segoe UI", Font.ITALIC, 15));
        logoPanel.add(tagline);

        // RIGHT: Menu Items
        JPanel menuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 25, 5));  //horizontal space and virtical gap of menus
        menuPanel.setOpaque(false);

        String[] menu = {"Home", "Students", "Companies", "Placements", "Resource", "About Us"};
        for (String m : menu) {
            JLabel item = new JLabel(m);
            item.setForeground(Color.WHITE);
            item.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            item.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            
            item.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    item.setForeground(new Color(255, 140, 0));
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    item.setForeground(Color.WHITE);
                }
                public void mouseClicked(java.awt.event.MouseEvent evt) {
                    handleMenuClick(m);
                }
            });
            
            menuPanel.add(item);
        }

        JButton registerBtn = new JButton("Register");
        registerBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        registerBtn.setFocusPainted(false);
        registerBtn.setBackground(new Color(0, 123, 255));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        registerBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerBtn.addActionListener(e -> new RegisterForm(this));
        
        registerBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                registerBtn.setBackground(new Color(0, 105, 217));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                registerBtn.setBackground(new Color(0, 123, 255));
            }
        });
        menuPanel.add(registerBtn);

        JButton loginBtn = new JButton(" Login");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginBtn.setFocusPainted(false);
        loginBtn.setBackground(Color.WHITE);
        loginBtn.setForeground(new Color(10, 25, 60));
        loginBtn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginBtn.addActionListener(e -> new LoginPage(this));
        
        loginBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(new Color(240, 240, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(Color.WHITE);
            }
        });
        menuPanel.add(loginBtn);

        navbar.add(logoPanel, BorderLayout.WEST);
        navbar.add(menuPanel, BorderLayout.EAST);
        add(navbar, BorderLayout.NORTH);

        // ================= HERO SECTION =================
        JPanel hero = new JPanel() {
            Image bg = new ImageIcon("images/bg.png").getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                if (bg != null) {
                    g2.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
                }

                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(0, 0, 0, 180),
                    getWidth(), getHeight(), new Color(10, 25, 60, 200)
                );
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        hero.setPreferredSize(new Dimension(100, 550));
        hero.setLayout(new BorderLayout());

        // Hero Content Panel (CENTERED)
        JPanel heroContent = new JPanel();
        heroContent.setOpaque(false);
        heroContent.setLayout(new BoxLayout(heroContent, BoxLayout.Y_AXIS));
        heroContent.setBorder(BorderFactory.createEmptyBorder(120, 0, 50, 0));

        JLabel title = new JLabel("Welcome to PlacementManager");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 52));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Connecting Students with Top Companies");
        subtitle.setForeground(new Color(200, 220, 255));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel desc = new JLabel("Find opportunities | Build your future | Get placed");
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        desc.setForeground(new Color(180, 200, 230));
        desc.setAlignmentX(Component.CENTER_ALIGNMENT);

        heroContent.add(title);
        heroContent.add(Box.createVerticalStrut(15));
        heroContent.add(subtitle);
        heroContent.add(Box.createVerticalStrut(10));
        heroContent.add(desc);
        heroContent.add(Box.createVerticalStrut(80));

        // Stats Panel (PERFECTLY CENTERED)
        JPanel statsContainer = new JPanel();
        statsContainer.setOpaque(false);
        statsContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));

        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 25, 0));
        statsPanel.setOpaque(false);
        statsPanel.setPreferredSize(new Dimension(1200, 110));

        statsPanel.add(createStatCard("images/user.png", "1250+", "Students Registered"));
        statsPanel.add(createStatCard("images/company.png", "200+", "Top Companies"));
        statsPanel.add(createStatCard("images/job.png", "850+", "Job Opportunities"));
        statsPanel.add(createStatCard("images/check.png", "620+", "Students Placed"));

        statsContainer.add(statsPanel);
        heroContent.add(statsContainer);

        hero.add(heroContent, BorderLayout.CENTER);

        // ================= FEATURES SECTION =================
        JPanel featuresSection = new JPanel();
        featuresSection.setBackground(Color.WHITE);
        featuresSection.setLayout(new BoxLayout(featuresSection, BoxLayout.Y_AXIS));

        JPanel featureTitlePanel = new JPanel();
        featureTitlePanel.setLayout(new BoxLayout(featureTitlePanel, BoxLayout.Y_AXIS));
        featureTitlePanel.setBackground(Color.WHITE);
        featureTitlePanel.setBorder(BorderFactory.createEmptyBorder(40, 0, 5, 0));
        featureTitlePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel featureTitle = new JLabel("Our Key Features");
        featureTitle.setFont(new Font("Segoe UI", Font.BOLD, 42));
        featureTitle.setForeground(new Color(30, 30, 30));
        featureTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JSeparator titleLine = new JSeparator();
        titleLine.setMaximumSize(new Dimension(100, 3));
        titleLine.setForeground(new Color(0, 123, 255));
        titleLine.setBackground(new Color(0, 123, 255));

        featureTitlePanel.add(featureTitle);
        featureTitlePanel.add(Box.createVerticalStrut(10));
        featureTitlePanel.add(titleLine);

        // Feature Grid Container (CENTERED)
        JPanel featureGridContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        featureGridContainer.setBackground(Color.WHITE);
        featureGridContainer.setBorder(BorderFactory.createEmptyBorder(30, 0, 50, 0));

        JPanel featureGrid = new JPanel(new GridLayout(2, 3, 40, 40));
        featureGrid.setBackground(Color.WHITE);
        featureGrid.setPreferredSize(new Dimension(1300, 380));

        featureGrid.add(createFeatureCard("images/job.png", "Latest Job Openings",
                "Access the most recent job opportunities from top companies"));

        featureGrid.add(createFeatureCard("images/user.png", "Easy Application",
                "Apply to multiple jobs with a single simple dashboard"));

        featureGrid.add(createFeatureCard("images/megaphone.png", "Placement Updates",
                "Stay updated with placement drives and announcements"));

        featureGrid.add(createFeatureCard("images/report.png", "Placement Reports",
                "Detailed placement records and analytics for students"));

        featureGrid.add(createFeatureCard("images/company.png", "Top Companies",
                "Connect with top recruiters and explore career opportunities"));

        featureGrid.add(createFeatureCard("images/user.png", "For Students",
                "Manage your profile and track your application progress"));

        featureGridContainer.add(featureGrid);

        featuresSection.add(featureTitlePanel);
        featuresSection.add(featureGridContainer);

        // ================= WHY CHOOSE US =================
        JPanel whySection = new JPanel();
        whySection.setLayout(new BoxLayout(whySection, BoxLayout.Y_AXIS));
        whySection.setBackground(new Color(248, 250, 252));

        JPanel whyTitlePanel = new JPanel();
        whyTitlePanel.setLayout(new BoxLayout(whyTitlePanel, BoxLayout.Y_AXIS));
        whyTitlePanel.setBackground(new Color(248, 250, 252));
        whyTitlePanel.setBorder(BorderFactory.createEmptyBorder(40, 0, 5, 0));
        whyTitlePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel whyTitle = new JLabel("Why Choose Us");
        whyTitle.setFont(new Font("Segoe UI", Font.BOLD, 42));
        whyTitle.setForeground(new Color(30, 30, 30));
        whyTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JSeparator whyLine = new JSeparator();
        whyLine.setMaximumSize(new Dimension(100, 3));
        whyLine.setForeground(new Color(0, 123, 255));
        whyLine.setBackground(new Color(0, 123, 255));

        whyTitlePanel.add(whyTitle);
        whyTitlePanel.add(Box.createVerticalStrut(10));
        whyTitlePanel.add(whyLine);

        // Why Grid Container (CENTERED)
        JPanel whyGridContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        whyGridContainer.setBackground(new Color(248, 250, 252));
        whyGridContainer.setBorder(BorderFactory.createEmptyBorder(30, 0, 50, 0));

        JPanel whyGrid = new JPanel(new GridLayout(2, 3, 50, 40));
        whyGrid.setBackground(new Color(248, 250, 252));
        whyGrid.setPreferredSize(new Dimension(1300, 360));

        whyGrid.add(createWhyCard("images/shield.png", "01", "You Can Trust",
                "We provide a reliable platform you can trust for your career growth", new Color(255, 87, 34)));

        whyGrid.add(createWhyCard("images/lock.png", "02", "Safety & Security",
                "Your data and privacy are protected with top-notch security measures", new Color(33, 150, 243)));

        whyGrid.add(createWhyCard("images/target.png", "03", "Smart Matching",
                "We match your skills and interests with the most relevant job opportunities", new Color(76, 175, 80)));

        whyGrid.add(createWhyCard("images/bell.png", "04", "Real-time Updates",
                "Get instant notifications on new jobs, applications and placement drives", new Color(156, 39, 176)));

        whyGrid.add(createWhyCard("images/company.png", "05", "Verified Companies",
                "Connect with verified and trusted companies across various industries", new Color(255, 152, 0)));

        whyGrid.add(createWhyCard("images/growth.png", "06", "Track Progress",
                "Track your applications, interviews and placement progress easily", new Color(3, 169, 244)));

        whyGridContainer.add(whyGrid);

        whySection.add(whyTitlePanel);
        whySection.add(whyGridContainer);

        // ================= FEEDBACK SECTION =================
        FeedbackForm feedbackForm = new FeedbackForm();

        // ================= FOOTER =================
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(10, 25, 60));
        footer.setBorder(BorderFactory.createEmptyBorder(40, 80, 20, 80));

        JPanel footerLeft = new JPanel();
        footerLeft.setLayout(new BoxLayout(footerLeft, BoxLayout.Y_AXIS));
        footerLeft.setOpaque(false);

        JLabel footerLogo = new JLabel("<html>Placement<span style='color:#FF8C00;'>Manager</span></html>");
        footerLogo.setForeground(Color.WHITE);
        footerLogo.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JLabel footerTag = new JLabel("Your Career, Our Priority");
        footerTag.setForeground(new Color(150, 170, 200));
        footerTag.setFont(new Font("Segoe UI", Font.ITALIC, 13));

        JLabel footerDesc = new JLabel("<html><div style='width:280px; color:#B0C4DE; line-height:1.5;'>" +
                "Connecting students with top companies and helping them build successful careers.</div></html>");
        footerDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel footerCopy = new JLabel("© 2024 PlacementManager. All rights reserved");
        footerCopy.setForeground(new Color(120, 140, 180));
        footerCopy.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        footerLeft.add(footerLogo);
        footerLeft.add(Box.createVerticalStrut(8));
        footerLeft.add(footerTag);
        footerLeft.add(Box.createVerticalStrut(15));
        footerLeft.add(footerDesc);
        footerLeft.add(Box.createVerticalStrut(20));
        footerLeft.add(footerCopy);

        JPanel footerCenter = new JPanel();
        footerCenter.setLayout(new BoxLayout(footerCenter, BoxLayout.Y_AXIS));
        footerCenter.setOpaque(false);

        JLabel linksTitle = new JLabel("Quick Links");
        linksTitle.setForeground(Color.WHITE);
        linksTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));

        footerCenter.add(linksTitle);
        footerCenter.add(Box.createVerticalStrut(15));

        String[] links = {"› Home", "› About Us", "› Companies", "› Placements", "› Resources", "› Contact Us"};
        for (String link : links) {
            JLabel linkLabel = new JLabel(link);
            linkLabel.setForeground(new Color(180, 200, 230));
            linkLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            linkLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            linkLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            
            linkLabel.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    linkLabel.setForeground(new Color(255, 140, 0));
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    linkLabel.setForeground(new Color(180, 200, 230));
                }
            });
            
            footerCenter.add(linkLabel);
        }

        JPanel footerRight = new JPanel();
        footerRight.setLayout(new BoxLayout(footerRight, BoxLayout.Y_AXIS));
        footerRight.setOpaque(false);

        JLabel contactTitle = new JLabel("Get in Touch");
        contactTitle.setForeground(Color.WHITE);
        contactTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));

        footerRight.add(contactTitle);
        footerRight.add(Box.createVerticalStrut(15));

        String[] contacts = {
            "📍 123, College Road, City, State - 400001",
            "✉ placementmanager@email.com",
            "📞 +91 9876543210"
        };

        for (String contact : contacts) {
            JLabel contactLabel = new JLabel(contact);
            contactLabel.setForeground(new Color(180, 200, 230));
            contactLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            contactLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            footerRight.add(contactLabel);
        }

        footerRight.add(Box.createVerticalStrut(15));

        JPanel social = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        social.setOpaque(false);
        
        String[] socialLabels = {"f", "in", "tw", "yt"};
        Color[] socialColors = {
            new Color(59, 89, 152),
            new Color(0, 119, 181),
            new Color(29, 161, 242),
            new Color(255, 0, 0)
        };

        for (int i = 0; i < socialLabels.length; i++) {
            JButton socialBtn = new JButton(socialLabels[i]);
            socialBtn.setPreferredSize(new Dimension(40, 40));
            socialBtn.setBackground(socialColors[i]);
            socialBtn.setForeground(Color.WHITE);
            socialBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
            socialBtn.setFocusPainted(false);
            socialBtn.setBorderPainted(false);
            socialBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            social.add(socialBtn);
        }

        footerRight.add(social);

        footer.add(footerLeft, BorderLayout.WEST);
        footer.add(footerCenter, BorderLayout.CENTER);
        footer.add(footerRight, BorderLayout.EAST);

        // ================= MAIN PANEL =================
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        mainPanel.add(hero);
        mainPanel.add(featuresSection);
        mainPanel.add(whySection);
        mainPanel.add(feedbackForm);
        mainPanel.add(footer);

        JScrollPane scroll = new JScrollPane(mainPanel);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);

        Timer timer = new Timer(3000, e -> new LoginPage(this));
        timer.setRepeats(false);
        timer.start();

        setVisible(true);
    }

    // ================= STAT CARD (SHARP ICONS) =================
    JPanel createStatCard(String iconPath, String number, String text) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(15, 0));
        card.setBackground(new Color(255, 255, 255, 50));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 255, 255, 100), 2, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // SHARP ICON - Using Unicode/Emoji instead of scaled image
        JLabel iconLabel = new JLabel();
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        iconLabel.setForeground(new Color(100, 180, 255));
        
        // Map icon path to emoji
        if (iconPath.contains("user")) {
            iconLabel.setText("👥");
        } else if (iconPath.contains("company")) {
            iconLabel.setText("🏢");
        } else if (iconPath.contains("job")) {
            iconLabel.setText("💼");
        } else if (iconPath.contains("check")) {
            iconLabel.setText("✅");
        }

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel numLabel = new JLabel(number);
        numLabel.setForeground(Color.WHITE);
        numLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));

        JLabel textLabel = new JLabel(text);
        textLabel.setForeground(new Color(220, 230, 250));
        textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        textPanel.add(numLabel);
        textPanel.add(textLabel);

        card.add(iconLabel, BorderLayout.WEST);
        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }

    // ================= FEATURE CARD =================
    JPanel createFeatureCard(String iconPath, String title, String desc) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(15, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1, true),
            BorderFactory.createEmptyBorder(25, 20, 25, 20)
        ));

        JPanel iconPanel = new JPanel();
        iconPanel.setLayout(new BorderLayout());
        iconPanel.setBackground(new Color(240, 248, 255));
        iconPanel.setPreferredSize(new Dimension(70, 70));

        // Use emoji for sharp icons
     // Use colored emoji icons
        JPanel iconPanel1 = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Different colors for different icons
                Color iconColor = new Color(52, 152, 219); // Blue default
                
                if (iconPath.contains("job")) {
                    iconColor = new Color(52, 152, 219); // Blue
                } else if (iconPath.contains("user")) {
                    iconColor = new Color(46, 204, 113); // Green
                } else if (iconPath.contains("megaphone")) {
                    iconColor = new Color(241, 196, 15); // Yellow
                } else if (iconPath.contains("report")) {
                    iconColor = new Color(155, 89, 182); // Purple
                } else if (iconPath.contains("company")) {
                    iconColor = new Color(231, 76, 60); // Red
                }
                
                g2.setColor(iconColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15); // ✅ getWidth/Height use kiya
            }
        };
        iconPanel1.setOpaque(false);
        iconPanel1.setMinimumSize(new Dimension(70, 70));      // ✅ Added
        iconPanel1.setPreferredSize(new Dimension(70, 70));
        iconPanel1.setMaximumSize(new Dimension(70, 70));      // ✅ Added
        iconPanel1.setLayout(new GridBagLayout());             // ✅ BorderLayout ki jagah GridBagLayout

        JLabel iconLabel = new JLabel();
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        iconLabel.setVerticalAlignment(SwingConstants.CENTER);  // ✅ Added vertical alignment
        iconLabel.setForeground(Color.WHITE);

        if (iconPath.contains("job")) {
            iconLabel.setText("💼");
        } else if (iconPath.contains("user")) {
            iconLabel.setText("👥");
        } else if (iconPath.contains("megaphone")) {
            iconLabel.setText("📢");
        } else if (iconPath.contains("report")) {
            iconLabel.setText("📊");
        } else if (iconPath.contains("company")) {
            iconLabel.setText("🏢");
        }

        iconPanel1.add(iconLabel); // ✅ GridBagLayout automatically centers
        
        
        
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(new Color(30, 30, 30));

        JLabel descLabel = new JLabel("<html><div style='width:250px; margin-top:5px;'>" + desc + "</div></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLabel.setForeground(new Color(100, 100, 100));

        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(8));
        textPanel.add(descLabel);

        card.add(iconPanel1, BorderLayout.WEST);
        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }

    // ================= WHY CARD =================
    JPanel createWhyCard(String iconPath, String number, String title, String desc, Color circleColor) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(15, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1, true),
            BorderFactory.createEmptyBorder(25, 20, 25, 20)
        ));

        JPanel iconPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(circleColor);
                g2.fillOval(0, 0, 60, 60);
            }
        };
        iconPanel.setPreferredSize(new Dimension(60, 60));
        iconPanel.setOpaque(false);
        iconPanel.setLayout(new BorderLayout());

        JLabel iconLabel = new JLabel();
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        iconLabel.setForeground(Color.WHITE);
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        if (iconPath.contains("shield")) {
            iconLabel.setText("🛡️");
        } else if (iconPath.contains("lock")) {
            iconLabel.setText("🔒");
        } else if (iconPath.contains("target")) {
            iconLabel.setText("🎯");
        } else if (iconPath.contains("bell")) {
            iconLabel.setText("🔔");
        } else if (iconPath.contains("company")) {
            iconLabel.setText("🏢");
        } else if (iconPath.contains("growth")) {
            iconLabel.setText("📈");
        }
        
        iconPanel.add(iconLabel, BorderLayout.CENTER);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel numLabel = new JLabel(number);
        numLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        numLabel.setForeground(new Color(0, 123, 255));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
        titleLabel.setForeground(new Color(30, 30, 30));

        JLabel descLabel = new JLabel("<html><div style='width:220px; margin-top:5px;'>" + desc + "</div></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descLabel.setForeground(new Color(100, 100, 100));

        textPanel.add(numLabel);
        textPanel.add(Box.createVerticalStrut(3));
        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(descLabel);

        card.add(iconPanel, BorderLayout.WEST);
        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }

    // ================= MENU HANDLERS =================
    private void handleMenuClick(String menu) {

        // ================= HOME =================
        if(menu.equals("Home")) {

            JScrollPane scroll = (JScrollPane) getContentPane().getComponent(1);
            scroll.getVerticalScrollBar().setValue(0);
        }

        // ================= STUDENTS =================
        else if(menu.equals("Students")) {

            String[] options = {"Login", "Register"};

            int choice = JOptionPane.showOptionDialog(
                    this,
                    "🎓 Continue as Student",
                    "Student Portal",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if(choice == 0) {

                new LoginPage(this);

            } else if(choice == 1) {

                new RegisterForm(this);
            }
        }

        // ================= COMPANIES =================
        else if(menu.equals("Companies")) {

            String[] options = {"Login", "Register"};

            int choice = JOptionPane.showOptionDialog(
                    this,
                    "🏢 Continue as Company",
                    "Company Portal",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if(choice == 0) {

                new LoginPage(this);

            } else if(choice == 1) {

                new RegisterForm(this);
            }
        }

        // ================= PLACEMENTS =================
        else if(menu.equals("Placements")) {

            JOptionPane.showMessageDialog(
                this,
                "📌 620+ students placed successfully!"
            );
        }

        // ================= RESOURCES =================
        else if(menu.equals("Resources")) {

            JOptionPane.showMessageDialog(
                this,
                "📚 Resume Tips\n📚 Interview Prep\n📚 Skill Development"
            );
        }

        // ================= ABOUT =================
        else if(menu.equals("About Us")) {

            JOptionPane.showMessageDialog(
                this,
                "💙 Placement Management System\nDeveloped using Java Swing + MySQL"
            );
        }
    }

    public static void main(String[] args) {
        System.setProperty("sun.java2d.uiScale", "1.0");
        SwingUtilities.invokeLater(() -> new Dashboard());
    }
}