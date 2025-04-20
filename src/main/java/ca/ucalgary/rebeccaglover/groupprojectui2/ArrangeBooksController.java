package ca.ucalgary.rebeccaglover.groupprojectui2;

import ca.ucalgary.rebeccaglover.groupprojectui2.comparators.BookGenreComparator;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.Book;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.CompletedBook;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


/**
 * @author Rebecca Glover
 *
 * This is the controller for the window that arranges the full book lists.
 *
 * Allows the user to view the data in alphabetical and numerical order
 */
public class ArrangeBooksController {

    @FXML
    TextArea ascendingTextArea;

    @FXML
    TextArea descendingTextArea;

    @FXML
    Label errorMessageLabel;

    @FXML
    Label successMessageLabel;

    private Data data;

    public void setData(Data data) {
        this.data = data;
    }

    /**
     * Sorts the list of books using the provided comparator and displays them in the text areas.
     * Displays both in ascending order and descending order.
     * If the list is empty, an error message is displayed.
     *
     * @param books The list of books to be sorted
     * @param comparator the comparator used for sorting the books
     * @param ascendingTitle the title that is displayed above the ascending list
     * @param descendingTitle the title that is displayed above the descending list
     * @param <T> the type of Object in the books list
     */
    private <T> void sortAndDisplayBooks(List<T> books, Comparator<T> comparator, String ascendingTitle, String descendingTitle) {
        if (books.isEmpty()) { //Error message displayed if the book list is empty
            errorMessageLabel.setText("No books to display!");
            successMessageLabel.setText("");

            ascendingTextArea.setText("No books to display...");
            descendingTextArea.setText("No books to display...");
            return;
        }

        //Sort books in ascending order
        books.sort(comparator);
        ascendingTextArea.setText(data.formatBooksForDisplay(books, ascendingTitle));
        //Sort books in descending order
        books.sort(comparator.reversed());
        descendingTextArea.setText(data.formatBooksForDisplay(books, descendingTitle));
    }

    private <T> void sortAndDisplayCompBooksGenre(List<CompletedBook> books, String ascendingTitle, String descendingTitle) {
        if (books.isEmpty()) { //Error message displayed if the book list is empty
            errorMessageLabel.setText("No books to display!");
            successMessageLabel.setText("");

            ascendingTextArea.setText("No books to display...");
            descendingTextArea.setText("No books to display...");
            return;
        }

        //Sort books in ascending order
        books.sort(new BookGenreComparator());
        ascendingTextArea.setText(data.formatBooksForDisplay(books, ascendingTitle));
        //Sort books in descending order
        books.sort(new BookGenreComparator().reversed());
        descendingTextArea.setText(data.formatBooksForDisplay(books, descendingTitle));
    }

    private <T> void sortAndDisplayTBRBooksGenre(List<TBRBook> books, String ascendingTitle, String descendingTitle) {
        if (books.isEmpty()) { //Error message displayed if the book list is empty
            errorMessageLabel.setText("No books to display!");
            successMessageLabel.setText("");

            ascendingTextArea.setText("No books to display...");
            descendingTextArea.setText("No books to display...");
            return;
        }

        //Sort books in ascending order
        books.sort(new BookGenreComparator());
        ascendingTextArea.setText(data.formatBooksForDisplay(books, ascendingTitle));
        //Sort books in descending order
        books.sort(new BookGenreComparator().reversed());
        descendingTextArea.setText(data.formatBooksForDisplay(books, descendingTitle));
    }

    /**
     * Allows the user to close the window when they are done with viewing the lisrs
     */
    @FXML
    void quitButtonSelected() {
        Stage stage = (Stage) ascendingTextArea.getScene().getWindow();
        stage.close();
    }



    /**
     * @author Rebecca
     *
     * Used for displaying the completed list in numerical order by rating
     */
    @FXML
    void completedRatingButton() {
        sortAndDisplayBooks(data.getcompletedBooksList(), Comparator.comparingInt(CompletedBook::getPersonalRating).reversed(),
                "Completed Books by Rating (Highest to Lowest)", "Completed Books by Rating (Lowest to Highest");

    }


    /**
     * @author Rebecca
     *
     * Used for displaying the completed list in numerical order by number of pages
     */
    @FXML
    void completedPagesButton() {
        sortAndDisplayBooks(data.getcompletedBooksList(), Comparator.comparingInt(CompletedBook::getNumberOfPages),
                "Completed Books by Pages (Shortest to Longest)", "Completed Books by Pages (Longest to Shortest)");

    }


    /**
     * @author Rebecca
     *
     * Used for displaying the completed list in alphabetical order by author
     */
    @FXML
    void completedAuthorButton() {
        sortAndDisplayBooks(data.getcompletedBooksList(), Comparator.comparing(CompletedBook::getAuthor),
                "Completed Books by Author (A-Z)", "Completed Books by Author (Z-A)");

    }

    /**
     * @author Rebecca
     *
     * Used for displaying the completed list in alphabetical order by genre
     */
    @FXML
    void completedGenreButton() {
        sortAndDisplayCompBooksGenre(data.getcompletedBooksList(),
                "Completed Books by Genre (A-Z)", "Completed Books by Author (Z-A)");

    }

    /**
     * @author: Rebecca
     *
     *  Used for displaying the TBR list in numerical order by rating
     *
     *  */
    @FXML
    void TBRRatingButton() {
        sortAndDisplayBooks(data.getTBRBooksList(), Comparator.comparingInt(TBRBook::getGoodReadsRating).reversed(),
                "TBR Books by Rating (Highest to Lowest)", "TBR Books by Rating (Lowest to Highest)");

    }

    /**
     * @author: Rebecca
     *
     *  Used for displaying the TBR list  in numerical order by number of pages
     */
    @FXML
    void TBRPagesButton() {
        sortAndDisplayBooks(data.getTBRBooksList(), Comparator.comparingInt(TBRBook::getNumberOfPages),
                "TBR Books by Pages (Shortest to Longest)", "TBR Books by Pages (Longest to Shortest)");

    }

    /**
     * @author: Rebecca
     *
     *  Used for displaying the TBR list  in alphabetical order by author
     */
    @FXML
    void TBRAuthorButton() {
        sortAndDisplayBooks(data.getTBRBooksList(), Comparator.comparing(TBRBook::getAuthor),
                "TBR Books by Author (A-Z)", "TBR Books by Author (Z-A)");
    }

    /**
     * @author: Rebecca
     *
     *  Used for displaying the TBR list  in alphabetical order by genre
     */
    @FXML
    void TBRGenreButton() {
        sortAndDisplayTBRBooksGenre(data.getTBRBooksList(),
                "TBR Books by Genre (A-Z)", "TBR Books by Genre (Z-A)");
    }


}
