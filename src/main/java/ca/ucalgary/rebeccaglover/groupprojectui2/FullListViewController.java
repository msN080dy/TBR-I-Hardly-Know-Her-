package ca.ucalgary.rebeccaglover.groupprojectui2;

import ca.ucalgary.rebeccaglover.groupprojectui2.objects.CompletedBook;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.util.List;

public class FullListViewController {

    @FXML
    private TextArea fullListDisplayTextArea;

    @FXML
    private Label successMessagesLabel;

    @FXML
    private Label errorMesagesLabel;

    private List<CompletedBook> completedBooks;
    private List<TBRBook> tbrBooks;

    public void setBookLists(List<CompletedBook> completedBooks, List<TBRBook> tbrBooks) {
        this.completedBooks = completedBooks;
        this.tbrBooks = tbrBooks;
    }

    @FXML
    private void viewFullCompletedButton() {

        fullListDisplayTextArea.clear();

        if (completedBooks.isEmpty()) {
            errorMesagesLabel.setText("You have not added any completed books!");
            successMessagesLabel.setText("");
            return;
        }

        else {
            StringBuilder fullCompleted = new StringBuilder();
            for (CompletedBook book : completedBooks) {
                fullCompleted.append(book.getTitle())
                        .append(" by ")
                        .append(book.getAuthor())
                        .append("\nGenre: ").append(book.getGenre())
                        .append("\nSeries: ").append(book.getSeries())
                        .append("\nPages: ").append(book.getNumberOfPages())
                        .append("\nRating: ").append(book.getPersonalRating()).append("/5")
                        .append("\n\n");
            }

            fullListDisplayTextArea.setText(fullCompleted.toString());

            errorMesagesLabel.setText("");
            successMessagesLabel.setText("Full list has been printed!");
        }

    }

    @FXML
    private void viewFullTBRButton() {

        fullListDisplayTextArea.clear();

        if (tbrBooks.isEmpty()) {
            errorMesagesLabel.setText("You have not added any TBR books!");
            successMessagesLabel.setText("");
            return;
        }

        else {
            StringBuilder fullTBR = new StringBuilder();
            for (TBRBook book : tbrBooks) {
                fullTBR.append(book.getTitle())
                        .append(" by ")
                        .append(book.getAuthor())
                        .append("\nGenre: ").append(book.getGenre())
                        .append("\nSeries: ").append(book.getSeries())
                        .append("\nPages: ").append(book.getNumberOfPages())
                        .append("\nRating: ").append(book.getGoodReadsRating()).append("/5")
                        .append("\n\n");
            }
            fullListDisplayTextArea.setText(fullTBR.toString());

            errorMesagesLabel.setText("");
            successMessagesLabel.setText("Full list has been printed!");
        }

    }

    @FXML
    void quitButtonSelected() {
        Stage stage = (Stage) fullListDisplayTextArea.getScene().getWindow();
        stage.close();
    }


}
