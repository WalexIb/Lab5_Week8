package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class EmploymentForm extends VBox {

    // Form Fields
    private TextField firstNameField, lastNameField, emailField, portfolioField, positionField, salaryField, phoneField, faxField, lastCompanyField;
    private DatePicker startDatePicker;
    private ComboBox<String> relocateBox;
    private TextArea commentsArea, resultArea;

    public EmploymentForm() {
        // Title
        Text title = new Text("Employment Application Form");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        // Create grid for form fields
        GridPane grid = new GridPane();
        grid.setVgap(10);
        grid.setHgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER_LEFT);

        // Form fields
        firstNameField = new TextField();
        lastNameField = new TextField();
        emailField = new TextField();
        portfolioField = new TextField();
        positionField = new TextField();
        salaryField = new TextField();
        startDatePicker = new DatePicker();
        phoneField = new TextField();
        faxField = new TextField();
        
        relocateBox = new ComboBox<>();
        relocateBox.getItems().addAll("Yes", "No", "Not sure");

        lastCompanyField = new TextField();
        commentsArea = new TextArea();
        commentsArea.setPrefRowCount(4);

        resultArea = new TextArea();  // To display database records
        resultArea.setPrefRowCount(5);

        Button submitButton = new Button("Submit Application");
        Button readButton = new Button("Read Applications");

        // Event handlers for buttons
        submitButton.setOnAction(new OKHandlerClass(true, firstNameField, lastNameField, emailField,
                portfolioField, positionField, salaryField, phoneField, faxField,
                relocateBox, startDatePicker, lastCompanyField, commentsArea, resultArea));

        readButton.setOnAction(new OKHandlerClass(false, firstNameField, lastNameField, emailField,
                portfolioField, positionField, salaryField, phoneField, faxField,
                relocateBox, startDatePicker, lastCompanyField, commentsArea, resultArea));

        // Add fields to grid
        grid.add(new Label("First Name *"), 0, 0);
        grid.add(firstNameField, 1, 0);
        grid.add(new Label("Last Name *"), 0, 1);
        grid.add(lastNameField, 1, 1);
        grid.add(new Label("Email *"), 0, 2);
        grid.add(emailField, 1, 2);
        grid.add(new Label("Portfolio Website"), 0, 3);
        grid.add(portfolioField, 1, 3);
        grid.add(new Label("Position You Are Applying For *"), 0, 4);
        grid.add(positionField, 1, 4);
        grid.add(new Label("Salary Requirements"), 0, 5);
        grid.add(salaryField, 1, 5);
        grid.add(new Label("When Can You Start?"), 0, 6);
        grid.add(startDatePicker, 1, 6);
        grid.add(new Label("Phone *"), 0, 7);
        grid.add(phoneField, 1, 7);
        grid.add(new Label("Fax"), 0, 8);
        grid.add(faxField, 1, 8);
        grid.add(new Label("Are You Willing to Relocate?"), 0, 9);
        grid.add(relocateBox, 1, 9);
        grid.add(new Label("Last Company You Worked For"), 0, 10);
        grid.add(lastCompanyField, 1, 10);
        grid.add(new Label("Reference / Comments / Questions"), 0, 11);
        grid.add(commentsArea, 1, 11);

        grid.add(submitButton, 1, 12);  // Submit button
        grid.add(readButton, 1, 13);    // Read button

        // Display database results in result area
        grid.add(new Label("Database Results:"), 0, 14);
        grid.add(resultArea, 1, 14);

        // Layout setup
        setSpacing(20);
        setPadding(new Insets(20));
        setAlignment(Pos.TOP_CENTER);

        getChildren().addAll(title, grid);
    }
}




//package application;
//
//import javafx.geometry.Insets;
//import javafx.geometry.Pos;
//import javafx.scene.control.*;
//import javafx.scene.layout.GridPane;
//import javafx.scene.layout.VBox;
//import javafx.scene.text.Font;
//import javafx.scene.text.FontWeight;
//import javafx.scene.text.Text;
//
//public class EmploymentForm extends VBox {
//
//    public EmploymentForm() {
//        // Title
//        Text title = new Text("Employment Application Form");
//        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
//
//        // Create grid
//        GridPane grid = new GridPane();
//        grid.setVgap(10);
//        grid.setHgap(10);
//        grid.setPadding(new Insets(20));
//        grid.setAlignment(Pos.CENTER_LEFT);
//
//        // Form fields
//        TextField firstNameField = new TextField();
//        TextField lastNameField = new TextField();
//        TextField emailField = new TextField();
//        TextField portfolioField = new TextField();
//        TextField positionField = new TextField();
//        TextField salaryField = new TextField();
//        DatePicker startDatePicker = new DatePicker();
//        TextField phoneField = new TextField();
//        TextField faxField = new TextField();
//
//        ComboBox<String> relocateBox = new ComboBox<>();
//        relocateBox.getItems().addAll("Yes", "No", "Not sure");
//
//        TextField lastCompanyField = new TextField();
//        TextArea commentsArea = new TextArea();
//        commentsArea.setPrefRowCount(4);
//
//        Button sendButton = new Button("Send Application");
//        sendButton.setOnAction(e -> System.out.println("Application Sent"));
//
//        // Add fields to grid
//        grid.add(new Label("First Name *"), 0, 0);
//        grid.add(firstNameField, 1, 0);
//
//        grid.add(new Label("Last Name *"), 0, 1);
//        grid.add(lastNameField, 1, 1);
//
//        grid.add(new Label("Email *"), 0, 2);
//        grid.add(emailField, 1, 2);
//
//        grid.add(new Label("Portfolio Website"), 0, 3);
//        grid.add(portfolioField, 1, 3);
//
//        grid.add(new Label("Position You Are Applying For *"), 0, 4);
//        grid.add(positionField, 1, 4);
//
//        grid.add(new Label("Salary Requirements"), 0, 5);
//        grid.add(salaryField, 1, 5);
//
//        grid.add(new Label("When Can You Start?"), 0, 6);
//        grid.add(startDatePicker, 1, 6);
//
//        grid.add(new Label("Phone *"), 0, 7);
//        grid.add(phoneField, 1, 7);
//
//        grid.add(new Label("Fax"), 0, 8);
//        grid.add(faxField, 1, 8);
//
//        grid.add(new Label("Are You Willing to Relocate?"), 0, 9);
//        grid.add(relocateBox, 1, 9);
//
//        grid.add(new Label("Last Company You Worked For"), 0, 10);
//        grid.add(lastCompanyField, 1, 10);
//
//        grid.add(new Label("Reference / Comments / Questions"), 0, 11);
//        grid.add(commentsArea, 1, 11);
//
//        // Layout setup
//        setSpacing(20);
//        setPadding(new Insets(20));
//        setAlignment(Pos.TOP_CENTER);
//
//        getChildren().addAll(title, grid, sendButton);
//    }
//}
