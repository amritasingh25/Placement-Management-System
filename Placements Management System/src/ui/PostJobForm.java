package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import dao.CompanyDAO;
import db.DBConnection;

public class PostJobForm extends JDialog {

    private int companyId;
    private CompanyDashboard parent;
    private int jobId = -1;
    private boolean isEditMode = false;

    // Constructor for NEW JOB
    public PostJobForm(int companyId, CompanyDashboard parent) {
        this(companyId, parent, -1, false);
    }

    // Constructor for EDIT JOB
    public PostJobForm(int companyId, CompanyDashboard parent, int jobId, boolean isEditMode) {
        super(parent, isEditMode ? "Edit Job" : "Post New Job", true);
        this.companyId = companyId;
        this.parent = parent;
        this.jobId = jobId;
        this.isEditMode = isEditMode;

        setSize(700, 850);
        setLocationRelativeTo(parent);
        setLayout(null);

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBounds(0, 0, 700, 850);
        add(card);

        JLabel title = new JLabel(isEditMode ? "Edit Job Posting" : "Post a New Job", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setBounds(150, 20, 400, 40);
        card.add(title);

        // Load existing data if edit mode
        String jobTitle = "", jobRole = "", description = "", skills = "", eligibility = "";
        String salary = "", location = "", jobType = "Full-time", deadline = "";
        double minCgpa = 0.0;

        if (isEditMode && jobId > 0) {
            try {
                Connection con = DBConnection.getConnection();
                String q = "SELECT * FROM jobs WHERE id=?";
                PreparedStatement ps = con.prepareStatement(q);
                ps.setInt(1, jobId);
                ResultSet rs = ps.executeQuery();
                
                if (rs.next()) {
                    jobTitle = rs.getString("job_title") != null ? rs.getString("job_title") : "";
                    jobRole = rs.getString("job_role") != null ? rs.getString("job_role") : "";
                    description = rs.getString("description") != null ? rs.getString("description") : "";
                    skills = rs.getString("required_skills") != null ? rs.getString("required_skills") : "";
                    eligibility = rs.getString("eligibility_criteria") != null ? rs.getString("eligibility_criteria") : "";
                    minCgpa = rs.getDouble("min_cgpa");
                    salary = rs.getString("salary_package") != null ? rs.getString("salary_package") : "";
                    location = rs.getString("location") != null ? rs.getString("location") : "";
                    jobType = rs.getString("job_type") != null ? rs.getString("job_type") : "Full-time";
                    
                    Date deadlineDate = rs.getDate("application_deadline");
                    deadline = deadlineDate != null ? deadlineDate.toString() : "";
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // Job Title
        JLabel jobTitleLabel = new JLabel("Job Title:");
        jobTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        jobTitleLabel.setBounds(50, 80, 150, 25);
        card.add(jobTitleLabel);

        JTextField jobTitleField = new JTextField(jobTitle);
        jobTitleField.setBounds(50, 105, 600, 40);
        jobTitleField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        jobTitleField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        card.add(jobTitleField);

        // Job Role
        JLabel jobRoleLabel = new JLabel("Job Role:");
        jobRoleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        jobRoleLabel.setBounds(50, 155, 150, 25);
        card.add(jobRoleLabel);

        JTextField jobRoleField = new JTextField(jobRole);
        jobRoleField.setBounds(50, 180, 600, 40);
        jobRoleField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        jobRoleField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        card.add(jobRoleField);

        // Description
        JLabel descLabel = new JLabel("Job Description:");
        descLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        descLabel.setBounds(50, 230, 150, 25);
        card.add(descLabel);

        JTextArea descArea = new JTextArea(description);
        descArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        JScrollPane descScroll = new JScrollPane(descArea);
        descScroll.setBounds(50, 255, 600, 100);
        card.add(descScroll);

        // Required Skills
        JLabel skillsLabel = new JLabel("Required Skills:");
        skillsLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        skillsLabel.setBounds(50, 365, 150, 25);
        card.add(skillsLabel);

        JTextField skillsField = new JTextField(skills);
        skillsField.setBounds(50, 390, 600, 40);
        skillsField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        skillsField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        card.add(skillsField);

        // Eligibility Criteria
        JLabel eligibilityLabel = new JLabel("Eligibility Criteria:");
        eligibilityLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        eligibilityLabel.setBounds(50, 440, 150, 25);
        card.add(eligibilityLabel);

        JTextField eligibilityField = new JTextField(eligibility);
        eligibilityField.setBounds(50, 465, 600, 40);
        eligibilityField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        eligibilityField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        card.add(eligibilityField);

        // Min CGPA
        JLabel cgpaLabel = new JLabel("Minimum CGPA:");
        cgpaLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cgpaLabel.setBounds(50, 515, 150, 25);
        card.add(cgpaLabel);

        JTextField cgpaField = new JTextField(minCgpa > 0 ? String.valueOf(minCgpa) : "");
        cgpaField.setBounds(50, 540, 285, 40);
        cgpaField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        cgpaField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        card.add(cgpaField);

        // Salary Package
        JLabel salLabel = new JLabel("Salary Package:");
        salLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        salLabel.setBounds(365, 515, 150, 25);
        card.add(salLabel);

        JTextField salField = new JTextField(salary);
        salField.setBounds(365, 540, 285, 40);
        salField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        salField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        card.add(salField);

        // Location
        JLabel locLabel = new JLabel("Location:");
        locLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        locLabel.setBounds(50, 590, 150, 25);
        card.add(locLabel);

        JTextField locField = new JTextField(location);
        locField.setBounds(50, 615, 285, 40);
        locField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        locField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        card.add(locField);

        // Job Type
        JLabel typeLabel = new JLabel("Job Type:");
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        typeLabel.setBounds(365, 590, 150, 25);
        card.add(typeLabel);

        String[] types = {"Full-time", "Internship", "Part-time"};
        JComboBox<String> typeBox = new JComboBox<>(types);
        typeBox.setSelectedItem(jobType);
        typeBox.setBounds(365, 615, 285, 40);
        typeBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        card.add(typeBox);

        // Application Deadline
        JLabel deadlineLabel = new JLabel("Application Deadline (YYYY-MM-DD):");
        deadlineLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        deadlineLabel.setBounds(50, 665, 300, 25);
        card.add(deadlineLabel);

        JTextField deadlineField = new JTextField(deadline);
        deadlineField.setBounds(50, 690, 600, 40);
        deadlineField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        deadlineField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        card.add(deadlineField);

        // Post/Update Job Button
        JButton postBtn = new JButton(isEditMode ? "UPDATE JOB" : "POST JOB");
        postBtn.setBounds(200, 760, 300, 50);
        postBtn.setBackground(new Color(0, 102, 255));
        postBtn.setForeground(Color.WHITE);
        postBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        postBtn.setFocusPainted(false);
        postBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        postBtn.addActionListener(e -> {
            String jTitle = jobTitleField.getText().trim();
            String jRole = jobRoleField.getText().trim();
            String desc = descArea.getText().trim();
            String sk = skillsField.getText().trim();
            String eligCrit = eligibilityField.getText().trim();
            String cgpaText = cgpaField.getText().trim();
            String sal = salField.getText().trim();
            String loc = locField.getText().trim();
            String jType = typeBox.getSelectedItem().toString();
            String deadlineText = deadlineField.getText().trim();

            // Validation
            if (jTitle.isEmpty() || desc.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Please fill Job Title and Description!", 
                    "Validation Error", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                double cgpa = cgpaText.isEmpty() ? 0.0 : Double.parseDouble(cgpaText);
                Date deadlineDate = deadlineText.isEmpty() ? null : Date.valueOf(deadlineText);

                Connection con = DBConnection.getConnection();
                
                if (isEditMode && jobId > 0) {
                    // UPDATE JOB
                    String q = "UPDATE jobs SET job_title=?, job_role=?, description=?, " +
                              "required_skills=?, eligibility_criteria=?, min_cgpa=?, " +
                              "salary_package=?, location=?, job_type=?, application_deadline=? " +
                              "WHERE id=?";
                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setString(1, jTitle);
                    ps.setString(2, jRole);
                    ps.setString(3, desc);
                    ps.setString(4, sk);
                    ps.setString(5, eligCrit);
                    ps.setDouble(6, cgpa);
                    ps.setString(7, sal);
                    ps.setString(8, loc);
                    ps.setString(9, jType);
                    ps.setDate(10, deadlineDate);
                    ps.setInt(11, jobId);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(this, 
                        "Job Updated Successfully!", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                } else {
                    // INSERT NEW JOB
                    String q = "INSERT INTO jobs(company_id, job_title, job_role, description, " +
                              "required_skills, eligibility_criteria, min_cgpa, salary_package, " +
                              "location, job_type, application_deadline, status) " +
                              "VALUES(?,?,?,?,?,?,?,?,?,?,?,'Active')";
                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setInt(1, companyId);
                    ps.setString(2, jTitle);
                    ps.setString(3, jRole);
                    ps.setString(4, desc);
                    ps.setString(5, sk);
                    ps.setString(6, eligCrit);
                    ps.setDouble(7, cgpa);
                    ps.setString(8, sal);
                    ps.setString(9, loc);
                    ps.setString(10, jType);
                    ps.setDate(11, deadlineDate);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(this, 
                        "Job Posted Successfully!", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                }

                dispose();
                
                // Refresh parent dashboard
                if (parent != null) {
                    parent.dispose();
                    new CompanyDashboard(parent.getCompanyEmail());
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter a valid CGPA (e.g., 7.5)!", 
                    "Invalid Input", 
                    JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Invalid date format! Use: YYYY-MM-DD (e.g., 2024-12-31)", 
                    "Invalid Date", 
                    JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, 
                    "Error: " + ex.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        card.add(postBtn);

        setVisible(true);
    }
}