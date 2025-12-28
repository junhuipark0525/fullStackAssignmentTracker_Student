/* Junhui Park
 * May 8, 2025
 * AP CSA
 * Registration Controller
 */

package junhui.seven;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;

public class SmfRegisterController {
    private SmfLoginDb loginDb = new SmfLoginDb(); // Initialize the smfStudentDb instance
    

    //fxid for fxml
    @FXML
    private TextField txtFirstName;

    @FXML
    private TextField txtLastName;

    @FXML
    private ChoiceBox<String> cbGrade; // Specify the type as String

    @FXML
    private ChoiceBox<String> cbFirstClass; // Specify the type as String

    @FXML
    private ChoiceBox<String> cbSecondClass; // Specify the type as String

    @FXML
    private CheckBox cbDoubleHitter;

    @FXML
    private TextField txtStudentId;

    @FXML
    private TextField txtPassword;

    @FXML
    private PasswordField txtPassword2;

    @FXML
    private Button btnSubmit;

    @FXML
    private Button btnShowPassword;

    @FXML
    private Button btnBacktoLogin;


    //back to login if user already has account
    @FXML
    private void switchToLogin() throws IOException {
        App.setRoot("login");
    }

    //drop down options
    @FXML
    private void setChoiceBoxOptions() {
        cbGrade.setItems(FXCollections.observableArrayList("9", "10", "11", "12")); // Add grade levels
        cbFirstClass.setItems(FXCollections.observableArrayList("IST", "CSP", "CSA", "Embedded", "Cloud")); // Add classes
        cbSecondClass.setItems(FXCollections.observableArrayList("IST", "CSP", "CSA", "Embedded", "Cloud"));

    }

    //read info entered to create new login info
    @FXML
    private void addLogin() {
        try {
            String userPassword;

            //get password from user input
            if (txtPassword.isVisible()) {
                userPassword = txtPassword.getText();
            } else {
                userPassword = txtPassword2.getText();
            }

            // Validation for Double Hitter and Second Class
            if (cbDoubleHitter.isSelected() && (cbSecondClass.getValue() == null || cbSecondClass.getValue().isEmpty())) {
                Alert errorAlert = new Alert(AlertType.ERROR);
                errorAlert.setTitle("Error");
                errorAlert.setHeaderText(null);
                errorAlert.setContentText("Please select a second class if you are taking two classes.");
                errorAlert.showAndWait();
                return; // Stop further execution
            }

            // Proceed with creating the SmfLogin object
            SmfLogin newlogin = new SmfLogin(
                Integer.parseInt(txtStudentId.getText()),
                userPassword,
                txtFirstName.getText(),
                txtLastName.getText(),
                cbFirstClass.getValue(),
                cbDoubleHitter.isSelected() ? cbSecondClass.getValue() : null,
                cbGrade.getValue(),
                cbDoubleHitter.isSelected()
            );
            loginDb.addLogin(newlogin); // Use the initialized loginDb

            // Show success popup
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Account Created");
            alert.setHeaderText(null);
            alert.setContentText("Your account has been successfully created!");
            alert.showAndWait();

            // Redirect to login page after user clicks "OK"
            switchToLogin();
        } catch (Exception e) {
            // Handle any errors (e.g., invalid input)
            Alert errorAlert = new Alert(AlertType.ERROR);
            errorAlert.setTitle("Error");
            errorAlert.setHeaderText(null);
            errorAlert.setContentText("An error occurred while creating the account. Please try again.");
            errorAlert.showAndWait();
        }
    }

    //button for visibility of password 
    @FXML
    private void showPassword() {
        //show password
        if (txtPassword.isVisible()) {   
            String temp = txtPassword.getText();
            txtPassword2.setText(temp);         
            txtPassword.setVisible(false);
            txtPassword2.setVisible(true);
        } else {
            //mask password
            String temp = txtPassword2.getText();
            txtPassword.setText(temp);
            txtPassword.setVisible(true);
            txtPassword2.setVisible(false);
        }
    }


    //initialize
    public void initialize() {
        loginDb.connect();
        setChoiceBoxOptions();
    }

}
