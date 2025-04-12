package ca.ucalgary.rebeccaglover.groupprojectui2;

import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class RecommendBookController {

    private Data data = new Data();

    public void setData(Data data) {
        this.data = data;
    }

    @FXML
    TextArea recommendedBookTextArea;

    @FXML
    void quitButtonSelected() {
        Stage stage = (Stage) recommendedBookTextArea.getScene().getWindow();
        stage.close();
    }

    @FXML
    void recommendByHighestRatingButton() {
        recommendedBookTextArea.clear();
        TBRBook book = data.getBookWithHighestGoodReadsRating();
        if (book != null) {
            String recommendation = String.format("Highest Rated Recommendation:\n\nTtitle: %s\nAuthor: %s\nGenre: %s\nGoodReads Rating %d/5\nPages: %d",
                    book.getTitle(), book.getAuthor(), book.getGenre(), book.getGoodReadsRating(), book.getNumberOfPages());
            recommendedBookTextArea.setText(recommendation);
        }
    }

    @FXML
    void recommendByLowestPageCountButton() {
        recommendedBookTextArea.clear();
        TBRBook book = data.getBookWithLowestPageCount();
        if (book != null) {
            String recommendation = String.format("Lowest Page Numbers Recommendation:\n\nTtitle: %s\nAuthor: %s\nGenre: %s\nGoodReads Rating %d/5\nPages: %d",
                    book.getTitle(), book.getAuthor(), book.getGenre(), book.getGoodReadsRating(), book.getNumberOfPages());
            recommendedBookTextArea.setText(recommendation);
        }
    }
}
