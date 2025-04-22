package ca.ucalgary.rebeccaglover.groupprojectui2;

import ca.ucalgary.rebeccaglover.groupprojectui2.objects.CompletedBook;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DataTest {

    private Data data;

    @BeforeEach
    public void BeforeEach() { //clears data before each test
        data = new Data();
    } //resets data for each test

    // testing the store completed book method
    @Test
    public void storeACompletedBook() {
        String title = "Throne of Glass"; //this is an example book
        String author = "Sarah J Maas";
        String genre = "Fantasy";
        String series = "Throne of Glass";
        int numberOfPages = 456;
        int personalRating = 5;
        assertEquals(0, data.getcompletedBooksList().size());//this checks the initial
        CompletedBook test = new CompletedBook(title, author, genre, series, numberOfPages, personalRating);
        boolean itWorked = data.storeNewCompletedBook(test);
        assertEquals(1, data.getcompletedBooksList().size());  //this checks after we add a book
        assertEquals(title, test.getTitle());
        assertEquals(author, test.getAuthor());
        assertEquals(genre, test.getGenre());
        assertEquals(series, test.getSeries());
        assertEquals(numberOfPages, test.getNumberOfPages());
        assertEquals(personalRating, test.getPersonalRating());
        assertTrue(itWorked);
    }

    @Test
    public void storeTwoCompletedBooks() {
        String title = "Mile High";  //this is an example book
        String author = "Liz Tomford";
        String genre = "Romance";
        String series = "Windy City";
        int numberOfPages = 567;
        int personalRating = 5;
        CompletedBook test1 = new CompletedBook(title, author, genre, series, numberOfPages, personalRating);
        boolean itWorked1 = data.storeNewCompletedBook(test1);
        assertEquals(1, data.getcompletedBooksList().size());  //this checks after we add a book
        assertEquals(title, test1.getTitle());
        assertEquals(author, test1.getAuthor());
        assertEquals(genre, test1.getGenre());
        assertEquals(series, test1.getSeries());
        assertEquals(numberOfPages, test1.getNumberOfPages());
        assertEquals(personalRating, test1.getPersonalRating());
        assertTrue(itWorked1);
        title = "Caraval";
        author = "Stephanie Garber";
        genre = "YA Fantasy";
        series = "Caraval";
        numberOfPages = 234;
        personalRating = 4;
        CompletedBook test2 = new CompletedBook(title, author, genre, series, numberOfPages, personalRating);
        boolean itWorked2 = data.storeNewCompletedBook(test2);
        assertEquals(2, data.getcompletedBooksList().size());  //this checks after we add a book
        assertEquals(title, test2.getTitle());
        assertEquals(author, test2.getAuthor());
        assertEquals(genre, test2.getGenre());
        assertEquals(series, test2.getSeries());
        assertEquals(numberOfPages, test2.getNumberOfPages());
        assertEquals(personalRating, test2.getPersonalRating());
        assertTrue(itWorked2);
    }

    @Test
    public void storeTwoCompletedBooksSameSeries() {
        String title = "Mile High";  //this is an example book
        String author = "Liz Tomford";
        String genre = "Romance";
        String series = "Windy City";
        int numberOfPages = 567;
        int personalRating = 5;
        CompletedBook test1 = new CompletedBook(title, author, genre, series, numberOfPages, personalRating);
        boolean itWorked1 = data.storeNewCompletedBook(test1);
        assertEquals(1, data.getcompletedBooksList().size());  //this checks after we add a book
        assertEquals(title, test1.getTitle());
        assertEquals(author, test1.getAuthor());
        assertEquals(genre, test1.getGenre());
        assertEquals(series, test1.getSeries());
        assertEquals(numberOfPages, test1.getNumberOfPages());
        assertEquals(personalRating, test1.getPersonalRating());
        assertTrue(itWorked1);
        title = "The Right Mover";
        author = "Liz Tomford";
        genre = "Romance";
        series = "Windy City";
        numberOfPages = 234;
        personalRating = 4;
        CompletedBook test2 = new CompletedBook(title, author, genre, series, numberOfPages, personalRating);
        boolean itWorked2 = data.storeNewCompletedBook(test2);
        assertEquals(2, data.getcompletedBooksList().size());  //this checks after we add a book
        assertEquals(title, test2.getTitle());
        assertEquals(author, test2.getAuthor());
        assertEquals(genre, test2.getGenre());
        assertEquals(series, test2.getSeries());
        assertEquals(numberOfPages, test2.getNumberOfPages());
        assertEquals(personalRating, test2.getPersonalRating());
        assertTrue(itWorked2);
    }

    @Test
    public void TheSameCompletedBookTwice() {
        String title = "Play Along";  //this is an example book
        String author = "Liz Tomford";
        String genre = "Romance";
        String series = "Windy City";
        int numberOfPages = 567;
        int personalRating = 5;
        CompletedBook test1 = new CompletedBook(title, author, genre, series, numberOfPages, personalRating);
        boolean itWorkedOne = data.storeNewCompletedBook(test1);
        title = "Play Along";
        author = "Liz Tomford";
        genre = "Romance";
        series = "Windy City";
        numberOfPages = 567;
        personalRating = 5;
        CompletedBook test2 = new CompletedBook(title, author, genre, series, numberOfPages, personalRating);
        boolean itWorkedTwo = data.storeNewCompletedBook(test2);
        assertFalse(itWorkedTwo);

    }

    //testing store tbr book

    @Test
    public void storeATBRBook() {
        String title = "A Court of Mist and Fury";
        String author = "Sarah J Maas";
        String genre = "Fantasy";
        String series = "ACOTAR";
        int numberOfPages = 456;
        int goodreadsRating = 5;
        assertEquals(0, data.getTBRBooksList().size());  //this checks the initial
        TBRBook test = new TBRBook(title, author, genre, series, numberOfPages, goodreadsRating);
        boolean itWorked = data.storeNewTBRBook(test);
        assertEquals(1, data.getTBRBooksList().size());  //this checks after we add a book
        assertEquals(title, test.getTitle());
        assertEquals(author, test.getAuthor());
        assertEquals(genre, test.getGenre());
        assertEquals(series, test.getSeries());
        assertEquals(numberOfPages, test.getNumberOfPages());
        assertEquals(goodreadsRating, test.getGoodReadsRating());
        assertTrue(itWorked);
    }

    @Test
    public void storeTwoTBRBooks() {
        String title = "Play Along";  //this is an example book
        String author = "Liz Tomford";
        String genre = "Romance";
        String series = "Windy City";
        int numberOfPages = 567;
        int goodreadsRating = 5;
        TBRBook test1 = new TBRBook(title, author, genre, series, numberOfPages, goodreadsRating);
        boolean itWorked1 = data.storeNewTBRBook(test1);
        assertEquals(1, data.getTBRBooksList().size());  //this checks after we add a book
        assertEquals(title, test1.getTitle());
        assertEquals(author, test1.getAuthor());
        assertEquals(genre, test1.getGenre());
        assertEquals(series, test1.getSeries());
        assertEquals(numberOfPages, test1.getNumberOfPages());
        assertEquals(goodreadsRating, test1.getGoodReadsRating());
        assertTrue(itWorked1);
        title = "Once Upon A Broken Heart";
        author = "Stephanie Garber";
        genre = "YA Fantasy";
        series = "OUABH";
        numberOfPages = 234;
        goodreadsRating = 4;
        TBRBook test2 = new TBRBook(title, author, genre, series, numberOfPages, goodreadsRating);
        boolean itWorked2 = data.storeNewTBRBook(test2);
        assertEquals(2, data.getTBRBooksList().size());  //this checks after we add a book
        assertEquals(title, test2.getTitle());
        assertEquals(author, test2.getAuthor());
        assertEquals(genre, test2.getGenre());
        assertEquals(series, test2.getSeries());
        assertEquals(numberOfPages, test2.getNumberOfPages());
        assertEquals(goodreadsRating, test2.getGoodReadsRating());
        assertTrue(itWorked2);
    }

    @Test
    public void storeTwoTBRBooksSameSeries() {
        String title = "Play Along";  //this is an example book
        String author = "Liz Tomford";
        String genre = "Romance";
        String series = "Windy City";
        int numberOfPages = 567;
        int goodreadsRating = 5;
        TBRBook test1 = new TBRBook(title, author, genre, series, numberOfPages, goodreadsRating);
        boolean itWorked1 = data.storeNewTBRBook(test1);
        assertEquals(1, data.getTBRBooksList().size());  //this checks after we add a book
        assertEquals(title, test1.getTitle());
        assertEquals(author, test1.getAuthor());
        assertEquals(genre, test1.getGenre());
        assertEquals(series, test1.getSeries());
        assertEquals(numberOfPages, test1.getNumberOfPages());
        assertEquals(goodreadsRating, test1.getGoodReadsRating());
        assertTrue(itWorked1);
        title = "Caught Up";
        author = "Liz Tomford";
        genre = "Romance";
        series = "Windy City";
        numberOfPages = 234;
        goodreadsRating = 4;
        TBRBook test2 = new TBRBook(title, author, genre, series, numberOfPages, goodreadsRating);
        boolean itWorked2 = data.storeNewTBRBook(test2);
        assertEquals(2, data.getTBRBooksList().size());  //this checks after we add a book
        assertEquals(title, test2.getTitle());
        assertEquals(author, test2.getAuthor());
        assertEquals(genre, test2.getGenre());
        assertEquals(series, test2.getSeries());
        assertEquals(numberOfPages, test2.getNumberOfPages());
        assertEquals(goodreadsRating, test2.getGoodReadsRating());
        assertTrue(itWorked2);
    }

    @Test
    public void TBRTheSameBookTwice() {
        String title = "Play Along";  //this is an example book
        String author = "Liz Tomford";
        String genre = "Romance";
        String series = "Windy City";
        int numberOfPages = 567;
        int goodreadsRating = 5;
        TBRBook test1 = new TBRBook(title, author, genre, series, numberOfPages, goodreadsRating);
        data.storeNewTBRBook(test1);
        title = "Play Along";
        author = "Liz Tomford";
        genre = "Romance";
        series = "Windy City";
        numberOfPages = 567;
        goodreadsRating = 5;
        TBRBook test2 = new TBRBook(title, author, genre, series, numberOfPages, goodreadsRating);
        boolean itWorked2 = data.storeNewTBRBook(test2);
        assertFalse(itWorked2);
    }

    @Test
    public void recommendBookBasedOnHighestRating() {
        //This first book is the highest rated book
        String book1Title = "The Hunger Games";
        String book1Author = "Suzane Collins";
        String book1Genre = "Dystopian Y/A";
        String book1Series = "The Hunger Games";
        int book1NumberOfPages = 456;
        int book1GoodReadsRating = 5;

        TBRBook tbrBook1 = new TBRBook(book1Title, book1Author, book1Genre, book1Series, book1NumberOfPages, book1GoodReadsRating);
        data.storeNewTBRBook(tbrBook1);//Store the new book
        data.getTBRRatings().put(tbrBook1.getTitle(), tbrBook1.getGoodReadsRating());


        String book2Title = "Divergent";
        String book2Author = "Veronica Roth";
        String book2Genre = "Dystopian Y/A";
        String book2Series = "Divergent";
        int book2NumberOfPages = 430;
        int book2GoodReadsRating = 4;

        TBRBook tbrBook2 = new TBRBook(book2Title, book2Author, book2Genre, book2Series, book2NumberOfPages, book2GoodReadsRating);
        data.storeNewTBRBook(tbrBook2); //Store the new book
        data.getTBRRatings().put(tbrBook2.getTitle(), tbrBook2.getGoodReadsRating());

        TBRBook highestRatedBook = data.getBookWithHighestGoodReadsRating();

        assertNotNull(highestRatedBook); //Ensure a book is identified
        assertEquals(book1Title, highestRatedBook.getTitle());
        assertEquals(book1Author, highestRatedBook.getAuthor());
        assertEquals(book1Genre, highestRatedBook.getGenre());
        assertEquals(book1Series, highestRatedBook.getSeries());
        assertEquals(book1NumberOfPages, highestRatedBook.getNumberOfPages());
        assertEquals(book1GoodReadsRating, highestRatedBook.getGoodReadsRating());

    }


    @Test
    public void testRecommendBookBasedOnLowestPageNumber() {
        //This first book has more pages than the second one
        String book1Title = "The Hunger Games";
        String book1Author = "Suzane Collins";
        String book1Genre = "Dystopian Y/A";
        String book1Series = "The Hunger Games";
        int book1NumberOfPages = 500;
        int book1GoodReadsRating = 5;

        TBRBook tbrBook1 = new TBRBook(book1Title, book1Author, book1Genre, book1Series, book1NumberOfPages, book1GoodReadsRating);
        data.storeNewTBRBook(tbrBook1);
        data.getTBRNumPages().put(tbrBook1.getTitle(), tbrBook1.getNumberOfPages());

        String book2Title = "Divergent";
        String book2Author = "Veronica Roth";
        String book2Genre = "Dystopian Y/A";
        String book2Series = "Divergent";
        int book2NumberOfPages = 400;
        int book2GoodReadsRating = 4;

        TBRBook tbrBook2 = new TBRBook(book2Title, book2Author, book2Genre, book2Series, book2NumberOfPages, book2GoodReadsRating);
        data.storeNewTBRBook(tbrBook2);//Store the new book
        data.getTBRNumPages().put(tbrBook2.getTitle(), tbrBook2.getNumberOfPages());

        TBRBook shortestTBRBook = data.getBookWithLowestPageCount(); //Call the function to get the book with the highest rating

        assertNotNull(shortestTBRBook); //Ensure a book is identified
        assertEquals(book2Title, shortestTBRBook.getTitle());
        assertEquals(book2Author, shortestTBRBook.getAuthor());
        assertEquals(book2Genre, shortestTBRBook.getGenre());
        assertEquals(book2Series, shortestTBRBook.getSeries());
        assertEquals(book2NumberOfPages, shortestTBRBook.getNumberOfPages());
        assertEquals(book2GoodReadsRating, shortestTBRBook.getGoodReadsRating());


    }

    //
    @Test
    public void getLowestPgCount3Books() {
        //This first book has more pages than the second one
        String book1Title = "Encyclopedia";
        String book1Author = "John Doe";
        String book1Genre = "Non-fiction";
        String book1Series = "N/A";
        int book1NumberOfPages = 501;
        int book1GoodReadsRating = 2;
        TBRBook book1 = new TBRBook(book1Title, book1Author, book1Genre, book1Series, book1NumberOfPages, book1GoodReadsRating);
        data.storeNewTBRBook(book1); //Store the new book


        String book2Title = "Textbook";
        String book2Author = "Jane Doe";
        String book2Genre = "Non-fiction";
        String book2Series = "N/A";
        int book2NumberOfPages = 501;
        int book2GoodReadsRating = 1;
        TBRBook book2 = new TBRBook(book2Title, book2Author, book2Genre, book2Series, book2NumberOfPages, book2GoodReadsRating); //Store the new book
        data.storeNewTBRBook(book2);

        String book3Title = "Kafka By The Shore";
        String book3Author = "Haruki Murakami";
        String book3Genre = "Fiction";
        String book3Series = "N/A";
        int book3NumberOfPages = 500;
        int book3GoodReadsRating = 5;

        TBRBook book3 = new TBRBook(book3Title, book3Author, book3Genre, book3Series, book3NumberOfPages, book3GoodReadsRating); //Store the new book
        data.storeNewTBRBook(book3);

        TBRBook expected = book3;

        TBRBook actual = data.getBookWithLowestPageCount();

        assertEquals(expected, actual);

    }

    @Test
    public void getLowestPgCount2SameCount() { //Should just pick the first book that was entered if page count is same.
        //This first book has more pages than the second one
        String book1Title = "Encyclopedia";
        String book1Author = "John Doe";
        String book1Genre = "Non-fiction";
        String book1Series = "N/A";
        int book1NumberOfPages = 501;
        int book1GoodReadsRating = 2;
        TBRBook book1 = new TBRBook(book1Title, book1Author, book1Genre, book1Series, book1NumberOfPages, book1GoodReadsRating); //Store the new book
        data.storeNewTBRBook(book1);

        String book2Title = "Textbook";
        String book2Author = "Jane Doe";
        String book2Genre = "Non-fiction";
        String book2Series = "N/A";
        int book2NumberOfPages = 501;
        int book2GoodReadsRating = 1;
        TBRBook book2 = new TBRBook(book2Title, book2Author, book2Genre, book2Series, book2NumberOfPages, book2GoodReadsRating); //Store the new book
        data.storeNewTBRBook(book2);

        String book3Title = "Kafka By The Shore";
        String book3Author = "Haruki Murakami";
        String book3Genre = "Fiction";
        String book3Series = "N/A";
        int book3NumberOfPages = 502;
        int book3GoodReadsRating = 5;

        TBRBook book3 = new TBRBook(book3Title, book3Author, book3Genre, book3Series, book3NumberOfPages, book3GoodReadsRating); //Store the new book
        data.storeNewTBRBook(book3);

        TBRBook expected = book1;
        TBRBook actual = data.getBookWithLowestPageCount();

        assertEquals(expected, actual);

    }

    @Test
    public void getLowestPgCountAllDifferent() {
        String book1Title = "Encyclopedia";
        String book1Author = "John Doe";
        String book1Genre = "Non-fiction";
        String book1Series = "N/A";
        int book1NumberOfPages = 20;
        int book1GoodReadsRating = 2;
        TBRBook book1 = new TBRBook(book1Title, book1Author, book1Genre, book1Series, book1NumberOfPages, book1GoodReadsRating); //Store the new book
        data.storeNewTBRBook(book1);

        String book2Title = "Textbook";
        String book2Author = "Jane Doe";
        String book2Genre = "Non-fiction";
        String book2Series = "N/A";
        int book2NumberOfPages = 1050;
        int book2GoodReadsRating = 1;
        TBRBook book2 = new TBRBook(book2Title, book2Author, book2Genre, book2Series, book2NumberOfPages, book2GoodReadsRating); //Store the new book
        data.storeNewTBRBook(book2);

        String book3Title = "Kafka By The Shore";
        String book3Author = "Haruki Murakami";
        String book3Genre = "Fiction";
        String book3Series = "N/A";
        int book3NumberOfPages = 158;
        int book3GoodReadsRating = 5;

        TBRBook book3 = new TBRBook(book3Title, book3Author, book3Genre, book3Series, book3NumberOfPages, book3GoodReadsRating); //Store the new book
        data.storeNewTBRBook(book3);

        TBRBook expected = book1;
        TBRBook actual = data.getBookWithLowestPageCount();

        assertEquals(expected, actual);

    }

    //The following two tests don't work as they were created before we implemented the GUI. This method changed to return a HashMap instead of a string to work with our GUI.

//    @Test
//    public void genreAnalyticsString3DifGenre() {
//        String book1Title = "Lord of the Rings: Fellowship of the Ring";
//        String book1Author = "J.R.R. Tolkien";
//        String book1Genre = "Fantasy";
//        String book1Series = "Lord of the Rings";
//        int book1NumberOfPages = 336;
//        int book1GoodReadsRating = 5;
//        TBRBook book1 = new TBRBook(book1Title, book1Author, book1Genre, book1Series, book1NumberOfPages, book1GoodReadsRating); //Store the new book
//        data.storeNewTBRBook(book1);
//
//        String book2Title = "Fahrenheit 451";
//        String book2Author = "Ray Bradbury";
//        String book2Genre = "Sci-fi";
//        String book2Series = "N/A";
//        int book2NumberOfPages = 223;
//        int book2GoodReadsRating = 4;
//        TBRBook book2 = new TBRBook(book2Title, book2Author, book2Genre, book2Series, book2NumberOfPages, book2GoodReadsRating); //Store the new book
//        data.storeNewTBRBook(book2);
//
//        String book3Title = "Norwegian Wood";
//        String book3Author = "Haruki Murakami";
//        String book3Genre = "Fiction";
//        String book3Series = "N/A";
//        int book3NumberOfPages = 158;
//        int book3GoodReadsRating = 3;
//
//        TBRBook book3 = new TBRBook(book3Title, book3Author, book3Genre, book3Series, book3NumberOfPages, book3GoodReadsRating); //Store the new book
//        data.storeNewTBRBook(book3);
//
//        int option = 2;
//
//        String expected = String.format("%-20s%s\n-----------------------------------\n", "GENRE", "% OF TOTAL") +
//                String.format("%-20s%s","Sci-fi","33.33%\n") +
//                String.format("%-20s%s","Fantasy","33.33%\n") +
//                String.format("%-20s%s","Fiction","33.33%\n");
//
//        String actual = data.getGenreAnalytics(option);
//
//        assertEquals(expected,actual);
//    }
//
//    @Test
//    public void genreAnalyticsUnevenSplit() {
//        String book1Title = "Lord of the Rings: Fellowship of the Ring";
//        String book1Author = "J.R.R. Tolkien";
//        String book1Genre = "Fantasy";
//        String book1Series = "Lord of the Rings";
//        int book1NumberOfPages = 336;
//        int book1GoodReadsRating = 5;
//        TBRBook book1 = new TBRBook(book1Title, book1Author, book1Genre, book1Series, book1NumberOfPages, book1GoodReadsRating); //Store the new book
//        data.storeNewTBRBook(book1);
//
//        String book2Title = "Fahrenheit 451";
//        String book2Author = "Ray Bradbury";
//        String book2Genre = "Sci-fi";
//        String book2Series = "N/A";
//        int book2NumberOfPages = 223;
//        int book2GoodReadsRating = 4;
//        TBRBook book2 = new TBRBook(book2Title, book2Author, book2Genre, book2Series, book2NumberOfPages, book2GoodReadsRating); //Store the new book
//        data.storeNewTBRBook(book2);
//
//        String book3Title = "Ender's Game";
//        String book3Author = "Orson Scott Card";
//        String book3Genre = "Sci-fi";
//        String book3Series = "N/A";
//        int book3NumberOfPages = 450;
//        int book3GoodReadsRating = 3;
//        TBRBook book3 = new TBRBook(book3Title, book3Author, book3Genre, book3Series, book3NumberOfPages, book3GoodReadsRating); //Store the new book
//        data.storeNewTBRBook(book3);
//
//        String book4Title = "Norwegian Wood";
//        String book4Author = "Haruki Murakami";
//        String book4Genre = "Fiction";
//        String book4Series = "N/A";
//        int book4NumberOfPages = 158;
//        int book4GoodReadsRating = 3;
//
//        TBRBook book4 = new TBRBook(book4Title, book4Author, book4Genre, book4Series, book4NumberOfPages, book4GoodReadsRating); //Store the new book
//        data.storeNewTBRBook(book4);
//
//        int option = 2;
//
//        String expected = String.format("%-20s%s\n-----------------------------------\n", "GENRE", "% OF TOTAL") +
//                String.format("%-20s%s","Sci-fi","50.00%\n") +
//                String.format("%-20s%s","Fantasy","25.00%\n") +
//                String.format("%-20s%s","Fiction","25.00%\n");
//
//        String actual = data.getGenreAnalytics(option);
//
//        assertEquals(expected,actual);
//    }
}