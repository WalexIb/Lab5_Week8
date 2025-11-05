package application;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import java.sql.*;

public class OKHandlerClass implements EventHandler<ActionEvent> {

    private TextField firstNameField, lastNameField, emailField, portfolioField, positionField, salaryField, phoneField, faxField, lastCompanyField;
    private DatePicker startDatePicker;
    private ComboBox<String> relocateBox;
    private TextArea commentsArea, resultArea;

    private boolean isSubmitAction;  // Flag to determine whether it's a submit or read action

    // Constructor: Take the EmploymentForm as argument to get the fields
    public OKHandlerClass(boolean isSubmitAction, TextField firstNameField, TextField lastNameField, TextField emailField,
                          TextField portfolioField, TextField positionField, TextField salaryField, TextField phoneField, 
                          TextField faxField, ComboBox<String> relocateBox, DatePicker startDatePicker, 
                          TextField lastCompanyField, TextArea commentsArea, TextArea resultArea) {
        this.isSubmitAction = isSubmitAction;
        this.firstNameField = firstNameField;
        this.lastNameField = lastNameField;
        this.emailField = emailField;
        this.portfolioField = portfolioField;
        this.positionField = positionField;
        this.salaryField = salaryField;
        this.phoneField = phoneField;
        this.faxField = faxField;
        this.relocateBox = relocateBox;
        this.startDatePicker = startDatePicker;
        this.lastCompanyField = lastCompanyField;
        this.commentsArea = commentsArea;
        this.resultArea = resultArea;
    }

    @Override
    public void handle(ActionEvent event) {
        if (isSubmitAction) {
            handleSubmitButtonAction();  // If it's the submit action, call the submit method
        } else {
            handleReadButtonAction();    // If it's the read action, call the read method
        }
    }

    // Handle submit action: Insert data into the database
    private void handleSubmitButtonAction() {
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String email = emailField.getText();
        String portfolio = portfolioField.getText();
        String position = positionField.getText();
        String salary = salaryField.getText();
        String phone = phoneField.getText();
        String fax = faxField.getText();
        String relocate = relocateBox.getValue();
        String lastCompany = lastCompanyField.getText();
        String comments = commentsArea.getText();

        // Database URL, username, and password
        String url = "jdbc:mysql://localhost:3306/week9_LabWork_Adewale"; 
        String username = "root";
        String password = "Walex1";

        // SQL query to insert data
        String query = "INSERT INTO employment_applications (first_name, last_name, email, portfolio, position, salary, phone, fax, relocate, last_company, comments) "
                     + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // Set parameters for the prepared statement
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, email);
            stmt.setString(4, portfolio);
            stmt.setString(5, position);
            stmt.setString(6, salary);
            stmt.setString(7, phone);
            stmt.setString(8, fax);
            stmt.setString(9, relocate);
            stmt.setString(10, lastCompany);
            stmt.setString(11, comments);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                showAlert("Success", "Application Submitted Successfully!", AlertType.INFORMATION);
            } else {
                showAlert("Error", "Error Submitting Application.", AlertType.ERROR);
            }

        } catch (SQLException e) {
            showAlert("Error", "Database Error: " + e.getMessage(), AlertType.ERROR);
            e.printStackTrace();
        }
    }

    // Handle read action: Fetch records from the database and display in the result area
    private void handleReadButtonAction() {
        String url = "jdbc:mysql://localhost:3306/week9_LabWork_Adewale"; 
        String username = "root";
        String password = "Walex1";
        String query = "SELECT * FROM employment_applications";

        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            StringBuilder sb = new StringBuilder();
            while (rs.next()) {
                sb.append("Name: ").append(rs.getString("first_name")).append(" ").append(rs.getString("last_name")).append("\n");
                sb.append("Email: ").append(rs.getString("email")).append("\n");
                sb.append("Position: ").append(rs.getString("position")).append("\n");
                sb.append("Salary: ").append(rs.getString("salary")).append("\n");
                sb.append("Phone: ").append(rs.getString("phone")).append("\n");
                sb.append("Relocate: ").append(rs.getString("relocate")).append("\n\n");
            }

            resultArea.setText(sb.toString());

        } catch (SQLException e) {
            showAlert("Error", "Database Error: " + e.getMessage(), AlertType.ERROR);
            e.printStackTrace();
        }
    }

    // Method to show alert messages
    private void showAlert(String title, String message, AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
