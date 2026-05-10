package dao;
import java.sql.*;
import db.DBConnection;

public class FeedbackDAO {

    public void saveFeedback(String name, int rating, String msg) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO feedback(name,rating,message) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1,name);
            ps.setInt(2,rating);
            ps.setString(3,msg);

            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}