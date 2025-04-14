package ca.ucalgary.rebeccaglover.groupprojectui2;

import ca.ucalgary.rebeccaglover.groupprojectui2.Util.FileLoader;
import ca.ucalgary.rebeccaglover.groupprojectui2.Util.FileSaver;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.CompletedBook;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.*;

///**
// * Authors: Kaye, Aanya, Rebecca
// *
// * The Core.Menu class provides the user interface for interacting with the program.
// * It allows us to display the menu, get user input, execute actions for each menu option, and print the appropriate output.
// *
// * The Core.Menu class involves methods for:
// *  - Displaying and navigating the main menu
// *  - Adding, viewing, sorting, and recommending books from the user's list of completed books and TBR books
// *
// */
//public class Menu {
//
//    private static final Scanner scanner = new Scanner(System.in); //Declaring a scanner to read user input
//    private static Data data = new Data();
//    /**
//     * Author: Rebecca
//     *
//     * Defining options on the main menu
//     * These include our basic options with more simple outputs, as well as our complex outputs that involve more calculations.
//     * These are the options that will be displayed on the main menu.
//     */
//    private static final ArrayList<String> options = new ArrayList<>();
//    static { //Adding all the menu options
//        options.add("Exit"); //DONE
//        options.add("Record a completed book."); //DONE
//        options.add("Add a book to TBR."); //DONE
//        options.add("View list of completed books"); //DONE
//        options.add("View TBR");  //DONE
//        options.add("Move a book from TBR to Completed. (you must add your own rating) ");
//        options.add("Change rating of a completed book");
//        options.add("Arrange completed books in order of rating"); //DONE
//        options.add("Arrange completed books by number of pages"); //DONE
//        options.add("Arrange TBR in order of GoodReads rating"); //DONE
//        options.add("Arrange TBR in order by number of pages"); //DONE
//        options.add("Recommend book from TBR based on highest GoodReads rating"); //DONE
//        options.add("Recommend books from TBR based on lowest amount of pages"); //DONE
//        options.add("Display composition of TBR/Completed list by genre"); //DONE
//        options.add("Display books by author"); //DONE
//        options.add("Load data.");
//        options.add("Save data.");
//
//    }
//
//    /**
//     * Author: Rebecca
//     *
//     * Defining the opening output message.
//     * Right now, we don't have a name for our program so this is kind of a place-holder.
//     */
//    private static String optMessage = """
//            Welcome to (IDK WE DON'T HAVE A NAME YET)!\s
//            \tPlease select from the following options:
//           \s""";
//
//    /**
//     * Author: Rebecca
//     *
//     * Initializes the menu options message by constructing a formatted string.
//     * Builds a string containing the available menu options.
//     * Iterates through the options list and appends each option to the message.
//     * Stores the formatted menu options in the `optMessage` variable.
//     * This ensures that `optMessage` is properly formatted and ready for display when the menu is shown to the user.
//     */
//    static {
//        StringBuilder sb = new StringBuilder();
//        sb.append(optMessage); //appending the output message to the top of the menu
//        for (int i = 0; i < options.size(); i++) { //Adding numbers to the menu options
//            sb.append(String.format("\t%d. %s\n", i, options.get(i))); //Formatting the menu options
//        }
//        optMessage = sb.toString(); //converts StringBuilder back to a string
//    }
//
//    /**
//     * @author Rebecca
//     *
//     * Helper function to get the user's menu selection as a string and convert it to an integer.
//     * If the user enters nothing we continue to ask for thier menu slection.
//     *
//     * @return The users input as an integer
//     */
//    public static String getOption(){
//        String input; //Declare a variable to store input
//        do {
//            input = scanner.nextLine().trim();
//            //System.out.println("Input cannot be empty. Please try again.");//Read the user input and remove any trailing or leading spaces
//        } while(input.isEmpty()); //If the user enters a blank string we keep asking for input
//        return input;
//    }
//
//    /**
//     * @author
//     *
//     * Helper function to take in user input for book information such as title, author, genre, etc...
//     *
//     * @param info Piece of information we are asking from the user
//     *
//     * @return The user input which is then stored as an attribute of the book
//     */
//    private static String getBookInfo(String info) {
//        System.out.println("Enter " + info + ": ");
//        String input;
//        do {
//            input = scanner.nextLine().trim();
//        } while (input.isEmpty());
//        return input;
//    }
//
//    /**
//     * @author Rebecca Glover
//     *
//     *  Helper function to take in user input for integer information such as number of pages or personal rating or goodreadsRating.
//     *
//     * @param info piece of information we are asking from the user
//     *
//     * @return The information given by the user which is then stored as an integer.
//     */
//    private static int getNumericBookInfo(String info) {
//        System.out.println("Enter "  + info  + ": ");
//        String input;
//        do {
//            input = scanner.nextLine().trim();
//        } while (input.isEmpty());
//        return Integer.parseInt(input);
//    }
//
//
//    /**
//     * Author: Rebecca
//     *
//     * Thus function runs the main menu loop
//     * The menu is displayed and processes user input until the user selects 0 to exit
//     *
//     * We display the menu options, take the user's choice, executes the corresponding menu function.
//     * If a user enters an invalid option, a warning message is displayed.
//     *
//     * The loop continues until the user enters "0", which is the option to exit the menu.
//     */
//    public static void menuLoop(File file) {
//        if (file != null){ //if there's an argument, it loads the file
//            load(file);
//        }
//
//        System.out.println(optMessage);//Display menu options
//        String choice = getOption(); //Get input as a string
//        int option = Integer.parseInt(choice); //convert input to an integer
//
//        while (option != 0) { //continue looping until the user enters 0
//            if(option > 0 && option < options.size()) { //Make sure the selection is a valid option
//                System.out.printf("You have selected option %d. %s%n", option, options.get(option)); //Display the option selected
//                System.out.println("Press Enter key to continue...");
//                scanner.nextLine();
//            }
//
//            //Execute the corresponding method based on user selection
//            switch (option) {
//                case 1 -> menuEnterRecordACompletedBook();
//                case 2 -> menuEnterAddBookToTBR();
//                case 3 -> menuEnterViewListOfCompletedBooks();
//                case 4 -> menuEnterViewTBR();
//                case 5 -> menuEnterMoveABookFromTBRToCompleted();
//                case 6 -> menuEnterChangeRatingOfCompletedBook();
//                case 7 -> menuEnterArrangeCompletedBooksInOrderOfRating();
//                case 8 -> menuEnterArrangeCompletedBooksByNumberOfPages();
//                case 9 -> menuEnterArrangeTBRInOrderOfGoodReadsRating();
//                case 10 -> menuEnterArrangeTBRByNumberOfPages();
//                case 11 -> menuEnterRecommendBookFromTBRByHighestGoodreadsRating();
//                case 12 -> menuEnterRecommendBookFromTBRByLowestPageNumber();
//                case 13 -> menuEnterDisplayAnalytics();
//                case 14 -> menuEnterBooksByAuthor();
//                case 15 -> load();
//                case 16 -> saveData();
//                default -> System.out.printf("Option %d not recognized!%n", option);
//            }
//            System.out.println("Press Enter key to see menu again..."); //Tell's the user to hit Enter key to view the menu again
//            scanner.nextLine();
//            System.out.println(optMessage); //Display the menu again
//            choice = getOption(); //get the users choice
//            option = Integer.parseInt(choice); //convert to an integer
//
//        }
//        System.out.println("Thank you for using (IDKKKKK NO NAME YET LOL)"); //Exit message when the user selects 0
//    }
//
//    /**
//     * Author: Rebecca
//     *
//     * This function allows a user to enter a book they have already read.
//     * We ask for the title, author, genre, series, number of pages, and personal rating out of 5 stars for each book.
//     * If a user tires to enter the same book twice, they are asked to enter a new book.
//     */
//    private static CompletedBook createCompletedBook() {
//        String title = getBookInfo("book title");
//        String author = getBookInfo("book author");
//        String genre = getBookInfo("genre");
//        String series = getBookInfo("series");
//        int numberOfPages = getNumericBookInfo("number of pages");
//        int personalRating = getNumericBookInfo("personal rating out of 5 stars");
//
//        return new CompletedBook(title, author, genre, series, numberOfPages,personalRating);
//    }
//
//    private static TBRBook createTBRBook() {
//        String title = getBookInfo("book title");
//        String author = getBookInfo("book author");
//        String genre = getBookInfo("genre");
//        String series = getBookInfo("series");
//        int numberOfPages = getNumericBookInfo("number of pages");
//        int goodReadsRating = getNumericBookInfo("goodReads rating out of 5 stars");
//
//        return new TBRBook(title, author, genre, series, numberOfPages, goodReadsRating);
//    }
//
//    private static void menuEnterRecordACompletedBook() {
//        boolean success = false;
//        do {
//            CompletedBook newCompletedBook = createCompletedBook();
//            success = data.storeNewCompletedBook(newCompletedBook);
//            if (!success) {
//                System.out.println("Core.objects.Book has already been entered! \n Try a different book.");
//            }
//        } while (!success);
//    }
//
//    private static void menuEnterAddBookToTBR() {
//        boolean success = false;
//        do {
//            TBRBook newTBRBook = createTBRBook();
//            success = data.storeNewTBRBook(newTBRBook);
//            if (!success) {
//                System.out.println("Core.objects.Book has already been entered in TBR!\nTry a different book.");
//
//            }
//        } while (!success);
//    }
//
//    /**
//     * Auhtor: Rebecca
//     * This function displays a formatted list of all completed books stored in the system.
//     *
//     * Step by step:
//     * - Prints a header indicating that completed books are being displayed.
//     * - Outputs a formatted table with column headers for title, author, genre, series, page count, and personal rating.
//     * - Iterates through the list of completed books stored in `Core.Data.completedBooks` and prints each book's details.
//     * - Ensures proper alignment of columns for better readability.
//     * - Adds spacing after the table for improved display formatting.
//     */
//    private static void menuEnterViewListOfCompletedBooks() {
//        System.out.println("Completed Books: ");
//        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
//        System.out.printf("%-35s %-35s %-35s %-35s %-35s %-35s%n",
//                "Title", "Author", "Genre", "Series", "Pages", "Personal Rating");
//        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
//
//        for (CompletedBook book : data.completedBooks) {
//            System.out.printf("%-35s %-35s %-35s %-35s %-35d %-35d%n",
//                    book.getTitle(), book.getAuthor(), book.getGenre(), book.getSeries(), book.getNumberOfPages(), book.getPersonalRating());
//        }
//        System.out.println("\n");
//    }
//
//    /**
//     * Auhtor: Rebecca
//     * This function displays a formatted list of all TBR stored in the system.
//     *
//     * Step by step:
//     * - Prints a header indicating that TBR books are being displayed.
//     * - Outputs a formatted table with column headers for title, author, genre, series, page count, and GoodReads rating.
//     * - Iterates through the list of completed books stored in `Core.Data.c=TBRBooks` and prints each book's details.
//     * - Ensures proper alignment of columns for better readability.
//     * - Adds spacing after the table for improved display formatting.
//     */
//    private static void menuEnterViewTBR() {
//        System.out.println("TBR Books: ");
//        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
//        System.out.printf("%-35s %-35s %-35s %-35s %-35s %-35s%n",
//                "Title", "Author", "Genre", "Series", "Pages", "GoodReads Rating");
//        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
//
//        for (TBRBook book : data.TBRBooks) {
//            System.out.printf("%-35s %-35s %-35s %-35s %-35d %-35d%n",
//                    book.getTitle(), book.getAuthor(), book.getGenre(), book.getSeries(), book.getNumberOfPages(), book.getGoodReadsRating());
//        }
//        System.out.println("\n");
//    }
//
//    /**
//     * Author: Kaye
//     * @return the updated list of completed books where the TBR book has been moved.
//     * The program will ask the user for the title of the book they would like to move.
//     * Then the program will scan through each index in the ArrayList of TBR books.
//     * If at any point, the chosen book title matches with a book in the list, the program will prompt the user to enter a
//     * new personal rating. Otherwise, the program lets the user know that the book was not in the TBR.
//     * The program will then store this book in the completed list with the new personal rating.
//     * Lastly, the program prints the updated list of completed books.
//     */
//    private static void menuEnterMoveABookFromTBRToCompleted() { //Kaye
//        System.out.println("Which book would you like to move?");
//        String title = scanner.nextLine();//Get input from user (which book to move)
//
//        TBRBook bookToMove = null;
//        for(TBRBook book : data.TBRBooks) {
//            if(book.getTitle().equalsIgnoreCase(title)) {
//                bookToMove = book;
//                break;
//            }
//        }
//
//        if (bookToMove == null) {
//            System.out.println("It appears that "+ title +" wasn't in TBR.");
//            return;
//        }
//
//        System.out.println("What is your personal rating for this book out of 5 stars?");
//        int personalRating = scanner.nextInt();
//
//        CompletedBook completedBook = new CompletedBook(
//                bookToMove.getTitle(),
//                bookToMove.getAuthor(),
//                bookToMove.getGenre(),
//                bookToMove.getAuthor(),
//                bookToMove.getNumberOfPages(),
//                personalRating
//        );
//
//        data.completedBooks.add(completedBook);
//        data.completedRatings.put(completedBook.getTitle(), personalRating);
//        data.completedNumPages.put(completedBook.getTitle(), completedBook.getNumberOfPages());
//
//        data.TBRBooks.remove(bookToMove);
//        data.TBRRatings.remove(bookToMove.getTitle());
//        data.TBRNumPages.remove((bookToMove.getTitle()));
//
//        System.out.println(bookToMove.getTitle() +" has been moved to your Completed List!");
//        scanner.nextLine();
//
//    }
//
//    /**
//     * Author: Aanya
//     *
//     * This method allows the user to change the rating of a book previously entered.
//     * First, it loops through all entered books, looking for a match, if there is none, the code asks for a new title
//     * Then, the code gets the new rating for the book, replacing the old rating index with the new one
//     * Lastly, the code outputs a message that tells the user that the rating has been changed
//     */
//    private static void menuEnterChangeRatingOfCompletedBook() {//Aanya
//        System.out.println("Enter the title of the book you want to update: ");
//        String title = scanner.nextLine().trim();
//
//        CompletedBook bookToUpdate = null;
//        for(CompletedBook book : data.completedBooks) {
//            if (book.getTitle().equalsIgnoreCase(title));
//            bookToUpdate = book;
//            break;
//        }
//
//        if (bookToUpdate == null) {
//            System.out.println("It looks like " + title + " isn't in your completed book list");
//            return;
//        }
//        System.out.println("Enter the new personal rating for " + title + " : ");
//        int newRating = scanner.nextInt();
//        bookToUpdate.setPersonalRating(newRating);
//        data.completedRatings.put(bookToUpdate.getTitle(), newRating);
//
//        System.out.println("Rating updates successfully!");
//        menuEnterViewListOfCompletedBooks();
//        scanner.nextLine();
//
//    }
//
//    /**
//     * Author: Kaye
//     * @return the list of completed books, printed in order of integer rating
//     * Since the rating is an integer value, the program iterates through a counter from 5 to 1.
//     * With each iteration, the program scans through the ArrayList of completed books with ratings
//     * by key and determines if the value at each key is equal to the counter.
//     * If yes, the book is printed with its rating.
//     * The loop continues until the counter reaches 1, which should account for the rest of the books.
//     */
//    private static void menuEnterArrangeCompletedBooksInOrderOfRating() { //Kaye
//        if (data.completedRatings.isEmpty()) { //If the HashMap of completed books with ratings is empty, the program prints the following
//            System.out.println("It appears you haven't added any books to completed.");
//        }
//        else { //Printing formatting before titles/ratings
//            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
//            System.out.printf("%-35s %-35s%n",
//                    "Title", "Personal Rating");
//            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
//
//            for (int i = 5; i >= 1; i--) {
//                for (String title : data.completedRatings.keySet()) { //For each key in the array of keys
//                    if (data.completedRatings.get(title) == i) {
//                        System.out.printf("%-35s %-35d%n", title, i);
//                    }
//                }
//            }
//            System.out.println("\n");
//        }
//    }
//
//    /**
//     * Author: Kaye
//     * @return the list of completed books by the number of pages (ascending/descending)
//     * The user can decide whether the list is descending/ascending.
//     * For both ascending and descending order, the program loops through the HashMap starting from the max value of pages to 1 or vice versa.
//     * For each page number, the program scans the value at every key in the HashMap, if that value matches then the book will print.
//     */
//    private static void menuEnterArrangeCompletedBooksByNumberOfPages() { //Kaye
//        if (data.completedBooks.isEmpty()) { //If the corresponding HashMap is empty
//            System.out.println("It appears you haven't added any books to completed.");
//
//        }
//        else { //Prompt the user to pick how the list should be displayed (ascending/descending order)
//            System.out.println("Which order would you like the list in?\n1. Ascending\n2. Descending");
//            int option = scanner.nextInt();
//            //If the user inputs any number other than 1 or 2, the program will continue to prompt for an option.
//            if (!(option == 1 || option == 2)) {
//                do {
//                    System.out.println("Sorry, that is not a valid option. Please pick again.");
//                    System.out.println("Which order would you like the list in?\n1. Ascending\n2. Descending");
//                    option = scanner.nextInt();
//                } while (!(option == 2 || option == 1));
//            }
//            List <CompletedBook> sortedBooks = new ArrayList<>(data.completedBooks);
//            if (option ==1) { //Ascending Order
//                sortedBooks.sort(Comparator.comparingInt(CompletedBook::getNumberOfPages));
//
//            } else {//Descending order
//                sortedBooks.sort(Comparator.comparingInt(CompletedBook::getNumberOfPages).reversed());
//            }
//
//            //Display the Sorted Books
//            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
//            System.out.printf("%-35s %-35s%n",
//                    "Title", "Page Count");
//            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
//            for (CompletedBook book : sortedBooks) {
//                System.out.printf("%-35s %-35d%n", book.getTitle(), book.getNumberOfPages());
//
//            }
//            System.out.println("\n");
//        }
//        scanner.nextLine();
//
//    }
//
//    /**
//     * Author: Kaye
//     * @return the list of TBR books in order of their GoodReads rating
//     * This follows the same logic as the completed books list, but with the to be read books.
//     */
//    private static void menuEnterArrangeTBRInOrderOfGoodReadsRating() { //Kaye
//        if (data.TBRRatings.isEmpty()) { //If the corresponding HashMap is empty, the program returns the following message.
//            System.out.println("It appears you haven't added any books to TBR.");
//        }
//        else { //Otherwise, the program will print the books in order of their rating
//
//            List<TBRBook> sortedBooks = new ArrayList<>(data.TBRBooks);
//            sortedBooks.sort(Comparator.comparingInt(TBRBook::getGoodReadsRating).reversed());
//
//            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
//            System.out.printf("%-35s %-35s%n",
//                    "Title", "GoodReads Rating");
//            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
//
//             for (TBRBook book : sortedBooks) {
//                 System.out.printf("%-35s %-35d%n", book.getTitle(), book.getGoodReadsRating());
//             }
//        }
//    }
//
//    /**
//     * Author: Kaye
//     * @return the list of TBR books by number of pages (either in ascending/descending order)
//     * The user is given a choice to display the list in either ascending or descending order.
//     * The program will loop from max number of pages to 1 or vice versa and scan the value for each key
//     * if the counter in the loop = value, the program will print the book and number of pages.
//     */
//    private static void menuEnterArrangeTBRByNumberOfPages() { //Kaye
//        if (data.TBRNumPages.isEmpty()) {
//            System.out.println("It appears you haven't added any books to TBR.");
//        }
//        else {
//            System.out.println("Which order would you like the list in?\n1. Ascending\n2. Descending");
//            int option = scanner.nextInt();
//            //If the user inputs any number other than 1 or 2, the program will continue to prompt for an option.
//            if (!(option == 1 || option == 2)) {
//                do {
//                    System.out.println("Sorry, that is not a valid option. Please pick again.");
//                    System.out.println("Which order would you like the list in?\n1. Ascending\n2. Descending");
//                    option = scanner.nextInt();
//                } while (!(option == 1 || option == 2));
//            }
//
//            List<TBRBook> sortedBooks = new ArrayList<>(data.TBRBooks);
//            //Otherwise, the program will print the list in the order of the user's choice.
//            if (option == 1) {
//                sortedBooks.sort(Comparator.comparingInt(TBRBook::getNumberOfPages)); //Ascending
//
//            } else {
//                sortedBooks.sort(Comparator.comparingInt(TBRBook::getNumberOfPages).reversed()); //Descending
//            }
//
//            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
//            System.out.printf("%-35s %-35s%n",
//                    "Title", "Page Count");
//            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
//
//            for (TBRBook book : sortedBooks) {
//                System.out.printf("%-35s %-35d%n", book.getTitle(), book.getNumberOfPages());
//            }
//
//        }
//        scanner.nextLine();
//
//    }
//
//    /**
//     * Author: Rebecca
//     *
//     * This function recommends the book with the highest Goodreads rating from the user's TBR list.
//     *
//     * Step by step:
//     * - Retrieves the book with the highest Goodreads rating from `Core.Data.getBookWithHighestGoodReadsRating()`.
//     * - If no books are in the TBR list, it informs the user that no recommendation is available.
//     * - Otherwise, it displays the book's details, including title, author, series, genre, page count,
//     *   and Goodreads rating.
//     * - Provides a structured and readable output to help the user choose their next read.
//     */
//    private static void menuEnterRecommendBookFromTBRByHighestGoodreadsRating() {//Rebecca
//        TBRBook highestRatedTBRBook = data.getBookWithHighestGoodReadsRating();
//
//        if (highestRatedTBRBook == null) {
//            System.out.println("It look like you haven't added any books to your TBR...\nNo recommendation is available at this time.");
//            return;
//        }
//
//        System.out.println("It looks like you're looking for your next read...\nHere is our recommendation: \n");
//        System.out.println("TITLE: " + highestRatedTBRBook.getTitle());
//        System.out.println("AUTHOR: " + highestRatedTBRBook.getAuthor());
//        System.out.println("SERIES: " + highestRatedTBRBook.getSeries());
//        System.out.println("GENRE: " + highestRatedTBRBook.getGenre());
//        System.out.println("PAGE COUNT: " + highestRatedTBRBook.getNumberOfPages());
//        System.out.println("\n");
//        System.out.println("This is the highest rated book in your TBR with a GoodReads rating of: " + highestRatedTBRBook.getGoodReadsRating());
//        System.out.println("\n");
//    }
//
//    /**
//     * Author: Rebecca
//     *
//     * This function recommends the book with the lowest number of pages from the users TBR list.
//     *
//     * Step by step:
//     * - Retrieves the book with the lowest number of pages  from `Core.Data.getBookWithLowestPageCount()`.
//     * - If no books are in the TBR list, it informs the user that no recommendation is available.
//     * - Otherwise, it displays the book's details, including title, author, series, genre, rating,
//     *   and page count.
//     * - Provides a structured and readable output to help the user choose their next read.
//     */
//    private static void menuEnterRecommendBookFromTBRByLowestPageNumber() {//Rebecca
//        TBRBook shortestTBRBook = data.getBookWithLowestPageCount();
//
//        if (shortestTBRBook == null) {
//            System.out.println("It look like you haven't added any books to your TBR...\nNo recommendation is available at this time.");
//            return;
//        }
//
//        System.out.println("It looks like you're looking for a short read.\nHere is our recommendation: \n");
//        System.out.println("TITLE: " + shortestTBRBook.getTitle());
//        System.out.println("AUTHOR: " + shortestTBRBook.getAuthor());
//        System.out.println("SERIES: " + shortestTBRBook.getSeries());
//        System.out.println("GENRE: " + shortestTBRBook.getGenre());
//        System.out.println("GOODREADS RATING: " + shortestTBRBook.getGoodReadsRating());
//        System.out.println("\n");
//        System.out.println("This is the shortest book in your TBR with a page count of: " + shortestTBRBook.getNumberOfPages());
//        System.out.println("\n");
//    }
//    /**
//     * @author Kaye
//     * This will output a string that displays the percentage of each genre in either TBR/Completed lists
//     */
//    private static void menuEnterDisplayAnalytics () {
//        //Allow the user to pick which list to see analytics for
//        System.out.println("Which list would you like analytics for?\n1. Completed Books\n2. TBR Books");
//        int option = scanner.nextInt();
//        //If the number that the user picks is not a valid option, keep asking until the user inputs a valid number
//        if (!(option == 1 || option == 2)) {
//            do {
//                System.out.println("Sorry, that is not a valid option. Please pick again.");
//                System.out.println("Which list would you like analytics for?\n1. Completed Books\n2. TBR Books");
//                option = scanner.nextInt();
//            } while (!(option == 1 || option == 2));
//        }
//        //The first option will display the composition of the completed list by genre
//        if (option == 1) {
//            //First check if the list is empty. If it is, display a message notifying the user
//            if (data.completedBooks.isEmpty()) {
//                System.out.println("Looks like there are no books in Completed.");
//            } else {
//                System.out.print(data.getGenreAnalytics(option));
//            }
//        }
//        //The second option will display the composition of the TBR list by genre
//        //The process is the same for TBR books
//        else {
//            if (data.TBRBooks.isEmpty()) {
//                System.out.println("Looks like there are no books in TBR");
//            } else {
//                System.out.print(data.getGenreAnalytics(option));
//            }
//        }
//        scanner.nextLine();
//
//    }
//
//    private static void menuEnterBooksByAuthor () {
//        //Prompt user for the author that they are searching for
//        System.out.println("Which author are you looking for?");
//        String author = scanner.nextLine().trim();
//        //Allow the user to pick which list to display the results from
//        System.out.println("Which list would you like to look at?\n1. Completed Books\n2. TBR Books");
//        int option = scanner.nextInt();
//        //If the number that the user picks is not a valid option, keep asking until the user inputs a valid number
//        if (!(option == 1 || option == 2)) {
//            do {
//                System.out.println("Sorry, that is not a valid option. Please pick again.");
//                System.out.println("Which list would you like to look at?\n1. Completed Books\n2. TBR Books");
//                option = scanner.nextInt();
//            } while (!(option == 1 || option == 2));
//        }
//        //The first option will sort through the completed books list and check if the author in any of the objects matches the user input
//        if (option == 1) {
//            //If the list is empty, notify the user
//            if (data.completedBooks.isEmpty()) {
//                System.out.println("It appears there are no books in Completed.");
//            } else {
//                System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
//                System.out.printf("%-35s %-35s %-35s %-35s %-35s %-35s%n",
//                        "Title", "Author", "Genre", "Series", "Pages", "Personal Rating");
//                System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
//                for (CompletedBook completedBook : data.completedBooks) {
//                    //Compare the author attribute with the user input, ignoring case
//                    if (completedBook.getAuthor().equalsIgnoreCase(author)) {
//                        System.out.printf("%-35s %-35s %-35s %-35s %-35d %-35d%n",
//                                completedBook.getTitle(),
//                                completedBook.getAuthor(),
//                                completedBook.getSeries(),
//                                completedBook.getGenre(),
//                                completedBook.getNumberOfPages(),
//                                completedBook.getPersonalRating());
//                    }
//                }
//            }
//        }
//        //The process is the same for TBR books
//            else {
//                if (data.TBRBooks.isEmpty()) {
//                    System.out.println("It appears there are no books in TBR");
//                } else {
//                    System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
//                    System.out.printf("%-35s %-35s %-35s %-35s %-35s %-35s%n",
//                            "Title", "Author", "Genre", "Series", "Pages", "Personal Rating");
//                    System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
//                    for (TBRBook tbrbook : data.TBRBooks) {
//                        if (tbrbook.getAuthor().equalsIgnoreCase(author)) {
//                            System.out.printf("%-35s %-35s %-35s %-35s %-35d %-35d%n",
//                                    tbrbook.getTitle(),
//                                    tbrbook.getAuthor(),
//                                    tbrbook.getSeries(),
//                                    tbrbook.getGenre(),
//                                    tbrbook.getNumberOfPages(),
//                                    tbrbook.getGoodReadsRating());
//                        }
//                    }
//                }
//        }
//        scanner.nextLine();
//
//    }
//
//    /**
//     * @author Aanya
//     * Load fucntion. it reads through a given file and saves the data so the user can access it
//     * This load function takes no arguments and instead gets the file name from the user first
//     */
//    private static void load(){
//        String filename;
//        File file;
//        do{
//            do{
//                System.out.println("Enter file name:");
//                filename = scanner.nextLine().trim(); //this part gets the file name from the user
//            } while (filename.isEmpty());
//            file = new File(filename); //opens file
//        }while(!file.exists() || !file.canRead()); //ensures the file exists and can be read
//        Data data = FileLoader.load(file); //calls the file loader
//        load(file); //loads
//    }
//
//    /**
//     * @author Aanya
//     * Load fucntion. it reads through a given file and saves the data so the user can access it
//     * This is the load fuction that takes in a file. its primary use is when there is a command line argument
//     */
//    private static void load(File file){
//        Data data = FileLoader.load(file);
//        if (data == null){
//            System.out.printf("Failed to load from file %s%n", file);
//        } else{
//            System.out.println("Loaded data from "+ file);
//            Menu.data = data; //adds data
//        }
//    }
//
//    /**
//     * @author Aanya
//     * This will take in the data and save it into a file so that the loader can read it later
//     * It calls the filesaver class.
//     */
//    private static void saveData(){
//    String filename;
//    File file;
//    do{
//        do{
//            System.out.println("Enter file name:");
//            filename = scanner.nextLine().trim();
//        } while (filename.isEmpty()); //user enters the file name
//        file = new File(filename); //opens file
//    }while(file.exists() && !file.canWrite()); //ensuring the file exists and can be written in
//        if(FileSaver.save(file, data)){ //if it returns true, the file saved
//            System.out.printf("Saved to file %s%n", file);
//        } else{
//            System.err.printf("Failed to save to file %s%n", file); //if false, something went wrong
//        }
//
//    }
//
//}
