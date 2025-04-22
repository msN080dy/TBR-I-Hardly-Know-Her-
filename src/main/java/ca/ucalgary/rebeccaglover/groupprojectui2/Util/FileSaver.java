package ca.ucalgary.rebeccaglover.groupprojectui2.Util;

import ca.ucalgary.rebeccaglover.groupprojectui2.Data;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.CompletedBook;
import ca.ucalgary.rebeccaglover.groupprojectui2.objects.TBRBook;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


public class FileSaver {

    /**
     * @param file, this is the file that the information is being saved to
     * @param data, this is the data that is being written onto the file
     * @author Aanya
     * This will save all the data to a given file
     * The formatting will be: First a title for read books, after which each line until the title fo TBR books is a new book, its information seperated by commans
     * the order of book lines: Title, Author, genre, series, numberofpages, and rating
     */
    public static boolean save(File file, Data data) {
        try (FileWriter fw = new FileWriter(file)) {
            fw.write("Completed Books\n"); //title first
            for (CompletedBook cb : data.getcompletedBooksList()) { //for each book, it adds a line with its info
                fw.write(String.format("%s,%s,%s,%s,%s,%s\n", cb.getTitle(), cb.getAuthor(), cb.getGenre(), cb.getSeries(), cb.getNumberOfPages(), cb.getPersonalRating()));
            }

            fw.flush();
            fw.write("TBR Books\n"); //title first
            for (TBRBook tb : data.getTBRBooksList()) { //for each book, it adds a line with its info
                fw.write(String.format("%s,%s,%s,%s,%s,%s\n", tb.getTitle(), tb.getAuthor(), tb.getGenre(), tb.getSeries(), tb.getNumberOfPages(), tb.getGoodReadsRating()));
            }

            fw.flush();
        } catch (IOException ioe) {
            return false;
        }
        return true; //true means it ran smoothly
    }
}
