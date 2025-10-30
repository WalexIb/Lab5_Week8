package application;

import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.geometry.Pos;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CustomHorizontalBottom extends HBox {

    public CustomHorizontalBottom() {
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: lightgray; -fx-padding: 10;");

        // Get today’s date
        LocalDate today = LocalDate.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("EEEE, MMM dd yyyy");
        Text dateText = new Text("Today's Date: " + today.format(format));

        getChildren().add(dateText);
    }
}
