package dao;

import java.sql.*;
import db.DBConnection;

public class StudentDAO {

    // ================= LOGIN =================
    public boolean login(String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT * FROM students WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, email.trim());
            ps.setString(2, password.trim());
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= REGISTER =================
    public void register(String name, String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO students(name, email, password) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= GET STUDENT ID BY EMAIL =================
    public int getStudentId(String email) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT id FROM students WHERE email=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    // ================= GET STUDENT NAME =================
    public String getStudentName(String email) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT name FROM students WHERE email=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("name");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Student";
    }

    // ================= GET STUDENT PROFILE =================
    public ResultSet getStudentProfile(String email) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT * FROM students WHERE email=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, email);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= UPDATE PROFILE =================
    public void updateProfile(String email, String phone, String college, String degree, 
                             String branch, int passing_year, double cgpa, String skills, String address) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "UPDATE students SET phone=?, college=?, degree=?, branch=?, " +
                      "passing_year=?, cgpa=?, skills=?, address=? WHERE email=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, phone);
            ps.setString(2, college);
            ps.setString(3, degree);
            ps.setString(4, branch);
            ps.setInt(5, passing_year);
            ps.setDouble(6, cgpa);
            ps.setString(7, skills);
            ps.setString(8, address);
            ps.setString(9, email);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= UPLOAD RESUME =================
    public void uploadResume(String email, String resume) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "UPDATE students SET resume=? WHERE email=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, resume);
            ps.setString(2, email);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= GET STUDENT SKILLS & CGPA =================
    public String getStudentSkills(String email) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT skills FROM students WHERE email=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("skills");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public double getStudentCGPA(String email) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT cgpa FROM students WHERE email=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("cgpa");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    // ================= CHECK IF PROFILE COMPLETE =================
    public boolean isProfileComplete(String email) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT skills, cgpa, resume FROM students WHERE email=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                String skills = rs.getString("skills");
                double cgpa = rs.getDouble("cgpa");
                String resume = rs.getString("resume");
                
                return (skills != null && !skills.isEmpty() && 
                       cgpa > 0 && 
                       resume != null && !resume.isEmpty());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= APPLY FOR JOB =================
    public boolean applyForJob(int jobId, int studentId) {
        try {
            Connection con = DBConnection.getConnection();
            
            // Check if already applied
            String checkQ = "SELECT * FROM applications WHERE job_id=? AND student_id=?";
            PreparedStatement checkPs = con.prepareStatement(checkQ);
            checkPs.setInt(1, jobId);
            checkPs.setInt(2, studentId);
            ResultSet rs = checkPs.executeQuery();
            
            if (rs.next()) {
                return false; // Already applied
            }
            
            // Insert application
            String q = "INSERT INTO applications(job_id, student_id, status) VALUES(?, ?, 'Applied')";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, jobId);
            ps.setInt(2, studentId);
            ps.executeUpdate();
            return true;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= GET MY APPLICATIONS =================
    public ResultSet getMyApplications(int studentId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT a.*, j.job_title, j.salary_package, j.location, c.company_name, " +
                      "a.status, a.applied_date " +
                      "FROM applications a " +
                      "JOIN jobs j ON a.job_id=j.id " +
                      "JOIN companies c ON j.company_id=c.id " +
                      "WHERE a.student_id=? ORDER BY a.applied_date DESC";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, studentId);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= GET STATISTICS =================
    public int getTotalApplications(int studentId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT COUNT(*) FROM applications WHERE student_id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getShortlistedCount(int studentId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT COUNT(*) FROM applications WHERE student_id=? AND status='Shortlisted'";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getSelectedCount(int studentId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT COUNT(*) FROM applications WHERE student_id=? AND status='Selected'";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ================= GET MATCHING JOBS =================
    public ResultSet getMatchingJobs(String skills, double cgpa) {
        try {
            Connection con = DBConnection.getConnection();
            
            if (skills == null || skills.isEmpty()) {
                // If no skills, return all jobs matching CGPA
                String q = "SELECT j.*, c.company_name FROM jobs j " +
                          "JOIN companies c ON j.company_id=c.id " +
                          "WHERE j.status='Active' AND j.min_cgpa <= ? " +
                          "ORDER BY j.posted_date DESC";
                PreparedStatement ps = con.prepareStatement(q);
                ps.setDouble(1, cgpa);
                return ps.executeQuery();
            }
            
            // Build dynamic query for skill matching
            String[] skillArray = skills.split(",");
            StringBuilder query = new StringBuilder(
                "SELECT j.*, c.company_name FROM jobs j " +
                "JOIN companies c ON j.company_id=c.id " +
                "WHERE j.status='Active' AND j.min_cgpa <= ? AND ("
            );
            
            for (int i = 0; i < skillArray.length; i++) {
                if (i > 0) query.append(" OR ");
                query.append("j.required_skills LIKE ?");
            }
            query.append(") ORDER BY j.posted_date DESC");
            
            PreparedStatement ps = con.prepareStatement(query.toString());
            ps.setDouble(1, cgpa);
            
            for (int i = 0; i < skillArray.length; i++) {
                ps.setString(i + 2, "%" + skillArray[i].trim() + "%");
            }
            
            return ps.executeQuery();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= GET ALL ACTIVE JOBS =================
    public ResultSet getAllActiveJobs() {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT j.*, c.company_name FROM jobs j " +
                      "JOIN companies c ON j.company_id=c.id " +
                      "WHERE j.status='Active' " +
                      "ORDER BY j.posted_date DESC";
            Statement stmt = con.createStatement();
            return stmt.executeQuery(q);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= GET NOTIFICATIONS FOR STUDENT =================
    public ResultSet getNotifications() {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT * FROM notifications " +
                      "WHERE target_type IN ('All', 'Students') " +
                      "ORDER BY created_at DESC LIMIT 10";
            Statement stmt = con.createStatement();
            return stmt.executeQuery(q);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

public boolean checkEligibility(int jobId, String studentSkills, double studentCGPA) {

    try {

        Connection con = DBConnection.getConnection();

        String q = "SELECT required_skills, min_cgpa FROM jobs WHERE id=?";

        PreparedStatement ps = con.prepareStatement(q);

        ps.setInt(1, jobId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            String requiredSkills = rs.getString("required_skills");

            double minCGPA = rs.getDouble("min_cgpa");

            // CGPA CHECK
            if (studentCGPA < minCGPA) {
                return false;
            }

            // SKILL CHECK
            if (requiredSkills != null && studentSkills != null) {

                String[] skills = requiredSkills.split(",");

                for (String s : skills) {

                    if (studentSkills.toLowerCase().contains(s.trim().toLowerCase())) {
                        return true;
                    }
                }
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}
}