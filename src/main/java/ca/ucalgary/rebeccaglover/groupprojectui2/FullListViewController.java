package ca.ucalgary.rebeccaglover.groupprojectui2;

import ca.ucalgary.rebeccaglover.groupprojectui2.objects.CompletedBook;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.util.List;

/**
 * @author Rebecca
 * <p>
 * Controller for the pop-up window that allos a user to view their full completed list or full TBR list.
 * <p>
 * Main purpose is to give the user a more detailed view of thier stored data.
 */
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

    /**
     * @author Rebecca
     * <p>
     * When the user uses the "view full completed" button
     * Format a list of all the Completed books the user has recorded.
     * List includes all information about the book, series, genre, author, rating and number of pages.
     * <p>
     * If the user has not added any books to their completed books, an error message is displayed to them.
     */
    @FXML
    private void viewFullCompletedButton() {

        fullListDisplayTextArea.clear(); //Clear the text area

        if (completedBooks.isEmpty()) { //display error message if the user hasnt added any books to completed.
            errorMesagesLabel.setText("You have not added any completed books!");
            successMessagesLabel.setText("");
            return;
        } else { //Display list of completed books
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

            //Set the display
            fullListDisplayTextArea.setText(fullCompleted.toString());

            //Set the error/success message
            errorMesagesLabel.setText("");
            successMessagesLabel.setText("Full list has been printed!");
        }

    }

    /**
     * @author Rebecca
     * <p>
     * When the user uses the "view full TBR" button
     * Format a list of all the TBR books the user has recorded.
     * List includes all information about the book, series, genre, author, rating and number of pages.
     * <p>
     * If the user has not added any books to their TBR books, an error message is displayed to them.
     */
    @FXML
    private void viewFullTBRButton() {

        fullListDisplayTextArea.clear(); //Clear the display area

        if (tbrBooks.isEmpty()) { //If the user has not added any books to TBR, an error message is displayed
            errorMesagesLabel.setText("You have not added any TBR books!");
            successMessagesLabel.setText("");
            return;
        } else { //Format the list of TBR books including all relevent information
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

            //Display list
            fullListDisplayTextArea.setText(fullTBR.toString());

            //Set error message/success message
            errorMesagesLabel.setText("");
            successMessagesLabel.setText("Full list has been printed!");
        }

    }

    /**
     * @author Rebecca
     * <p>
     * Allows the user to close the window when that are finished viewing the lists
     */
    @FXML
    void quitButtonSelected() {
        Stage stage = (Stage) fullListDisplayTextArea.getScene().getWindow();
        stage.close();
    }


}
