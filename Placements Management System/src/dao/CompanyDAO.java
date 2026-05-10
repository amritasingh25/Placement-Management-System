package dao;

import java.sql.*;
import db.DBConnection;

public class CompanyDAO {

    // ================= LOGIN =================
    public boolean login(String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT * FROM companies WHERE email=? AND password=?";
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
    public boolean register(String name, String email, String password, String industry) {

        try {
            Connection con = DBConnection.getConnection();

            String q = "INSERT INTO companies(company_name, email, password, industry) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, industry);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ================= GET COMPANY ID =================
    public int getCompanyId(String email) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT id FROM companies WHERE email=?";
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

    // ================= GET COMPANY NAME =================
    public String getCompanyName(String email) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT company_name FROM companies WHERE email=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("company_name");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Company";
    }

    // ================= GET COMPANY PROFILE =================
    public ResultSet getCompanyProfile(String email) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT * FROM companies WHERE email=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, email);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= UPDATE COMPANY PROFILE =================
    public void updateProfile(String email, String website, String address, 
                             String contactPerson, String contactPhone, String description) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "UPDATE companies SET website=?, address=?, contact_person=?, " +
                      "contact_phone=?, description=? WHERE email=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, website);
            ps.setString(2, address);
            ps.setString(3, contactPerson);
            ps.setString(4, contactPhone);
            ps.setString(5, description);
            ps.setString(6, email);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= POST JOB =================
    public void postJob(int companyId, String jobTitle, String jobRole, String description,
                       String requiredSkills, String eligibility, double minCgpa, 
                       String salary, String location, String jobType, Date deadline) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO jobs(company_id, job_title, job_role, description, " +
                      "required_skills, eligibility_criteria, min_cgpa, salary_package, " +
                      "location, job_type, application_deadline, status) " +
                      "VALUES(?,?,?,?,?,?,?,?,?,?,?,'Active')";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, companyId);
            ps.setString(2, jobTitle);
            ps.setString(3, jobRole);
            ps.setString(4, description);
            ps.setString(5, requiredSkills);
            ps.setString(6, eligibility);
            ps.setDouble(7, minCgpa);
            ps.setString(8, salary);
            ps.setString(9, location);
            ps.setString(10, jobType);
            ps.setDate(11, deadline);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= UPDATE JOB =================
    public void updateJob(int jobId, String jobTitle, String jobRole, String description,
                         String requiredSkills, String eligibility, double minCgpa, 
                         String salary, String location, String jobType, Date deadline) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "UPDATE jobs SET job_title=?, job_role=?, description=?, " +
                      "required_skills=?, eligibility_criteria=?, min_cgpa=?, " +
                      "salary_package=?, location=?, job_type=?, application_deadline=? " +
                      "WHERE id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, jobTitle);
            ps.setString(2, jobRole);
            ps.setString(3, description);
            ps.setString(4, requiredSkills);
            ps.setString(5, eligibility);
            ps.setDouble(6, minCgpa);
            ps.setString(7, salary);
            ps.setString(8, location);
            ps.setString(9, jobType);
            ps.setDate(10, deadline);
            ps.setInt(11, jobId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= DELETE JOB =================
    public void deleteJob(int jobId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "DELETE FROM jobs WHERE id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, jobId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= CLOSE JOB =================
    public void closeJob(int jobId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "UPDATE jobs SET status='Closed' WHERE id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, jobId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= GET COMPANY JOBS =================
    public ResultSet getCompanyJobs(int companyId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT * FROM jobs WHERE company_id=? ORDER BY posted_date DESC";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, companyId);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= GET JOB APPLICATIONS =================
    public ResultSet getJobApplications(int jobId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT a.*, s.name, s.email, s.phone, s.college, s.degree, " +
                      "s.branch, s.cgpa, s.skills, s.resume_path, a.applied_date, a.status " +
                      "FROM applications a " +
                      "JOIN students s ON a.student_id=s.id " +
                      "WHERE a.job_id=? ORDER BY a.applied_date DESC";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, jobId);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= GET ALL APPLICATIONS FOR COMPANY =================
    public ResultSet getAllApplications(int companyId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT a.*, j.job_title, s.name, s.email, s.phone, s.cgpa " +
                      "FROM applications a " +
                      "JOIN jobs j ON a.job_id=j.id " +
                      "JOIN students s ON a.student_id=s.id " +
                      "WHERE j.company_id=? ORDER BY a.applied_date DESC";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, companyId);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= UPDATE APPLICATION STATUS =================
    public void updateApplicationStatus(int applicationId, String status, String remarks) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "UPDATE applications SET status=?, remarks=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, status);
            ps.setString(2, remarks);
            ps.setInt(3, applicationId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= SCHEDULE INTERVIEW =================
    public void scheduleInterview(int applicationId, Timestamp interviewDate, String remarks) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "UPDATE applications SET interview_date=?, remarks=?, status='Shortlisted' WHERE id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setTimestamp(1, interviewDate);
            ps.setString(2, remarks);
            ps.setInt(3, applicationId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= GET STATISTICS =================
    public int getTotalJobsPosted(int companyId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT COUNT(*) FROM jobs WHERE company_id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, companyId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getTotalApplications(int companyId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT COUNT(*) FROM applications a " +
                      "JOIN jobs j ON a.job_id=j.id WHERE j.company_id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, companyId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getShortlistedCount(int companyId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT COUNT(*) FROM applications a " +
                      "JOIN jobs j ON a.job_id=j.id " +
                      "WHERE j.company_id=? AND a.status='Shortlisted'";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, companyId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getSelectedCount(int companyId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT COUNT(*) FROM applications a " +
                      "JOIN jobs j ON a.job_id=j.id " +
                      "WHERE j.company_id=? AND a.status='Selected'";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, companyId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getActiveJobsCount(int companyId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT COUNT(*) FROM jobs WHERE company_id=? AND status='Active'";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, companyId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ================= GET APPLICATION COUNT FOR JOB =================
    public int getApplicationCount(int jobId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT COUNT(*) FROM applications WHERE job_id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, jobId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ================= GET SHORTLISTED STUDENTS =================
    public ResultSet getShortlistedStudents(int companyId) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT a.*, j.job_title, s.name, s.email, s.phone, s.cgpa, s.skills " +
                      "FROM applications a " +
                      "JOIN jobs j ON a.job_id=j.id " +
                      "JOIN students s ON a.student_id=s.id " +
                      "WHERE j.company_id=? AND a.status='Shortlisted' " +
                      "ORDER BY a.interview_date ASC";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, companyId);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}