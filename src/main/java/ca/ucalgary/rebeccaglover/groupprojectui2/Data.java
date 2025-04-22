package ca.ucalgary.rebeccaglover.groupprojectui2;

import ca.ucalgary.rebeccaglover.groupprojectui2.objects.CompletedBook;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Data {


    private final HashMap<String, Integer> completedNumPages;
    private final HashMap<String, Integer> TBRNumPages;
    private List<CompletedBook> completedBooks = new ArrayList<>();
    private List<TBRBook> TBRBooks = new ArrayList<>();
    // HashMaps for sorting and recommendations
    private HashMap<String, Integer> completedRatings;
    private HashMap<String, Integer> TBRRatings;


    /**
     * @author Aanya
     * This is the constructor for Data
     */
    public Data() {
        completedBooks = new ArrayList<>();
        TBRBooks = new ArrayList<>();
        // HashMaps for sorting and recommendations
        completedRatings = new HashMap<>();
        TBRRatings = new HashMap<>();
        completedNumPages = new HashMap<>();
        TBRNumPages = new HashMap<>();
    }

    public boolean storeNewCompletedBook(CompletedBook book) {
        for (CompletedBook completedBook : completedBooks) {
            if (completedBook.equals(book)) {
                return false;
            }
        }

        completedBooks.add(book);
        completedRatings.put(book.getTitle(), book.getPersonalRating());
        completedNumPages.put(book.getTitle(), book.getNumberOfPages());
        return true;
    }

    public boolean storeNewTBRBook(TBRBook book) {
        for (TBRBook tbrBook : TBRBooks) {
            if (tbrBook.equals(book)) {
                return false;
            }
        }

        TBRBooks.add(book);
        TBRNumPages.put(book.getTitle(), book.getNumberOfPages());
        TBRRatings.put(book.getTitle(), book.getGoodReadsRating());
        return true;
    }


    /**
     * Author: Rebecca
     * <p>
     * This function retrieves the book with the lowest page count from the user's TBR list.
     * <p>
     * Step by step:
     * - Check if the TBR list is empty and returns "null" is it is
     * - iterates through the TBR list and finds the book with the smallest number of pages.
     * - We compare the page count of each book to track the one with the lowest number of pages.
     * - We return the book with the lowest page count.
     *
     * @return the book with the lowest page count in the TBR list pr null if the TBR list is empty.
     */
    public TBRBook getBookWithLowestPageCount() {
        if (TBRBooks.isEmpty())
            return null;

        TBRBook shortestTBRBook = TBRBooks.get(0);

        for (ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook TBRBook : TBRBooks) {
            if (TBRBook.getNumberOfPages() < shortestTBRBook.getNumberOfPages()) {
                shortestTBRBook = TBRBook;
            }
        }
        return shortestTBRBook;
    }

    /**
     * Author: Rebecca
     * <p>
     * This function retrieves the book with the highest GoodReads rating from the user's TBR list..
     * <p>
     * Step by step:
     * - Check if the TBR list is empty and returns "null" is it is
     * - iterates through the TBR list and finds the book with the highest GoodReads rating.
     * - We compare the rating of each book to track the one with the highest rating.
     * - We return the book with the highest rating.
     *
     * @return the book with the highest rating or return "null" if the TBR list is empty.
     */
    public TBRBook getBookWithHighestGoodReadsRating() {
        if (TBRBooks.isEmpty())
            return null; //If no books have been added to TBR the return value is "null"

        TBRBook highestRatedBook = TBRBooks.get(0);

        for (TBRBook TBRBook : TBRBooks) { //Iterate through the TBR list
            if (TBRBook.getGoodReadsRating() > highestRatedBook.getGoodReadsRating()) { //compare the ratings of the books to find the highest rated book
                highestRatedBook = TBRBook; //define a variable for the highest rated book
            }
        }
        return highestRatedBook; //return the highest rated book
    }

    /**
     * @param option
     * @return String that displays the genres and the percentages of the total list that they take up
     */
    public HashMap<String, Integer> getGenreAnalytics(int option) {
        String display = ""; //Initialize string variable
        HashMap<String, Integer> genreCount = new HashMap<>();
        if (option == 1) {
            //Initialize a variable that stores the total number of books in the list
            double totalCompletedCount = completedBooks.size();
            //Then create a HashMap that stores unique genres and the number of books stored under each genre
            //Loop through the entire CompletedBook list
            for (CompletedBook completedBook : completedBooks) {
                //If the HashMap of genres does not yet contain a genre found, then add the new genre to the Hashmap
                //The value will then be 1 as the count for this genre starts at 1
                if (!genreCount.containsKey(completedBook.getGenre())) {
                    genreCount.put(completedBook.getGenre(), 1);
                    //Otherwise, add the genre into the Hashmap (which replaces the old value) and ensure
                    //that 1 is added to the value that corresponds to that genre (key)
                } else {
                    genreCount.put(completedBook.getGenre(), genreCount.get(completedBook.getGenre()) + 1);
                }
            }
            //Once the entire list has been looped through, display the percentages that correspond to each genre
            display += String.format("%-20s%s\n-----------------------------------\n", "GENRE", "% OF TOTAL");
            for (String genre : genreCount.keySet()) {
                double genreCountOfTotal = genreCount.get(genre);
                display += String.format("%-20s%.2f%%\n", genre, genreCountOfTotal / totalCompletedCount * 100);
            }
            //The process is the same for TBRBooks
        } else {
            double totalTBRCount = TBRBooks.size();
            for (TBRBook tbrBook : TBRBooks) {
                if (!genreCount.containsKey(tbrBook.getGenre())) {
                    genreCount.put(tbrBook.getGenre(), 1);
                } else {
                    genreCount.put(tbrBook.getGenre(), genreCount.get(tbrBook.getGenre()) + 1);
                }
            }
            display += String.format("%-20s%s\n-----------------------------------\n", "GENRE", "% OF TOTAL");
            for (String genre : genreCount.keySet()) {
                double genreCountOfTotal = genreCount.get(genre);
                display += String.format("%-20s%.2f%%\n", genre, genreCountOfTotal / totalTBRCount * 100);
            }
        }
        return genreCount;
    }

    /**
     * @param books the list of books to format
     * @param title the heading displayed above the list of books
     * @param <T>   the type of book objects (TBR or Completed
     * @return a formated string containing all the books information
     * @author: Rebecca
     * <p>
     * formats a list of books into a string to be displayed to the suer.
     * <p>
     * the format is based on the users selection of TBR or Completed
     */
    public <T> String formatBooksForDisplay(List<T> books, String title) {
        StringBuilder arrangeBooksSB = new StringBuilder(title + "\n\n");

        for (T book : books) {
            if (book instanceof CompletedBook) {
                CompletedBook completedBook = (CompletedBook) book;
                arrangeBooksSB.append(completedBook.getTitle())
                        .append(" by ")
                        .append(completedBook.getAuthor())
                        .append("\nRating: ")
                        .append(completedBook.getPersonalRating())
                        .append("\nPages: ")
                        .append(completedBook.getNumberOfPages())
                        .append("\nGenre: ")
                        .append(completedBook.getGenre())
                        .append("\n\n");
            } else if (book instanceof TBRBook) {
                TBRBook tbrBook = (TBRBook) book;
                arrangeBooksSB.append(tbrBook.getTitle())
                        .append(" by ")
                        .append(tbrBook.getAuthor())
                        .append("\nRating: ")
                        .append(tbrBook.getGoodReadsRating())
                        .append("\nPages: ")
                        .append(tbrBook.getNumberOfPages())
                        .append("\nGenre: ")
                        .append(tbrBook.getGenre())
                        .append("\n\n");

            }
        }
        return arrangeBooksSB.toString();
    }

    public List<CompletedBook> getcompletedBooksList() {
        return completedBooks;
    }

    public List<TBRBook> getTBRBooksList() {
        return TBRBooks;
    }

    public void removeTBRBook(TBRBook book) {
        TBRBooks.remove(book);
        TBRRatings.remove(book.getTitle());
        TBRNumPages.remove((book.getTitle()));
    }

    public HashMap<String, Integer> getTBRRatings() {
        return TBRRatings;
    }

    public HashMap<String, Integer> getCompletedRatings() {
        return completedRatings;
    }

    public HashMap<String, Integer> getTBRNumPages() {
        return TBRNumPages;
    }

    public HashMap<String, Integer> getCompletedNumPages() {
        return completedNumPages;
    }
}
