/* Junhui Park
 * May 8, 2025
 * AP CSA
 * Assignment Database
 */

package junhui.seven;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;

import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;

public class SmfAssignmentDb {
    private PreparedStatement ps;
    private ArrayList<SmfAssignment> results;
    private ResultSet rs;

    public SmfAssignmentDb() {
        this.results = new ArrayList<>();
    }

    public ArrayList<SmfAssignment> getResults() {
        return results;
    }

    public void setResults(ArrayList<SmfAssignment> results) {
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

    private Connection conn = null;

    //database connect/disconnect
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

    //fetch first name
    public String getFirstName(int studentId) {
        String firstName = null;
        try {
            ps = conn.prepareStatement("SELECT firstName FROM login WHERE studentId = ?;");
            ps.setInt(1, studentId);
            rs = ps.executeQuery();

            while (rs.next()) {
                firstName = rs.getString("firstName");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return firstName;
    }

    //fetch last name
    public String getLastName(int studentId) {
        String lastName = null;
        try {
            ps = conn.prepareStatement("SELECT lastName FROM login WHERE studentId = ?;");
            ps.setInt(1, studentId);
            rs = ps.executeQuery();

            while (rs.next()) {
                lastName = rs.getString("lastName");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lastName;
    }

    //fetch cs class of the student
    public String getCsClass(int studentId) {
        String csClass = null;
        try {
            ps = conn.prepareStatement("SELECT class FROM login WHERE studentId = ?;");
            ps.setInt(1, studentId); //set value of query
            rs = ps.executeQuery();

            while (rs.next()) {
                csClass = rs.getString("class"); //assign value of cs
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return csClass;
    }

    //fetch grade 
    public String getGradeLevel(int studentId) {
        String gradeLevel = null;
        try {
            ps = conn.prepareStatement("SELECT gradeLevel FROM login WHERE studentId = ?;");
            ps.setInt(1, studentId);
            rs = ps.executeQuery();

            while (rs.next()) {
                gradeLevel = rs.getString("gradeLevel");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return gradeLevel;
    }

    public void loadAssignmentsForStudent(int studentId, String studentClass, ObservableList<SmfAssignment> assignmentList) {
        try {
            ps = conn.prepareStatement(
                "SELECT a.assignmentName, g.grade AS assignmentGrade, a.assignmentDetail, " +
                "a.weight, a.class, a.dueDate, " +
                "DATEDIFF(a.dueDate, NOW()) AS daysRemaining, " +
                "CASE " +
                "   WHEN g.grade IS NOT NULL THEN 'Completed' " +
                "   WHEN a.dueDate < NOW() THEN 'Overdue' " +
                "   WHEN DATEDIFF(a.dueDate, NOW()) <= 3 THEN 'Due Soon' " +
                "   ELSE 'Upcoming' " +
                "END AS status " +
                "FROM assignment a " +
                "LEFT JOIN grades g ON a.id = g.assignmentId AND g.studentId = ? " +
                "WHERE a.class = ?"
            );
    
            ps.setInt(1, studentId);
            ps.setString(2, studentClass);
    
            rs = ps.executeQuery();
    
            while (rs.next()) {
                LocalDateTime due = null;
                if (rs.getTimestamp("dueDate") != null) {
                    due = rs.getTimestamp("dueDate").toLocalDateTime();
                }
    
                int grade;

                if (rs.getObject("assignmentGrade") == null) {
                    grade = 0; // no grade yet
                } else {
                    grade = rs.getInt("assignmentGrade"); // use the real grade
                }

                SmfAssignment assignment = new SmfAssignment(
                    rs.getString("assignmentName"),
                    grade,
                    rs.getString("assignmentDetail"),
                    rs.getString("weight"),
                    due,
                    rs.getInt("daysRemaining"),
                    rs.getString("status")
                );
    
                assignmentList.add(assignment);
            }
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
}
