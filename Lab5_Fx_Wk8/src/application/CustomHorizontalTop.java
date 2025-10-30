package application;

import javafx.scene.layout.HBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.geometry.Pos;
import javafx.scene.text.Font;

public class CustomHorizontalTop extends HBox {

    public CustomHorizontalTop() {
        setAlignment(Pos.CENTER);
        setSpacing(15);
        setStyle("-fx-background-color: lightblue; -fx-padding: 10;");

        // Load image from src/images folder
        Image image = new Image("file:src/images/soccer.png", 120, 120, true, true);
        ImageView imageView = new ImageView(image);
        
        //Label beside image
        Text label = new Text("My Favorite Sport");
        label.setFont(Font.font("Verdana", 22));
        
        getChildren().addAll(imageView, label);
        
    }
}
