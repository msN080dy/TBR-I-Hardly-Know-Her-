package ca.ucalgary.rebeccaglover.groupprojectui2;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.Optional;


public class MainController {

    @FXML
    private TextField completedTitle;

    @FXML
    private TextField completedAuthor;

    @FXML
    private TextField completedGenre;

    @FXML
    private TextField completedSeries;

    @FXML
    private TextField completedRating;

    @FXML
    private TextField completedNumberOfPages;

    @FXML
    private TextField TBRTitle;

    @FXML
    private TextField TBRAuthor;

    @FXML
    private TextField TBRGenre;

    @FXML
    private TextField TBRSeries;

    @FXML
    private TextField TBRRating;

    @FXML
    private TextField TBRNumberOfPages;

    @FXML
    private RadioButton addCompletedBook;

    @FXML
    private RadioButton addTBRBook;

    @FXML
    private TextArea completedListMenuView;

    @FXML
    private TextArea TBRListMenuView;

    @FXML
    void quitButtonSelected() {
        //New alert to ask for user confirmation to close the stage
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Quit");
        alert.setHeaderText("Are you sure you want to exit?");
        alert.setContentText("Any unsaved changes will be lost");

        //Close the stage if the user agrees to close without saving
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            Stage stage = (Stage) completedAuthor.getScene().getWindow();
            stage.close();
        }
    }

    @FXML
    void informationMenuOptionSelected() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("Book Tracker");
        alert.setContentText("""
                Authors: Aanya Ahmed, Kaye Bayansan, Rebecca Glover\s
                Version: 1.5\s
                This is a book tracker program.\s
                Use this program to store books you've read and your TBR!""");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent()) {
            alert.close();
        }
    }

    @FXML
    void tutorialMenuOptionSelected() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Tutorial");
        alert.setHeaderText("How to use Book Tracker");
        alert.setContentText("INSERT TUTORIAL HERE LOL");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent()) {
            alert.close();
        }
    }




}