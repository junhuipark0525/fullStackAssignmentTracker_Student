/* Junhui Park
 * May 8, 2025
 * AP CSA
 * POCO Assignment
 */

package junhui.seven;

import java.time.LocalDateTime;

import javafx.beans.property.SimpleIntegerProperty;

public class SmfAssignment {
    public int id;
    public int studentId;
    public String firstName;
    public String lastName;
    public String assignmentName;
    public String assignmentDetail;
    public int assignmentGrade;
    public String weight;
    public String csClass;
    public LocalDateTime dueDate;
    public Integer daysRemaining;
    public String status;


    //constructor
    public SmfAssignment(String firstName, String lastName, int studentId, String assignmentName, 
                        int assignmentGrade, String assignmentDetail, String weight, String csClass, 
                        LocalDateTime dueDate, Integer daysRemaining, String status) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.studentId = studentId;
        this.assignmentName = assignmentName;
        this.assignmentGrade = assignmentGrade;
        this.assignmentDetail = assignmentDetail;
        this.weight = weight;
        this.csClass = csClass;
        this.dueDate = dueDate;
        this.daysRemaining = daysRemaining;
        this.status = status;
    }

    public SmfAssignment(String assignmentName, int assignmentGrade, String assignmentDetail, String weight, LocalDateTime dueDate, Integer daysRemaining, String status) {
        this.assignmentName = assignmentName;
        this.assignmentGrade = assignmentGrade;
        this.assignmentDetail = assignmentDetail;
        this.weight = weight;
        this.dueDate = dueDate;
        this.daysRemaining = daysRemaining;
        this.status = status;
    }


    //getters
    public int getId() {
        return id;
    }   

    public int getStudentId() {
        return studentId;
    }

    public String getAssignmentName() {
        return assignmentName;
    }

    public String getAssignmentDetail() {
        return assignmentDetail;
    }

    public int getAssignmentGrade() {
        return assignmentGrade;
    }

    public String getWeight() {
        return weight;
    }

    public String getCsClass() {
        return csClass;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public Integer getDaysRemaining() {
        return daysRemaining;
    }

    public String getStatus() {
        return status;
    }


    //setters
    public void setId(int id) {
        this.id = id;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setAssignmentName(String assignmentName) {
        this.assignmentName = assignmentName;
    }

    public void setAssignmentDetail(String assignmentDetail) {
        this.assignmentDetail = assignmentDetail;
    }

    public void setAssignmentGrade(int assignmentGrade) {
        this.assignmentGrade = assignmentGrade;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public void setCsClass(String csClass) {
        this.csClass = csClass;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public void setDaysRemaining(Integer daysRemaining) {
        this.daysRemaining = daysRemaining;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
}


