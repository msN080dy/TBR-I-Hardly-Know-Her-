package ca.ucalgary.rebeccaglover.groupprojectui2;

import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class RecommendBookController {

    @FXML
    TextArea recommendedBookTextArea;
    private Data data = new Data();

    public void setData(Data data) {
        this.data = data;
    }

    /**
     * @author Rebecca
     * <p>
     * Allows the user to close the window when that are finished viewing the lists
     */
    @FXML
    void quitButtonSelected() {
        Stage stage = (Stage) recommendedBookTextArea.getScene().getWindow();
        stage.close();
    }

    /**
     * @author Rebecca
     * <p>
     * displays a recommended book to the user by highest rating
     */
    @FXML
    void recommendByHighestRatingButton() {
        recommendedBookTextArea.clear(); //clear text area
        TBRBook book = data.getBookWithHighestGoodReadsRating(); //call data function
        if (book != null) { //display book
            String recommendation = String.format("Highest Rated Recommendation:\n\nTtitle: %s\nAuthor: %s\nGenre: %s\nGoodReads Rating %d/5\nPages: %d",
                    book.getTitle(), book.getAuthor(), book.getGenre(), book.getGoodReadsRating(), book.getNumberOfPages());
            recommendedBookTextArea.setText(recommendation);
        }
    }

    /**
     * @author Rebecca
     * <p>
     * displays a recommended book to the user by lowest number of pages
     */
    @FXML
    void recommendByLowestPageCountButton() {
        recommendedBookTextArea.clear(); //Clear text area
        TBRBook book = data.getBookWithLowestPageCount(); //Call data function
        if (book != null) { //Display book
            String recommendation = String.format("Lowest Page Numbers Recommendation:\n\nTtitle: %s\nAuthor: %s\nGenre: %s\nGoodReads Rating %d/5\nPages: %d",
                    book.getTitle(), book.getAuthor(), book.getGenre(), book.getGoodReadsRating(), book.getNumberOfPages());
            recommendedBookTextArea.setText(recommendation);
        }
    }
}
