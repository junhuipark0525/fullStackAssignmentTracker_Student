/* Junhui Park
 * May 8, 2025
 * AP CSA
 * Login POCO
 */

package junhui.seven;

public class SmfLogin {
    //variables
    public int id;
    public int studentId;
    public String password;
    public String firstName;
    public String lastName;
    public String csClass1;
    public String csClass2;
    public String gradeLevel;
    public boolean isDoubleHitter;

    //constructors
    public SmfLogin(int studentId, String password, String firstName, String lastName, String csClass1, String csClass2, String gradeLevel, boolean isDoubleHitter) {
        this.studentId = studentId;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.csClass1 = csClass1;
        this.csClass2 = csClass2;
        this.gradeLevel = gradeLevel;
        this.isDoubleHitter = isDoubleHitter;
    }

    public SmfLogin (int studentId, String password) {
        this.studentId = studentId;
        this.password = password;
    }

    //getter
    public int getId() {
        return id;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getPassword() {
        return password;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getCsClass1() {
        return csClass1;
    }

    public String getCsClass2() {
        return csClass2;
    }

    public boolean getIsDoubleHitter() {
        return isDoubleHitter;
    }

    public String getGradeLevel() {
        return gradeLevel;
    }

    //setters
    public void setId(int id) {
        this.id = id;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }


    public void setPassword(String password) {
        this.password = password;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setCsClass1(String csClass1) {
        this.csClass1 = csClass1;
    }
    
    public void setCsClass2(String csClass2) {
        this.csClass2 = csClass2;
    }

    public void setDoubleHitter(boolean isDoubleHitter) {
        this.isDoubleHitter = isDoubleHitter;
    }

    public void setGradeLevel(String gradeLevel) {
        this.gradeLevel = gradeLevel;
    }


}
