package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create the EmploymentForm
        EmploymentForm form = new EmploymentForm();

        // Create the scene
        Scene scene = new Scene(form, 600, 600);

        // Set the stage (window) properties
        primaryStage.setTitle("Employment Application");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}







//package application;
//	
//import javafx.application.Application;
//import javafx.stage.Stage;
//import javafx.scene.Scene;
//import javafx.scene.layout.BorderPane;
//import javafx.scene.layout.HBox;
//
//
//public class Main extends Application {
//	@Override
//	public void start(Stage primaryStage) {
//		
//		
//		BorderPane pane = new BorderPane();
//	    // Place nodes in the pane
//		pane.setTop(new CustomHorizontalTop()); 
//		//CustomHorizontalTop class is called to create the Top section of BorderPane
//		
//		// Bottom: Today's date
//        pane.setBottom(new CustomHorizontalBottom());
//	    
//        // Center: Employment Application Form
//        pane.setCenter(new EmploymentForm());
//	    
//	    
//	    //pane.setTop(new CustomPane("Top"));
//	    pane.setRight(new CustomPane("Right"));
//	    //pane.setBottom(new CustomPane("Bottom"));
//	    pane.setLeft(new CustomPane("Left"));
//	    //pane.setCenter(new CustomPane("Center"));  
//	    
//	   
//	    /*
//	     *  pane.setCenter(Embed the code for the Gridpane - employment form.   )
//	     */
//	    
//	    
//
//	    
//	 // Create a scene and place it in the stage
//	    Scene scene = new Scene(pane, 600, 500);
//	    primaryStage.setTitle("ShowBorderPane"); // Set the stage title
//	    primaryStage.setScene(scene); // Place the scene in the stage
//	    primaryStage.show(); // Display the stage
//
//	    
//	    
//		
//		
//		
//	}
//	
//	
//	
//	public static void main(String[] args) {
//		launch(args);
//	}
//}
