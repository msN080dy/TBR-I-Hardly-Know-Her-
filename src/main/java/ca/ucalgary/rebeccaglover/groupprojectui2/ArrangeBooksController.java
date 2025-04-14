package ca.ucalgary.rebeccaglover.groupprojectui2;

import ca.ucalgary.rebeccaglover.groupprojectui2.objects.CompletedBook;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.util.Comparator;
import java.util.List;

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

    private <T> void sortAndDisplayBooks(List<T> books, Comparator<T> comparator, String ascendingTitle, String descendingTitle) {
        if (books.isEmpty()) {
            errorMessageLabel.setText("No books to display!");
            successMessageLabel.setText("");

            ascendingTextArea.setText("No books to display...");
            descendingTextArea.setText("No books to display...");
            return;
        }

        books.sort(comparator);
        ascendingTextArea.setText(data.formatBooksForDisplay(books, ascendingTitle));

        books.sort(comparator.reversed());
        descendingTextArea.setText(data.formatBooksForDisplay(books, descendingTitle));
    }

    @FXML
    void quitButtonSelected() {
        Stage stage = (Stage) ascendingTextArea.getScene().getWindow();
        stage.close();
    }

    @FXML
    void completedRatingButton() {
        sortAndDisplayBooks(data.getcompletedBooksList(), Comparator.comparingInt(CompletedBook::getPersonalRating).reversed(),
                "Completed Books by Rating (Highest to Lowest)", "Completed Books by Rating (Lowest to Highest");

    }

    @FXML
    void completedPagesButton() {
        sortAndDisplayBooks(data.getcompletedBooksList(), Comparator.comparingInt(CompletedBook::getNumberOfPages),
                "Completed Books by Pages (Shortest to Longest)", "Completed Books by Pages (Longest to Shortest)");

    }

    @FXML
    void completedAuthorButton() {
        sortAndDisplayBooks(data.getcompletedBooksList(), Comparator.comparing(CompletedBook::getAuthor),
                "Completed Books by Author (A-Z)", "Completed Books by Author (Z-A)");

    }

    @FXML
    void completedGenreButton() {
        sortAndDisplayBooks(data.getcompletedBooksList(), Comparator.comparing(CompletedBook::getGenre),
                "Completed Books by Genre (A-Z)", "Completed Books by Author (Z-A)");

    }

    @FXML
    void TBRRatingButton() {
        sortAndDisplayBooks(data.getTBRBooksList(), Comparator.comparingInt(TBRBook::getGoodReadsRating).reversed(),
                "TBR Books by Rating (Highest to Lowest)", "TBR Books by Rating (Lowest to Highest)");

    }

    @FXML
    void TBRPagesButton() {
        sortAndDisplayBooks(data.getTBRBooksList(), Comparator.comparingInt(TBRBook::getNumberOfPages),
                "TBR Books by Pages (Shortest to Longest)", "TBR Books by Pages (Longest to Shortest)");

    }

    @FXML
    void TBRAuthorButton() {
        sortAndDisplayBooks(data.getTBRBooksList(), Comparator.comparing(TBRBook::getAuthor),
                "TBR Books by Author (A-Z)", "TBR Books by Author (Z-A)");
    }

    @FXML
    void TBRGenreButton() {
        sortAndDisplayBooks(data.getTBRBooksList(), Comparator.comparing(TBRBook::getGenre),
                "TBR Books by Genre (A-Z)", "TBR Books by Genre (Z-A)");
    }


}
