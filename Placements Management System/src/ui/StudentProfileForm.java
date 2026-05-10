package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.io.File;
import db.DBConnection;

public class StudentProfileForm extends JDialog {

    private String studentEmail;
    private String resumePath = "";
    private JLabel resumeStatusLabel;

    public StudentProfileForm(String email) {
        this.studentEmail = email;

        setTitle("My Profile");
        setSize(650, 950);
        setLocationRelativeTo(null);
        setModal(true);
        setLayout(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setPreferredSize(new Dimension(630, 1000));

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBounds(0, 0, 650, 950);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane);

        JLabel title = new JLabel("My Profile", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setBounds(200, 20, 200, 40);
        mainPanel.add(title);

        // Load data from database
        String name = "", phone = "", college = "", degree = "", branch = "";
        String year = "", cgpa = "", skills = "", address = "";
        
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM students WHERE email=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, studentEmail);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                name = rs.getString("name") != null ? rs.getString("name") : "";
                phone = rs.getString("phone") != null ? rs.getString("phone") : "";
                college = rs.getString("college") != null ? rs.getString("college") : "";
                degree = rs.getString("degree") != null ? rs.getString("degree") : "";
                branch = rs.getString("branch") != null ? rs.getString("branch") : "";
                year = rs.getString("passing_year") != null ? rs.getString("passing_year") : "";
                cgpa = rs.getString("cgpa") != null ? rs.getString("cgpa") : "";
                skills = rs.getString("skills") != null ? rs.getString("skills") : "";
                address = rs.getString("address") != null ? rs.getString("address") : "";
                resumePath = rs.getString("resume") != null ? rs.getString("resume") : "";
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error loading data: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }

        int yPos = 80;

        // Name
        JLabel nameLabel = new JLabel("Full Name *");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setBounds(50, yPos, 200, 25);
        mainPanel.add(nameLabel);

        JTextField nameField = new JTextField(name);
        nameField.setBounds(50, yPos + 25, 500, 40);
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        nameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        mainPanel.add(nameField);
        yPos += 80;

        // Email
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        emailLabel.setBounds(50, yPos, 200, 25);
        mainPanel.add(emailLabel);

        JTextField emailField = new JTextField(studentEmail);
        emailField.setBounds(50, yPos + 25, 500, 40);
        emailField.setEditable(false);
        emailField.setBackground(new Color(240, 240, 240));
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        emailField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        mainPanel.add(emailField);
        yPos += 80;

        // Phone
        JLabel phoneLabel = new JLabel("Phone Number *");
        phoneLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        phoneLabel.setBounds(50, yPos, 200, 25);
        mainPanel.add(phoneLabel);

        JTextField phoneField = new JTextField(phone);
        phoneField.setBounds(50, yPos + 25, 500, 40);
        phoneField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        phoneField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        mainPanel.add(phoneField);
        yPos += 80;

        // College
        JLabel collegeLabel = new JLabel("College/University *");
        collegeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        collegeLabel.setBounds(50, yPos, 200, 25);
        mainPanel.add(collegeLabel);

        JTextField collegeField = new JTextField(college);
        collegeField.setBounds(50, yPos + 25, 500, 40);
        collegeField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        collegeField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        mainPanel.add(collegeField);
        yPos += 80;

        // Degree
        JLabel degreeLabel = new JLabel("Degree *");
        degreeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        degreeLabel.setBounds(50, yPos, 200, 25);
        mainPanel.add(degreeLabel);

        JTextField degreeField = new JTextField(degree);
        degreeField.setBounds(50, yPos + 25, 500, 40);
        degreeField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        degreeField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        mainPanel.add(degreeField);
        yPos += 80;

        // Branch
        JLabel branchLabel = new JLabel("Branch/Stream *");
        branchLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        branchLabel.setBounds(50, yPos, 200, 25);
        mainPanel.add(branchLabel);

        JTextField branchField = new JTextField(branch);
        branchField.setBounds(50, yPos + 25, 500, 40);
        branchField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        branchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        mainPanel.add(branchField);
        yPos += 80;

        // Year & CGPA
        JLabel yearLabel = new JLabel("Passing Year *");
        yearLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        yearLabel.setBounds(50, yPos, 200, 25);
        mainPanel.add(yearLabel);

        JTextField yearField = new JTextField(year);
        yearField.setBounds(50, yPos + 25, 240, 40);
        yearField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        yearField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        mainPanel.add(yearField);

        JLabel cgpaLabel = new JLabel("CGPA *");
        cgpaLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cgpaLabel.setBounds(310, yPos, 200, 25);
        mainPanel.add(cgpaLabel);

        JTextField cgpaField = new JTextField(cgpa);
        cgpaField.setBounds(310, yPos + 25, 240, 40);
        cgpaField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        cgpaField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        mainPanel.add(cgpaField);
        yPos += 80;

        // Skills
        JLabel skillsLabel = new JLabel("Skills *");
        skillsLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        skillsLabel.setBounds(50, yPos, 250, 25);
        mainPanel.add(skillsLabel);

        JTextArea skillsArea = new JTextArea(skills);
        skillsArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        skillsArea.setLineWrap(true);
        skillsArea.setWrapStyleWord(true);
        skillsArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        JScrollPane skillsScroll = new JScrollPane(skillsArea);
        skillsScroll.setBounds(50, yPos + 25, 500, 80);
        mainPanel.add(skillsScroll);
        yPos += 120;

        // Address
        JLabel addressLabel = new JLabel("Address");
        addressLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addressLabel.setBounds(50, yPos, 200, 25);
        mainPanel.add(addressLabel);

        JTextArea addressArea = new JTextArea(address);
        addressArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        addressArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        JScrollPane addressScroll = new JScrollPane(addressArea);
        addressScroll.setBounds(50, yPos + 25, 500, 80);
        mainPanel.add(addressScroll);
        yPos += 120;

        // Resume
        JLabel resumeLabel = new JLabel("Resume (PDF) *");
        resumeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        resumeLabel.setBounds(50, yPos, 250, 25);
        mainPanel.add(resumeLabel);

        resumeStatusLabel = new JLabel();
        if (resumePath != null && !resumePath.isEmpty() && new File(resumePath).exists()) {
            File f = new File(resumePath);
            resumeStatusLabel.setText("📄 " + f.getName());
            resumeStatusLabel.setForeground(new Color(0, 153, 0));
        } else {
            resumeStatusLabel.setText("No resume uploaded");
            resumeStatusLabel.setForeground(Color.GRAY);
            resumePath = "";
        }
        resumeStatusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        resumeStatusLabel.setBounds(50, yPos + 30, 350, 30);
        mainPanel.add(resumeStatusLabel);

        JButton uploadBtn = new JButton("UPLOAD");
        uploadBtn.setBounds(410, yPos + 30, 140, 35);
        uploadBtn.setBackground(new Color(40, 167, 69));
        uploadBtn.setForeground(Color.WHITE);
        uploadBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        uploadBtn.setFocusPainted(false);
        uploadBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        uploadBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select Resume (PDF)");
            fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("PDF Files", "pdf"));
            
            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                
                if (!selectedFile.getName().toLowerCase().endsWith(".pdf")) {
                    JOptionPane.showMessageDialog(this, 
                        "Please select PDF file only!", 
                        "Invalid File", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (resumePath != null && !resumePath.isEmpty()) {
                    File oldFile = new File(resumePath);
                    if (oldFile.exists()) {
                        oldFile.delete();
                    }
                }
                
                resumePath = selectedFile.getAbsolutePath();
                resumeStatusLabel.setText("📄 " + selectedFile.getName());
                resumeStatusLabel.setForeground(new Color(0, 153, 0));
                
                JOptionPane.showMessageDialog(this, 
                    "Resume selected! Click SAVE to save.", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
        mainPanel.add(uploadBtn);

        JButton deleteBtn = new JButton("DELETE");
        deleteBtn.setBounds(410, yPos + 70, 140, 35);
        deleteBtn.setBackground(new Color(220, 53, 69));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        deleteBtn.setFocusPainted(false);
        deleteBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        deleteBtn.addActionListener(e -> {
            if (resumePath == null || resumePath.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "No resume to delete!", 
                    "Info", 
                    JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Delete resume?", 
                "Confirm", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                File file = new File(resumePath);
                if (file.exists()) {
                    file.delete();
                }
                
                resumePath = "";
                resumeStatusLabel.setText("No resume uploaded");
                resumeStatusLabel.setForeground(Color.GRAY);
                
                JOptionPane.showMessageDialog(this, 
                    "Resume deleted!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
        mainPanel.add(deleteBtn);
        
        yPos += 130;

        // SAVE BUTTON
        JButton updateBtn = new JButton("SAVE PROFILE");
        updateBtn.setBounds(50, yPos, 500, 50);
        updateBtn.setBackground(new Color(0, 102, 255));
        updateBtn.setForeground(Color.WHITE);
        updateBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        updateBtn.setFocusPainted(false);
        updateBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        updateBtn.addActionListener(e -> {
            // Validation
            if (nameField.getText().trim().isEmpty() || 
                phoneField.getText().trim().isEmpty() ||
                collegeField.getText().trim().isEmpty() ||
                degreeField.getText().trim().isEmpty() ||
                branchField.getText().trim().isEmpty() ||
                yearField.getText().trim().isEmpty() ||
                cgpaField.getText().trim().isEmpty() ||
                skillsArea.getText().trim().isEmpty()) {
                
                JOptionPane.showMessageDialog(this,
                    "Please fill all required fields (*)",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                System.out.println("=== SAVING PROFILE ===");
                System.out.println("Email: " + studentEmail);
                
                Connection con = DBConnection.getConnection();
                System.out.println("✅ Database Connected");
                
                String updateQuery = "UPDATE students SET name=?, phone=?, college=?, degree=?, branch=?, passing_year=?, cgpa=?, skills=?, address=?, resume=? WHERE email=?";
                
                PreparedStatement ps = con.prepareStatement(updateQuery);
                ps.setString(1, nameField.getText().trim());
                ps.setString(2, phoneField.getText().trim());
                ps.setString(3, collegeField.getText().trim());
                ps.setString(4, degreeField.getText().trim());
                ps.setString(5, branchField.getText().trim());
                ps.setString(6, yearField.getText().trim());
                ps.setString(7, cgpaField.getText().trim());
                ps.setString(8, skillsArea.getText().trim());
                ps.setString(9, addressArea.getText().trim());
                ps.setString(10, resumePath);
                ps.setString(11, studentEmail);

                int rowsAffected = ps.executeUpdate();
                System.out.println("✅ Rows Updated: " + rowsAffected);
                
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Profile Saved Successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Failed to save!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
                
                con.close();

            } catch (Exception ex) {
                ex.printStackTrace();
                System.out.println("❌ ERROR: " + ex.getMessage());
                JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
        mainPanel.add(updateBtn);

        setVisible(true);
    }
}