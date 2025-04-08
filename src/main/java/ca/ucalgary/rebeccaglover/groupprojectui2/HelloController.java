package ca.ucalgary.rebeccaglover.groupprojectui2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

//Aanya was here #committed

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}