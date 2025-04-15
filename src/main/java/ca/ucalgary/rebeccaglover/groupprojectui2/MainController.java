package ca.ucalgary.rebeccaglover.groupprojectui2;

import ca.ucalgary.rebeccaglover.groupprojectui2.Util.FileLoader;
import ca.ucalgary.rebeccaglover.groupprojectui2.Util.FileSaver;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.CompletedBook;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.collections.*;
import javafx.scene.layout.*;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.lang.foreign.SymbolLookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;


public class MainController {

    private Data data = new Data();

    /**
     * @author Rebecca
     *
     * Allows the user to add a TBR book.
     * Takes all information entered in text boxes by the user, converts it to appropriate data types, and saves the book.
     * Displays error messages to ensure that the user enters all relevent forms of data.
     * Dusplays success messege when the book has been stored.
     * When the book has been stored, all the text fields are cleared to allow for ease of use.
     */
    private void addTBRBook() {
        try {
            //CCollect all data from textboxes
            String title = TBRTitle.getText().trim();
            String author = TBRAuthor.getText().trim();
            String genre = TBRGenre.getText().trim();
            String series = TBRSeries.getText().trim();
            String stringRating = TBRRating.getText();
            String stringPages = TBRNumberOfPages.getText();
            int rating = Integer.parseInt(TBRRating.getText().trim());
            int pages = Integer.parseInt(TBRNumberOfPages.getText().trim());

            //Display error messages when data is incorrect or missing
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

            if (series.isEmpty()) {
                errorMessageLabel.setText("Enter a series or N/A for your book!");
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

            TBRBook newTBRBook = new TBRBook(title, author, genre, series, pages, rating);

            if (data.getTBRBooksList().contains(newTBRBook)) {
                errorMessageLabel.setText("This book already exists in your completed list!");
                successMessageLabel.setText("");
                return;
            }

            //Store new book
            data.storeNewTBRBook(newTBRBook);

            //Update summary list
            updateTBRBooksView();

            //Clear all fields
            clearTBRFields();

            //Display success message
            successMessageLabel.setText("Book added successfully!");
            errorMessageLabel.setText("");

        } catch (NumberFormatException e) {
            errorMessageLabel.setText("Please enter valid integers for rating and pages.");
            successMessageLabel.setText("");
        }
    }

    /**
     * @author Rebecca
     *
     * Allows the user to add a completed book.
     * Takes all information entered in text boxes by the user, converts it to appropriate data types, and saves the book.
     * Displays error messages to ensure that the user enters all relevent forms of data.
     * Dusplays success messege when the book has been stored.
     * When the book has been stored, all the text fields are cleared to allow for ease of use.
     */
    private void addCompletedBook() {
        try {
            //Collect all data
            String title = completedTitle.getText().trim();
            String author = completedAuthor.getText().trim();
            String genre = completedGenre.getText().trim();
            String series = completedSeries.getText().trim();
            String stringRating = completedRating.getText();
            String stringPages = completedNumberOfPages.getText();
            int rating = Integer.parseInt(completedRating.getText().trim());
            int pages = Integer.parseInt(completedNumberOfPages.getText().trim());

            //Display error messages if information is missing or incorrect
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

            if (series.isEmpty()) {
                errorMessageLabel.setText("Enter a series or N/A for your book!");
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

            if (data.getcompletedBooksList().contains(newBook)) {
                errorMessageLabel.setText("This book already exists in your completed list!");
                successMessageLabel.setText("");
                return;
            }

            //Store new book
            data.storeNewCompletedBook(newBook);

            //Update summary lists
            updateCompletedBooksView();

            //Clear text boxes
            clearCompletedFields();

            //Set success message
            successMessageLabel.setText("Book added successfully!");
            errorMessageLabel.setText("");

        } catch (NumberFormatException e) {
            errorMessageLabel.setText("Please enter valid integers for rating and pages.");
            successMessageLabel.setText("");
        }
    }

    /**
     * @author Rebecca
     *
     * Updates the summary view of the users Completed books that is displayed in the Main GUI
     * Only shows the title, and the other.
     *
     * All other book information can be viewd in the "View complete lists" button
     */
    private void updateCompletedBooksView() {
        StringBuilder sb = new StringBuilder();
        for (CompletedBook book : data.getcompletedBooksList()) {
            sb.append(book.getTitle())
                    .append(" by ")
                    .append(book.getAuthor())
                    .append("\n");
        }
        completedListMenuView.setText(sb.toString());
    }

    /**
     * @author Rebecca
     *
     * Updates the summary view of the users TBR books that is displayed in the Main GUI
     * Only shows the title, and the other.
     *
     * All other book information can be viewd in the "View complete lists" button
     */
    private void updateTBRBooksView() {
        StringBuilder sb = new StringBuilder();
        for (TBRBook book : data.getTBRBooksList()) {
            sb.append(book.getTitle())
                    .append(" by ")
                    .append(book.getAuthor())
                    .append("\n");
        }
        TBRListMenuView.setText(sb.toString());
    }

    /**
     * @author Rebecca
     *
     * used to clear all of the TBR text fields of information entered by the user.
     */
    private void clearTBRFields() {
        TBRTitle.clear();
        TBRAuthor.clear();
        TBRGenre.clear();
        TBRSeries.clear();
        TBRRating.clear();
        TBRNumberOfPages.clear();
    }

    /**
     * @author Rebecca
     *
     * used to clear all of the Completed
     * text fields of information entered by the user.
     */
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
    private Label startLabel;

    @FXML
    private PieChart bookAnalyticsChart;

    /**
     * @author Rebecca
     *
     * Opens the Veiw Full Collections window to allow the user to view their stored books with all the books information displayed.
     * Displays error messages when the user has not stored any books.
     * Sets the title of the pop-up window to make
     *
     * @throws IOException catches file errors
     */
    @FXML
    private void ViewFullCollectionsButton() throws IOException {

        if (data.getcompletedBooksList().isEmpty() && data.getTBRBooksList().isEmpty()) { //Error message
            errorMessageLabel.setText("TBR and Completed are both empty! Add books before viewing lists.");
            successMessageLabel.setText("");
            return;
        }
        else {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("FullListView.fxml")); //Load FXML
            Parent root = loader.load();

            FullListViewController controller = loader.getController();
            controller.setBookLists(data.getcompletedBooksList(), data.getTBRBooksList());

            Stage stage = new Stage();
            stage.setTitle("Full Book Collections"); //Set title
            stage.setScene(new Scene(root));
            stage.show(); //Show new stage
        }
    }

    /**
     * @author Rebecca
     *
     * Opens the Recommend Book window to allow the user to receive a book recomendation based on highest rating ot lowest number of pages.
     * Displays error messages when the user has not stored any books.
     * Sets the title of the pop-up window
     *
     * @throws IOException catches file errors
     */
    @FXML
    private void recommendBookButton() throws IOException {
        if (data.getTBRBooksList().isEmpty()) { //Error message
            errorMessageLabel.setText("TBR is empty! A recommendation is not available at this time. ");
            successMessageLabel.setText("");
        }
        else {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("recommendBook.fxml")); //Load the correct FXML
            Parent root = loader.load();

            RecommendBookController controller = loader.getController();
            controller.setData(data);

            Stage stage = new Stage();
            stage.setTitle("Book Recommendations"); //Set title
            stage.setScene(new Scene(root));
            stage.show(); //Show new stage

        }
    }

    /**
     * @author Rebecca
     *
     * Opens the ArrangeBooks window to allow the user to view their stored data and arrange it by different factors.
     * Displays error messages when the user has not stored any books.
     * Sets the title of the pop-up window to make
     *
     * @throws IOException catches file errors
     */
    @FXML
    void arrangeBooksButtonSelected() throws IOException {
        if (data.getTBRBooksList().isEmpty() && data.getcompletedBooksList().isEmpty()) {
            errorMessageLabel.setText("You haven't added any books! "); //Set error message
            successMessageLabel.setText("");
        }
        else {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ArrangeBooks.fxml")); //load the correct FXML
            Parent root = loader.load();

            ArrangeBooksController controller = loader.getController();
            controller.setData(data);

            Stage stage = new Stage();
            stage.setTitle("Arrange Books"); //set title
            stage.setScene(new Scene(root));
            stage.show(); //Show new stage

        }
    }


    /**
     * @author Rebecca
     *
     * Used when the "add new book" button is selected.
     *
     * Makes sure that the user has only seleceted one of "TBR" or "COMPLETED" before attempting to add a book.
     * Calls the addBook functions to store the books with the infromation provided by the user.
     */
    @FXML
    void addNewBookButtonSelected() {
        if (addCompletedBook.isSelected() && !addTBRBook.isSelected()) { //add a completed book when only "completed" is selected
            addCompletedBook();
        }
        else if (addTBRBook.isSelected() && !addCompletedBook.isSelected()) { //add a TBR book when only "TBR" is selected
            addTBRBook();
        }
        else if (addTBRBook.isSelected() && addCompletedBook.isSelected()) { //Error message when both buttons are selected
            errorMessageLabel.setText("You can't add 2 books at once! Select only one book type!");
            successMessageLabel.setText("");
        }
        else { //Error message when no button is selected
            errorMessageLabel.setText("Please select either Completed or TBR book type.");
            successMessageLabel.setText("");
        }
    }

    /**
     * @author Rebecca
     *
     * Quit button
     *
     * Allows the user to close main window.
     * Pop-up alert asks for user confirmation before closing the window
     * Makes sure the user is aware that any unsaved data will be lost, and encourages them to save thier changes before closing program.
     */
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


    /**
     * @author Rebecca
     *
     * Information acceess menu option
     * Allows the user to view information such as authors, purpose, version number, and contact information for each author.
     * Pop-up alert that allows a user to view to the information then close the window when they are done.
     */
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

    /**
     * @author Aanya + Rebbecca
     * Tutorial. Access through pressing help in the menu bar, and then tutorial
     * provides basic guidance to the user on how to use the software
     * explains adding books, recomendations, arranging them, seeking about info, and more
     */
    @FXML
    void tutorialMenuOptionSelected() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Tutorial"); //title
        alert.setHeaderText("How to use Book Tracker"); //header
        alert.setContentText("""
                To add a new book, select the bubble for either completed or TBR before filling in the respective info\n
                To load or save, click file in the menu bar before selecting a csv file to perform the action\n
                To view about information, click help in the menu bar and then about\n
                To arrange, you press the button and select either rating, pages, author, genre for both lists\n
                The reccomend button can also recommend by lowest page number or highest goodreads rating\n
                Use this program to store books you've read and your TBR!""");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent()) {
            alert.close();
        }
    }

    //Create a new stage for the popup window
    private Stage optionPopup;

    /**
     * @author Kaye
     * @param event
     * This method displays a pie chart showing the composition of genres in the user's lists
     */
    @FXML
    void onAnalyticsButtonClick(ActionEvent event) {
        //If either list is empty, then the program will notify the user and no window will show up
        if (data.getcompletedBooksList().isEmpty() && data.getTBRBooksList().isEmpty()) {
            errorMessageLabel.setText("TBR and Completed lists are empty! Please enter a new book");
            successMessageLabel.setText("");
            //Otherwise, a new window will pop up with buttons to show data for either list
        } else {
            //New window
            optionPopup = new Stage();
            VBox popupVBox = new VBox(15);
            popupVBox.setStyle("-fx-background-color: #ffc0cb");
            //Header asking the user which list they'd like to see analytics for
            Label header = new Label("See analytics for which list?");
            header.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #770737");
            //Create new buttons for completed and analytics lists
            Button completedAnalytics = new Button("Completed List");
            Button tbrAnalytics = new Button("TBR List");
            //Center the elements in the VBox
            popupVBox.setAlignment(Pos.CENTER);
            //Add elements to VBox
            popupVBox.getChildren().addAll(header, completedAnalytics, tbrAnalytics);
            Scene popupScene = new Scene(popupVBox, 200, 150);
            optionPopup.setScene(popupScene);
            optionPopup.setTitle("");
            optionPopup.show(); //Show the window

            // Event handling for when the user clicks the TBR button
            tbrAnalytics.setOnAction(e -> {
                startLabel.setText("");
                //Get a HashMap of genre data by using getGenreAnalytics (option 2 means looking at the TBR list for the data)
                HashMap<String, Integer> analyticsList = data.getGenreAnalytics(2);
                //Create an arrayList that will make up the data contained in the pie chart
                ObservableList<PieChart.Data> analyticsData = FXCollections.observableArrayList();
                //loop through the keys in the analytics list (each key is a different genre, where the value is the number of books in that genre)
                for (String i : analyticsList.keySet()) {
                    //Add the data into the ArrayList by genre and number of books
                    analyticsData.add(new PieChart.Data(i, analyticsList.get(i)));
                }
                //Add the data into the pie chart
                bookAnalyticsChart.setData(analyticsData);
                bookAnalyticsChart.setTitle("TBR Book Analytics");
                //Make the pie chart visible
                bookAnalyticsChart.setVisible(true);
            });
            //Event handling for when the user clicks on the completed books button
            //The process is exactly the same as for TBR, except it's with the completed books information
            completedAnalytics.setOnAction(e -> {
                startLabel.setText("");
                HashMap<String, Integer> analyticsList = data.getGenreAnalytics(1);
                ObservableList<PieChart.Data> analyticsData = FXCollections.observableArrayList();
                for (String i : analyticsList.keySet()) {
                    analyticsData.add(new PieChart.Data(i, analyticsList.get(i)));
                }
                bookAnalyticsChart.setData(analyticsData);
                bookAnalyticsChart.setTitle("Completed Book Analytics");
                bookAnalyticsChart.setVisible(true);
            });
        }
    }

    private Stage bookEntryPopup;

    /**
     * @author Kaye
     * @param event
     * This method allows the user to move a book from TBR to Completed
     */
    @FXML
    void onMoveBookButtonClick (ActionEvent event) {
        //If both lists are empty, the program will notify the user
        if (data.getcompletedBooksList().isEmpty() && data.getTBRBooksList().isEmpty()) {
            errorMessageLabel.setText("Completed and TBR lists are empty! Please enter new data");
            successMessageLabel.setText("");
            //If just the TBR list is empty, there is no book to move, so the program will also notify the user of this
        }else if (data.getTBRBooksList().isEmpty()) {
            errorMessageLabel.setText("There are no books to move! TBR list is empty");
            successMessageLabel.setText("");
            //Otherwise, a popup will open, allowing the user to enter the title of the book they'd like to move
        }else {
            //New window
            bookEntryPopup = new Stage();
            VBox popupVBox = new VBox(15);
            popupVBox.setStyle("-fx-background-color: #ffc0cb");
            //Header asking the user which book they'd like to move
            Label header = new Label("Which book would you like to move?");
            header.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #770737");
            //Create new TextFields and set prompt text so the user knows which text fields they need to enter title/new rating
            TextField moveBookEntry = new TextField();
            moveBookEntry.setPromptText("Enter book title");
            TextField moveBookNewRating = new TextField();
            //The user will have to enter a new personal rating now that they've completed the book
            moveBookNewRating.setPromptText("Enter new personal rating");
            moveBookEntry.setMaxWidth(200);
            moveBookNewRating.setMaxWidth(200);
            //Create a button so the user can confirm that they want to move the book
            Button moveButton = new Button("Move Book");
            //Set alignment of text field and button elements and add them to the VBox
            popupVBox.setAlignment(Pos.CENTER);
            popupVBox.getChildren().addAll(header, moveBookEntry, moveBookNewRating, moveButton);
            Scene popupScene = new Scene(popupVBox, 350, 150);
            bookEntryPopup.setScene(popupScene);
            bookEntryPopup.setTitle("");
            bookEntryPopup.show(); //Show the popup

            //Set an actionEvent for when the user clicks the move book button
            moveButton.setOnAction(e -> {
                //Get the title from what the user entered
                String title = moveBookEntry.getText();
                //Initialize this variable to keep track of whether the book was found in the TBR list
                TBRBook bookToMove = null;
                //Loop through each book in the TBR list
                for (TBRBook book : data.getTBRBooksList()) {
                    //If the user entry matches any of the titles in the list, set that book as the bookToMove and break out of the loop
                    if (book.getTitle().equalsIgnoreCase(title)) {
                        bookToMove = book;
                        break;
                    }
                }

                //Otherwise, if the loop ends and no matching book is found, the program will notify the user that the title wasn't found in the TBR list
                if (bookToMove == null) {
                    errorMessageLabel.setText("It appears that " + title + " wasn't in TBR.");
                    successMessageLabel.setText("");
                    return;
                }

                //Initialize personal rating variable
                int personalRating;

                //Use a try-catch block to prevent the program from crashing when the user enters a non-integer for the new rating
                try {
                    //Extract integer data from text field
                    personalRating = Integer.parseInt(moveBookNewRating.getText().trim());
                    //If the personal rating isn't between 1-5, the program will mark it as invalid and notify the user
                    if (personalRating < 1 || personalRating > 5) {
                        errorMessageLabel.setText("Please enter a rating from 1-5");
                        successMessageLabel.setText("");
                    }else {
                        //Otherwise, create a new completed book object using the book's TBR data, replacing the GoodReads rating with the new perosonal rating
                        CompletedBook completedBook = new CompletedBook(
                                bookToMove.getTitle(),
                                bookToMove.getAuthor(),
                                bookToMove.getGenre(),
                                bookToMove.getAuthor(),
                                bookToMove.getNumberOfPages(),
                                personalRating
                        );
                        //Store the new completed book and update the list displays
                        data.storeNewCompletedBook(completedBook);
                        //Remove the book from the TBR list
                        data.removeTBRBook(bookToMove);
                        updateCompletedBooksView();
                        updateTBRBooksView();

                        //Notify the user that the book was successfully moved
                        successMessageLabel.setText(completedBook.getTitle() + " has been moved to your Completed List!");
                        errorMessageLabel.setText("");
                    }
                    //If the program can't convert the input into an integer, notify the user to enter a valid integer
                } catch (NumberFormatException exception) {
                    errorMessageLabel.setText("Please enter integer for new rating");
                    successMessageLabel.setText("");
                }
            });
        }
    }

    /**
     * @author Aanya
     * This will take in the data and save it into a file so that the loader can read it later
     * It calls the filesaver class.
     */
    @FXML
    void saveFile(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Find file to save to");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Comma Seperated Value", "*.csv")); //the file must be a .csv file
        fileChooser.setInitialDirectory(new File("."));
        fileChooser.setInitialFileName("data.csv");
        File fileName = fileChooser.showOpenDialog(new Stage());
        if (fileName == null) { //if the user doesnt pick a file
            errorMessageLabel.setText("no file picked");
            successMessageLabel.setText("");
        } else {
            successMessageLabel.setText("File picked: " + fileName); //if they do pick a file
            errorMessageLabel.setText("");
            FileSaver.save(fileName,this.data); //calls the writer
            successMessageLabel.setText("saved to file!");
            errorMessageLabel.setText("");
        }

    }

    /**
     * @author Aanya
     * Load fucntion. it reads through a given file and saves the data so the user can access it
     * This load function takes no arguments and instead gets the file name from the user first
     */
    @FXML
    void loadFile(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Find file to save to");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Comma Seperated Value", "*.csv")); //the file must be a .csv file
        fileChooser.setInitialDirectory(new File("."));
        fileChooser.setInitialFileName("data.csv");
        File fileName = fileChooser.showOpenDialog(new Stage());
        if (fileName == null) { //if the user doesnt pick a file
            errorMessageLabel.setText("no file picked");
            successMessageLabel.setText("");
        } else {
            successMessageLabel.setText("File picked: " + fileName); //if they do pick a file
            errorMessageLabel.setText("");
            Data newData = FileLoader.load(fileName); //calls the writer
            this.data = newData;
            updateTBRBooksView(); //updates always on display
            updateCompletedBooksView(); //updates always on display
            successMessageLabel.setText("loaded from file!");
            errorMessageLabel.setText("");
        }

    }

    /**
     * @author Aanya
     * Load fucntion. it reads through a given file and saves the data so the user can access it
     * This is the load fuction that takes in a file. its primary use is when there is a command line argument
     */
    public void loadFile(File fileName){
        if (fileName == null) { //if the user doesnt pick a file
            errorMessageLabel.setText("no file picked");
            successMessageLabel.setText("");
        } else {
            successMessageLabel.setText("File picked: " + fileName); //if they do pick a file
            errorMessageLabel.setText("");
            Data newData = FileLoader.load(fileName); //calls the writer
            this.data = newData; //adds new data to the current code
            updateTBRBooksView(); //updates always on display
            updateCompletedBooksView(); //updates always on display
            successMessageLabel.setText("loaded from file!");
            errorMessageLabel.setText("");
        }

    }

    /**
     * Author: Aanya
     *
     * This method allows the user to change the rating of a book previously entered.
     * First, it loops through all entered books, looking for a match, if there is none, the code asks for a new title
     * Then, the code gets the new rating for the book, replacing the old rating index with the new one
     * Lastly, the code outputs a message that tells the user that the rating has been changed
     */
    @FXML
    void changeRatingOfBook(ActionEvent event) {
        bookEntryPopup = new Stage();
        VBox popupVBox = new VBox(15);
        popupVBox.setStyle("-fx-background-color: #ffc0cb"); //sets background color of the new stage
        Label header = new Label("Whose Rating do you Want to Change?");
        header.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #770737");
        TextField book = new TextField(); //where the book title is entered
        TextField newRating = new TextField(); //where the new rating is entered
        book.setPromptText("Enter Book Title"); //prompts in the text box
        newRating.setPromptText("Enter New Book Rating"); //prompts in the text box
        book.setMaxWidth(200);
        newRating.setMaxWidth(200);
        Button button = new Button("Change Rating"); //button that triggeres the code
        popupVBox.setAlignment(Pos.CENTER);
        popupVBox.getChildren().addAll(header, book,newRating,button);
        Scene popupScene = new Scene(popupVBox, 350, 150);
        bookEntryPopup.setScene(popupScene);
        bookEntryPopup.setTitle("Change Rating");
        bookEntryPopup.show();

        button.setOnAction(e -> {
            int rating = 6; //starts at six so if unedited, it will be invalid
            try {
                 rating = Integer.parseInt(newRating.getText()); //makes sure its a number
            } catch (NumberFormatException a) {
                errorMessageLabel.setText("Rating must be a number");
                successMessageLabel.setText("");
            }
            if (newRating.getText() == null || book.getText() == null || newRating.getText() == "" || book.getText() == "") {
                errorMessageLabel.setText("please enter valid info"); //makes sure something is entered
                successMessageLabel.setText("");

            }else if (rating>5 || rating<0) {
                errorMessageLabel.setText("Rating must be between 0-5"); //makes sure the rating is a valid number
                successMessageLabel.setText("");

            }else { //if all the checks are passed:
                CompletedBook bookToUpdate = null;
                String title = book.getText();
                for (CompletedBook newbook : data.getcompletedBooksList()) {
                    if (newbook.getTitle().equalsIgnoreCase(title)) {
                        bookToUpdate = newbook;
                        break;
                    }
                }

                if (bookToUpdate == null) { //if the book doesnt already exist
                    errorMessageLabel.setText("It looks like " + title + " isn't in your completed book list");
                    successMessageLabel.setText("");
                    return;
                }
                bookToUpdate.setPersonalRating(rating); //change old rating to new rating
                successMessageLabel.setText("Rating updated successfully!");
                errorMessageLabel.setText("");
                updateCompletedBooksView(); //updates the always on display
                bookEntryPopup.close(); //closes the pop up
            }
    });
    }

    /**
     * @author Kaye
     * @param event
     * This method opens a popup when the user clicks the button, asking for the user to enter an author to search for
     * The user would then click either the Completed or TBR button to pick which list they'd like to search through
     */
    @FXML
    void searchByAuthor(ActionEvent event) {
        //If either list is empty, the popup will not show and the program will tell the user to enter new data
        if (data.getTBRBooksList().isEmpty() && data.getcompletedBooksList().isEmpty()) {
            errorMessageLabel.setText("There are no books in TBR and Completed. Please enter new data");
            successMessageLabel.setText("");
            //Otherwise, open up a window that prompts the user to enter an author
        }else {
            Stage resultStage = new Stage();
            VBox popupVBox = new VBox(15);
            popupVBox.setStyle("-fx-background-color: #ffc0cb");
            Label header = new Label("Which author are you looking for?");
            header.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #770737");
            //TextField where the user enters the author name
            TextField authorField = new TextField();
            authorField.setPromptText("Enter author's name");//Set prompt text so the user knows what to enter in the box
            Label listOption = new Label("Select the list you'd like to check");
            authorField.setMaxWidth(200);
            //Completed and TBR button
            Button completedButton = new Button("Completed");
            Button tbrButton = new Button("TBR");
            //Center all the elements
            popupVBox.setAlignment(Pos.CENTER);
            //Add all elements to the VBox
            popupVBox.getChildren().addAll(header, authorField, listOption, completedButton, tbrButton);
            //Set dimensions of scene
            Scene popupScene = new Scene(popupVBox, 350, 200);
            resultStage.setScene(popupScene);
            resultStage.setTitle("");
            //Show the window
            resultStage.show();

            //Set up an actionEvent for when the user presses the completed button
            completedButton.setOnAction(event1 -> {
                //Get a string from the textField
                String author = authorField.getText();
                //Build a new string to display the data
                StringBuilder listByAuthor = new StringBuilder(String.format("%-30s %-25s %-20s %-20s %-20s %-20s\n" +
                                "-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------\n",
                        "Title", "Author", "Genre", "Series", "Pages", "Personal Rating"));
                //If the completed books list is empty, notify the user
                if (data.getcompletedBooksList().isEmpty()) {
                    errorMessageLabel.setText("It appears there are no books in Completed");
                    successMessageLabel.setText("");
                } else {
                    //Otherwise, loop through each element in the completed books list
                    for (CompletedBook completedBook : data.getcompletedBooksList()) {
                        //Compare the author attribute with the user input, ignoring case
                        if (completedBook.getAuthor().equalsIgnoreCase(author)) {
                            //If the user input matches, add the data for the book into the display string
                            listByAuthor.append(String.format("%-30s %-25s %-20s %-20s %-20d %-20d%n",
                                    completedBook.getTitle(),
                                    completedBook.getAuthor(),
                                    completedBook.getSeries(),
                                    completedBook.getGenre(),
                                    completedBook.getNumberOfPages(),
                                    completedBook.getPersonalRating()));
                        }
                    }
                    //Then, open a new window to display the list of books by the inputted author
                    Stage resultStageCompleted = new Stage();
                    VBox popupAuthor = new VBox(15);
                    popupAuthor.setStyle("-fx-background-color: #ffc0cb");
                    TextArea resultBox = new TextArea(listByAuthor.toString());//Convert StringBuilder to String
                    resultBox.setEditable(false);//Prevent user from editing the textbox
                    resultBox.setMaxWidth(500);
                    resultBox.setMaxHeight(200);
                    resultBox.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 13px");
                    popupAuthor.setAlignment(Pos.CENTER);
                    popupAuthor.getChildren().add(resultBox);
                    Scene resultScene = new Scene(popupAuthor, 500, 200);
                    resultStageCompleted.setScene(resultScene);
                    resultStageCompleted.setTitle("Completed Books by " + author);
                    resultStageCompleted.show();//Show the window
                }
            });
            //Set up an ActionEvent for when the user clicks the TBR button
            //The process is exactly the same for the completed books button
            tbrButton.setOnAction(event1 -> {
                String author = authorField.getText();
                StringBuilder listByAuthor = new StringBuilder(String.format("%-30s %-25s %-20s %-20s %-20s %-20s\n" +
                                "-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------\n",
                        "Title", "Author", "Genre", "Series", "Pages", "GoodReads Rating"));
                if (data.getTBRBooksList().isEmpty()) {
                    errorMessageLabel.setText("It appears there are no books in TBR");
                    successMessageLabel.setText("");
                } else {
                    for (TBRBook tbrBook : data.getTBRBooksList()) {
                        //Compare the author attribute with the user input, ignoring case
                        if (tbrBook.getAuthor().equalsIgnoreCase(author)) {
                            listByAuthor.append(String.format("%-30s %-25s %-20s %-20s %-20d %-20d%n",
                                    tbrBook.getTitle(),
                                    tbrBook.getAuthor(),
                                    tbrBook.getSeries(),
                                    tbrBook.getGenre(),
                                    tbrBook.getNumberOfPages(),
                                    tbrBook.getGoodReadsRating()));
                        }
                    }
                    Stage resultStageTBR = new Stage();
                    VBox popupAuthor = new VBox(15);
                    popupAuthor.setStyle("-fx-background-color: #ffc0cb");
                    TextArea resultBox = new TextArea(listByAuthor.toString());
                    resultBox.setEditable(false);
                    resultBox.setMaxWidth(500);
                    resultBox.setMaxHeight(200);
                    resultBox.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 13px");
                    popupAuthor.setAlignment(Pos.CENTER);
                    popupAuthor.getChildren().add(resultBox);
                    Scene resultScene = new Scene(popupAuthor, 500, 200);
                    resultStageTBR.setScene(resultScene);
                    resultStageTBR.setTitle("TBR Books by " + author);
                    resultStageTBR.show();
                }
            });
        }
    }


}