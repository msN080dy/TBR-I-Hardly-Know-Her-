package ca.ucalgary.rebeccaglover.groupprojectui2;

import ca.ucalgary.rebeccaglover.groupprojectui2.objects.CompletedBook;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class MainController {

    private List<CompletedBook> completedBooks = new ArrayList<>();

    private void addCompletedBook() {
        try {
            String title = completedTitle.getText().trim();
            String author = completedAuthor.getText().trim();
            String genre = completedGenre.getText().trim();
            String series = completedSeries.getText().trim();

            String stringRating = completedRating.getText();
            String stringPages = completedNumberOfPages.getText();
            int rating = Integer.parseInt(completedRating.getText().trim());
            int pages = Integer.parseInt(completedNumberOfPages.getText().trim());

            if (title.isEmpty()) {
                errorMessageLabel.setText("Enter a title for your book!");
                successMessageLabel.setText("");
                return;
            }

            if (author.isEmpty()) {
                errorMessageLabel.setText("Enter an author for your book!");
                successMessageLabel.setText("");
                return;
            }

            if (genre.isEmpty()) {
                errorMessageLabel.setText("Enter a genre for your book!");
                successMessageLabel.setText("");
                return;
            }

            if (stringRating.isEmpty()) {
                errorMessageLabel.setText("Enter a rating for your book!");
                successMessageLabel.setText("");
                return;
            }

            if (stringPages.isEmpty()) {
                errorMessageLabel.setText("Enter number of pages for your book!");
                successMessageLabel.setText("");
                return;
            }

            if (rating < 1 || rating > 5) {
                errorMessageLabel.setText("Rating must be between 1 and 5 stars!");
                successMessageLabel.setText("");
                return;
            }

            CompletedBook newBook = new CompletedBook(title, author, genre, series, pages, rating);

            if (completedBooks.contains(newBook)) {
                errorMessageLabel.setText("This book already exists in your completed list!");
                successMessageLabel.setText("");
                return;
            }

            completedBooks.add(newBook);

            updateCompletedBooksView();

            clearCompletedFields();

            successMessageLabel.setText("Book added successfully!");
            errorMessageLabel.setText("");
        } catch (NumberFormatException e) {
            errorMessageLabel.setText("Please enter valid integers for rating and pages.");
            successMessageLabel.setText("");
        }
    }

    private void updateCompletedBooksView() {
        StringBuilder sb = new StringBuilder();
        for (CompletedBook book : completedBooks) {
            sb.append(book.getTitle())
                    .append(" by ")
                    .append(book.getAuthor())
                    .append("\n");
        }
        completedListMenuView.setText(sb.toString());
    }

    private void clearCompletedFields() {
        completedTitle.clear();
        completedAuthor.clear();
        completedGenre.clear();
        completedSeries.clear();
        completedRating.clear();
        completedNumberOfPages.clear();
    }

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
    private Label successMessageLabel;

    @FXML
    private Label errorMessageLabel;

    @FXML
    void addNewBookButtonSelected() {
        if (addCompletedBook.isSelected()) {
            addCompletedBook();
        }
        else if (addTBRBook.isSelected()) {
            errorMessageLabel.setText("TBR book addition not implemented yet");
            successMessageLabel.setText("");
        }
        else {
            errorMessageLabel.setText("Please select either Completed or TBR book type.");
            successMessageLabel.setText("");
        }
    }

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