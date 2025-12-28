/* Junhui Park
 * May 8, 2025
 * AP CSA
 * Login Controller
 */

package junhui.seven;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Properties;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class SmfLoginController {
    //variables
    public int currentId;
    public String csClass;
    public String csClass2;
    private SmfLoginDb loginDb = new SmfLoginDb(); // Initialize the smfStudentDb instance
    private SmfAssignmentDb assignmentDb = new SmfAssignmentDb();
    private SmfAssignmentController assignControl = new SmfAssignmentController();
    private Properties properties = new Properties();

    //properties for settings
    public int loadProperties() {
        try (InputStream input = getClass().getResourceAsStream("/junhui/seven/login.properties")) {
            if (input == null) {
                throw new IOException("login.properties file not found");
            }
            properties.load(input);

            //fetch values from properties and assign it to local variables
            currentId = Integer.parseInt(properties.getProperty("studentId", "0"));
            csClass = properties.getProperty("class1");
            csClass2 = properties.getProperty("class2");

            //print to check if it got the right values
            System.out.println("LOGIN ID: " + currentId);
            System.out.println("Class 1: " + csClass);
            System.out.println("Class 2: " + csClass2);

            
        } catch (IOException e){
            System.err.println("Error loading properties file: " + e.getMessage());
        }
        return currentId;
    }

    //fxml fxid
    @FXML
    private TextField txtStudentId;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private CheckBox pass_toggle;

    @FXML
    private Button btnLogin;

    //switching fxml when log in is successful
    @FXML
    private void switchToAssignment() throws IOException {
        App.setRoot("assignment");
    }

    //variables
    public String class1;
    public String class2;
    public int studentId;

    //read login entered
    @FXML
    private void readLoginEntered() throws IOException {
        loginDb.connect(); // Connect to the database
        loadProperties(); // Load properties

        SmfLogin loginInfo = new SmfLogin(
            Integer.parseInt(txtStudentId.getText()),
            txtPassword.getText()
        );

        boolean loginSuccess = loginDb.findLogin(loginInfo);
    
        //error checking
        if(txtStudentId.getText().isEmpty() || txtPassword.getText().isEmpty()) {
            txtStudentId.setStyle("-fx-border-radius: 10; -fx-border-color: red;");
            txtPassword.setStyle("-fx-border-radius: 10; -fx-border-color: red;");
        } else {
            //when login info entered exist
            if (loginSuccess) {
                studentId = Integer.parseInt(txtStudentId.getText());
                String[] classes = loginDb.getClassesByStudentId(studentId);
                class1 = classes[0];
                class2 = classes[1];
                saveStudentIdToProperties(txtStudentId.getText(), class1, class2); // save values to properties
                switchToAssignment(); //change fxml 

                loadProperties();
                System.out.println("Stored Student ID: " + properties.getProperty("studentId"));

            } else {
                txtStudentId.setStyle("-fx-border-radius: 10; -fx-border-color: red;");
                txtPassword.setStyle("-fx-border-radius: 10; -fx-border-color: red;");
                System.out.println("Fail");
            }
        }
    }

    @FXML
    public void onEnter(ActionEvent ae){
        System.out.println("test") ;
    }

    //save values to variables in properties
    private void saveStudentIdToProperties(String studentId, String class1, String class2) {
        try {
            URL resourceUrl = getClass().getResource("/junhui/seven/login.properties");
            if (resourceUrl == null) {
                throw new IOException("login.properties file not found");
            }
    
            properties.setProperty("studentId", studentId);
            properties.setProperty("class1", class1);

            //double hitter
            if (class2 == null) {
                class2 = "";
            }
            properties.setProperty("class2", class2);

            
            // Write to the file
            try (java.io.OutputStream output = new java.io.FileOutputStream(resourceUrl.getPath())) {
                properties.store(output, null);
            }
        } catch (IOException e) {
            System.err.println("Error saving studentId to properties file: " + e.getMessage());
        }
    }

    //registration page
    @FXML
    private Button btnRegister;

    //making new login - CRUD
    //registration
    @FXML
    private void switchToRegistration() throws IOException {
        App.setRoot("registration");
    }

    //initialization
    public void initialize() {
        currentId = loadProperties();
        System.out.println("Loaded studentId: " + currentId);
        loginDb.loadLoginInfo(currentId);
        assignmentDb.connect();
        

    }


    
}
