/* Junhui Park
 * May 8, 2025
 * AP CSA
 * Login Database
 */

package junhui.seven;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class SmfLoginDb {
    private PreparedStatement ps;
    private ArrayList<SmfLogin> results;
    private ResultSet rs;
    private java.sql.Connection conn;

    public SmfLoginDb() {
        this.results = new ArrayList<>();
    }

    public ArrayList<SmfLogin> getResults() {
        return results;
    }

    public void setResults(ArrayList<SmfLogin> results) {
        this.results = results;
    }

    public ResultSet getRs() {
        return rs;
    }

    public void setRs(ResultSet rs) {
        this.rs = rs;
    }
    
    private static String DbURL = "jdbc:mysql://localhost:3306/smfStudent";
    private static String user = "root";
    private static String pass = "Jjun0525?!";

    //connect to database
    public boolean connect() {
        try {
            conn = DriverManager.getConnection(DbURL, user, pass);
            System.out.println("CONNECTED");
            
        } catch (Exception e) {
            System.out.println(e);
            return false;
        }

        return true;
    }

    //find login based on user input
    public boolean findLogin(SmfLogin smfLogin) {
        try {
            ps = conn.prepareStatement("SELECT * FROM login WHERE (studentId = ? AND password = ?);");
            ps.setInt(1, smfLogin.getStudentId()); //fetch user input by reading values in the text
            ps.setString(2, smfLogin.getPassword());
            rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Successful");
                return true;

            } else {
                System.out.println("Invalid ID or password");

                return false;
            }
                            

        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }

    //get student info based on student id matching
    public void loadLoginInfo(int studentId) {
        try {
            ps = conn.prepareStatement("SELECT * FROM login WHERE studentId = ?;");
            ps.setInt(1, studentId);
            rs = ps.executeQuery();

            while (rs.next()) {
                SmfLogin login = new SmfLogin(
                    rs.getInt("studentId"),
                    rs.getString("password"),
                    rs.getString("firstName"),
                    rs.getString("lastName"),
                    rs.getString("class1"),
                    rs.getString("class2"),
                    rs.getString("gradeLevel"),
                    rs.getBoolean("doubleHitter")
                );
            }
        } catch (Exception e) {
            System.out.println("Error loading: " + e);
        }
    }   
    
    //add new user
    public void addLogin(SmfLogin smfLogin) {
        try {
            ps = conn.prepareStatement("INSERT INTO login (firstName, lastName, gradeLevel, class1, class2, doubleHitter, studentId, password) VALUES (?, ?, ?, ?, ?, ?, ?, ?);");
            
            //get values from text field and add it into the databse for new login
            ps.setString(1, smfLogin.getFirstName());
            ps.setString(2, smfLogin.getLastName());
            ps.setString(3, smfLogin.getGradeLevel());
            ps.setString(4, smfLogin.getCsClass1());
            ps.setString(5, smfLogin.getCsClass2());    
            ps.setBoolean(6, smfLogin.getIsDoubleHitter());
            ps.setInt(7, smfLogin.getStudentId());
            ps.setString(8, smfLogin.getPassword());
            
            ps.executeUpdate();

            System.out.println("fed Successfully");
        } catch (Exception e) {
            System.out.println("Error inserting: " + e);
        }
    }

    //get classes based on student id
    public String[] getClassesByStudentId(int studentId) {
        String[] classes = new String[2]; // Array to store class1 and class2
        try {
            ps = conn.prepareStatement("SELECT class1, class2 FROM login WHERE studentId = ?;");
            ps.setInt(1, studentId);
            rs = ps.executeQuery();

            if (rs.next()) {
                classes[0] = rs.getString("class1"); // Retrieve class1
                classes[1] = rs.getString("class2"); // Retrieve class2
            } else {
                System.out.println("No classes found for studentId: " + studentId);
            }
        } catch (Exception e) {
            System.out.println("Error retrieving classes: " + e);
        }
        return classes;
    }

    //delete account - CRUD
    public boolean deleteAccount(int studentId) {
        boolean isDeleted = false;
        try {
            ps = conn.prepareStatement("DELETE FROM login WHERE studentId = ?;");
            ps.setInt(1, studentId);
            int rowsAffected = ps.executeUpdate(); // Use executeUpdate for DELETE

            if (rowsAffected > 0) {
                isDeleted = true; // Account successfully deleted
                System.out.println("Account deleted successfully for studentId: " + studentId);
            } else {
                System.out.println("No account found for studentId: " + studentId);
            }
        } catch (Exception e) {
            System.out.println("Error deleting account: " + e);
            isDeleted = false;
        }

        return isDeleted;
    }
}
