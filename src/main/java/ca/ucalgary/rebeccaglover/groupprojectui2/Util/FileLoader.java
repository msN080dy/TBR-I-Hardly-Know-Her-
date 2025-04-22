package ca.ucalgary.rebeccaglover.groupprojectui2.Util;

import ca.ucalgary.rebeccaglover.groupprojectui2.Data;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.CompletedBook;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileLoader {

    /**
     * @param file, which is the file the function reads from
     * @author Aanya
     * This will look through a file, line by line, and store the contents as data that the code can access
     * First a title for read books, after which each line until the title fo TBR books is a new book, its information seperated by commans
     * the order of book lines: Title, Author, genre, series, numberofpages, and rating
     */
    public static Data load(File file) {
        Data data = new Data();
        try (Scanner scanner = new Scanner(file)) {
            String line = scanner.nextLine();
            if (!line.equals("Completed Books")) { //searches for title
                System.err.println("Couldn't find the completed books title");
                return null;
            }
            boolean foundTBR = false;
            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                if (line.equals("TBR Books")) { //if it sees the next title, this loop breaks
                    foundTBR = true;
                    break;
                }
                String[] parts = line.split(","); //each piece of info about the book is seperated by commas
                if (parts.length != 6) {
                    System.err.println("The entry was the wrong length");
                    return null;
                }
                String name = parts[0];
                String author = parts[1];
                String genre = parts[2];
                String series = parts[3];
                int numberOfPages = Integer.parseInt(parts[4]);
                int personalRating = Integer.parseInt(parts[5]);
                CompletedBook cb = new CompletedBook(name, author, genre, series, numberOfPages, personalRating); //creates new object book, with given info
                data.storeNewCompletedBook(cb); //stores the book in data
            }
            if (!foundTBR) {
                System.err.println("Couldn't find the TBR books title"); //from here it's the same but for TBR books
                return null;
            }
            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length != 6) {
                    System.err.println("The entry was the wrong length");
                    return null;
                }
                String name = parts[0];
                String author = parts[1];
                String genre = parts[2];
                String series = parts[3];
                int numberOfPages = Integer.parseInt(parts[4]);
                int GRrating = Integer.parseInt(parts[5]);
                TBRBook tb = new TBRBook(name, author, genre, series, numberOfPages, GRrating);
                data.storeNewTBRBook(tb);
            }
        } catch (IOException ioe) {
            System.err.print("Exeption occured");
            return null;
        }
        return data; //returns the data
    }
}
