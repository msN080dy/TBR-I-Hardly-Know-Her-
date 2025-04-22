# TBR? I Hardly Know Her!

A book/reading tracker for completed and TBR books.

## Authors and Version

authors: Aanya Ahmed, Kaye Bayansan, Rebecca Glover

Rebecca: rebecca.glover@ucalgary.ca \
Aanya: Aanya.ahemd@ucalgary.ca \
Kaye: kaye.bayansan@ucalgary.ca

Version: 2.0

## How to Use

1. Run the application
2. Select the "Complete" or "TBR" radio button to select which class of book you would like to add
3. Enter book information in the completed or TBR information text boxes
    - page number must be a valid integer
    - Rating must be a valid integer between 1 - 5.
4. Click "Add book"
    - The recently added book will be stored and will be added to the menu view of the completed and TBR list.
5. View data
    - Select any of the menu options

## Menu Options

1. View full book collections
    - The user may view their entire collections with all books details
        - Title
        - Author
        - Number of pages
        - Genre
        - Series
2. Recommend a book
    - The user can receive a recommended book from their TBR based on either:
        - lowest number of pages (a good short read)
        - Highest rated (The "best" book in the users TBR)
3. Arrange books
    - The user can view their Completed and TBR books by:
        - Rating
        - Number of pages
        - Author
        - Genre
    - both in ascending and descending order
4. View analytics
    - Allows the user to see a pie chart displaying the genres of books they have stored both in completed and TBR
5. Move a book to completed
    - Allows the user to move a book from their TBR list to their list of Completed books when they have finished
      reading it
        - The user must enter a personal rating before moving the book from TBR to completed
6. Change the rating of a book
    - Allows the user to change the rating of a completed book
        - useful if the users opinion of a book changes
7. Search by author
    - Allows the user to search both TBR and Completed for books written by a given author

## How Program Is Executed From The Command Line

Use jar file or build source code for yourself 

Use java 24, JDK, Javafx 24 sdk, JUint 5.8.1 

If you installed JDK windows your execution will look like this for the jar file 

java --module-path "javafx-sdk-24\lib" --add-modules javafx.controls,javafx.fxml -jar GroupeProjectGUI.jar