package ca.ucalgary.rebeccaglover.groupprojectui2.comparators;

import ca.ucalgary.rebeccaglover.groupprojectui2.objects.Book;

import java.util.Comparator;

public class BookGenreComparator implements Comparator<Book> {
    @Override
    public int compare(Book o1, Book o2) {
        int comparison = o1.getGenre().compareToIgnoreCase(o2.getGenre());
        if (comparison != 0) {
            return comparison;
        }
        return o1.compareTo(o2);
    }
}
