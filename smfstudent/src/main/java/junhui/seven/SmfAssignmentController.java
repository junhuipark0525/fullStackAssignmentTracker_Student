/* Junhui Park
 * May 8, 2025
 * AP CSA
 * Assignment Controller
 */

package junhui.seven;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Properties;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class SmfAssignmentController {

    private SmfAssignmentDb assignDb = new SmfAssignmentDb(); 
    private SmfLoginDb loginDb = new SmfLoginDb();
    private SmfAssignment currAssignment;
    private SmfLogin smfLogin;

    //initialize FXML factors
    @FXML
    private Button btnLogOut;

    @FXML
    private TableView<SmfAssignment> tblAssignment;

    @FXML
    private TableColumn<SmfAssignment, String>  assignmentName;

    @FXML
    private TableColumn<SmfAssignment, String>  assignmentDetail;

    @FXML
    private TableColumn<SmfAssignment, Integer> assignmentGrade;

    @FXML
    private TableColumn<SmfAssignment, LocalDateTime> dueDate;

    @FXML
    private TableColumn<SmfAssignment, String> weight;

    @FXML
    private TableColumn<SmfAssignment, String> status;

    private ObservableList<SmfAssignment> assignList = FXCollections.observableArrayList();

    @FXML
    private Label lblName;

    @FXML
    private Button btnStuInfo;

    //variables
    private int currentId;
    private String firstName;
    private String lastName;
    private String csClass;
    private String csClass2;

    //properties
    private Properties properties = new Properties();

    //properties for settings
    public int loadProperties2() {
        try (InputStream input = getClass().getResourceAsStream("/junhui/seven/login.properties")) {
            //error
            if (input == null) {
                throw new IOException("login.properties file not found");
            }

            //load all factors
            properties.load(input);

            //assigning values to the variables so I can access the values in others
            currentId = Integer.parseInt(properties.getProperty("studentId", "0"));
            csClass = properties.getProperty("class1", "1");
            csClass2 = properties.getProperty("class2", "2");

            //printing to check if it was successfully loaded
            System.out.println("TEST ID: " + currentId);
            System.out.println("Class 1: " + csClass);
            System.out.println("Class 2: " + csClass2);
            return currentId;

        } catch (IOException e){
            //error
            System.err.println("Error loading properties file: " + e.getMessage());
            return 0;
        }
    }
    
    //switching fxml when you log out
    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("login");
        currentId = 0;
        System.out.println(Integer.parseInt(properties.getProperty("studentId", "0")));
    }

    //status priority
    private int getStatusPriority(String status) {
        if (status == null) return 999; // Push nulls to bottom
        return switch (status) {
            case "Overdue" -> 0;
            case "Due Soon" -> 1;
            case "Upcoming" -> 2;
            case "Completed" -> 3;
            default -> 99; // Unknown statuses come last
        };
    }

    //loading assignments
    private void loadAssignments() {
        //clear the list of all the assignment to load in the table
        assignList.clear();
        System.out.println("ASSIGNMENT LOAD: " + currentId); //printing to check if it has the right student id

        //loading assignments
        assignDb.loadAssignmentsForStudent(currentId, csClass, assignList);

        //if the student is a double hitter, load assignment both

        if (csClass2 != null) {
            assignDb.loadAssignmentsForStudent(currentId, csClass2, assignList);
        }

        // Sort the list by status priority and then by due date
        FXCollections.sort(assignList, (a1, a2) -> {
            int status1 = getStatusPriority(a1.getStatus());
            int status2 = getStatusPriority(a2.getStatus());

            // First compare by status priority
            if (status1 != status2) {
                return Integer.compare(status1, status2);
            }

            // If status is the same, compare by due date (optional)
            if (a1.getDueDate() != null && a2.getDueDate() != null) {
                return a1.getDueDate().compareTo(a2.getDueDate());
            }

            return 0;
        });

        //table view
        assignmentName.setCellValueFactory(new PropertyValueFactory<>("assignmentName"));
        assignmentGrade.setCellValueFactory(new PropertyValueFactory<>("assignmentGrade"));
        assignmentDetail.setCellValueFactory(new PropertyValueFactory<>("assignmentDetail"));
        dueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        weight.setCellValueFactory(new PropertyValueFactory<>("weight"));
        status.setCellValueFactory(new PropertyValueFactory<>("status"));

        tblAssignment.setItems(assignList);

        //color code the table
        tblAssignment.setRowFactory(tv -> new TableRow<SmfAssignment>() {
            @Override
            protected void updateItem(SmfAssignment item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setStyle("");
                } else {
                    String status = item.getStatus();
                    switch (status) {
                        case "Completed":
                            setStyle("-fx-background-color:rgb(188, 245, 188);");
                            break;
                        case "Overdue":
                            setStyle("-fx-background-color:rgb(254, 171, 176);");
                            break;
                        case "Due Soon":
                            setStyle("-fx-background-color:rgb(248, 248, 185);");
                            break;
                        default:
                            setStyle("");
                    }
                }
            }
        });

    }

    //display name in the top left corner
    private void displayName() {
        //fetch first name
        firstName = assignDb.getFirstName(currentId);
        lblName.setText("Welcome, " + firstName + "!"); //set label for welcome message

        //get local time for right message
        LocalTime currentTime = LocalTime.now();
        int hour = currentTime.getHour();

        //times for welcome message
        if (hour < 12) {
            lblName.setText("Good morning, " + firstName + "!");
        } else if (hour < 18) {
            lblName.setText("Good afternoon, " + firstName + "!");
        } else {
            lblName.setText("Good evening, " + firstName + "!");
        }
    }


    //popup for person info
    @FXML
    private Label lblNamePopup;

    @FXML
    private Pane personalInfoPopup;

    @FXML
    private Button btnPopupClose;

    @FXML
    private Label lblClassPopup;

    @FXML
    private Label lblStudentIdPopup;

    @FXML
    private Label lblStudentGradePopUp;

    @FXML
    private Button btnDeleteAccount;

    
    //control visiblity of the personal info pane
    @FXML
    private void infoPopup() {
        personalInfoPopup.setVisible(true);
    }

    @FXML
    private void infoPopupClose() {
        personalInfoPopup.setVisible(false);
    }

    //show student info
    private void displayInfoInPopup() {
        //fetch first and last name to display based on student id
        firstName = assignDb.getFirstName(currentId);
        lastName = assignDb.getLastName(currentId);
        lblNamePopup.setText(firstName + " " + lastName);

        //double hitter class
        if (csClass2 == null || csClass2.isEmpty()) {
            lblClassPopup.setText(csClass); // Set only csClass if csClass2 is empty or null
        } else {
            lblClassPopup.setText(csClass + ", " + csClass2); // Set both classes if csClass2 is not empty
        }

        //set text
        lblStudentGradePopUp.setText(assignDb.getGradeLevel(currentId));
        lblStudentIdPopup.setText(String.valueOf(currentId));
    }

    @FXML
    private void deleteAccount() throws IOException {
        // Show confirmation alert
        Alert confirmationAlert = new Alert(AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Confirm Deletion");
        confirmationAlert.setHeaderText(null);
        confirmationAlert.setContentText("Are you sure you want to delete your account?");
        
        // Wait for user response
        confirmationAlert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                // User confirmed deletion
                boolean isDeleted = loginDb.deleteAccount(currentId);
                
                if (isDeleted) {
                    Alert successAlert = new Alert(AlertType.INFORMATION);
                    successAlert.setTitle("Account Deleted");
                    successAlert.setHeaderText(null);
                    successAlert.setContentText("Your account has been successfully deleted!");
                    successAlert.showAndWait();

                    try {
                        switchToPrimary(); // Switch to login page after deletion
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else {
                    Alert errorAlert = new Alert(AlertType.ERROR);
                    errorAlert.setTitle("Error");
                    errorAlert.setHeaderText(null);
                    errorAlert.setContentText("Account deletion failed. Please contact the admin.");
                    errorAlert.showAndWait();
                }
            } else {
                // User canceled deletion
                System.out.println("Account deletion canceled.");
            }
        });
    }

    //initialize
    public void initialize() {
        assignDb.connect();
        loginDb.connect();
        currentId = loadProperties2();
        displayName();
        // getFullName();
        loadAssignments();
        displayInfoInPopup();
    }
}