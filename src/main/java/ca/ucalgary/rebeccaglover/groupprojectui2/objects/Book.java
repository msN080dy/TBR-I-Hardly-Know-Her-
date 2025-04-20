package ca.ucalgary.rebeccaglover.groupprojectui2.objects;


import java.util.Comparator;

/**
 *
 * @author Rebecca
 *
 *
 * abstract class Book with the common attributes of TBR book and a Completed book.
 * This class serves as the parent class for out book subclasses, TBRbook and CompletedBook.
 *
 */
public abstract class Book implements Comparable<Book> {
    private String title;
    private String author;
    private String genre;
    private String series;
    private int numberOfPages;

    /**
     * @author Rebecca
     *
     * Constructor for a book object
     *
     * @param title the title of the book
     * @param author the author of the book
     * @param genre the genre of the book
     * @param series the series the book belongs to
     * @param numberOfPages the number of pages in the book
     */
    public Book(String title, String author, String genre, String series, int numberOfPages) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.series = series;
        this.numberOfPages = numberOfPages;
    }

    //GETTER AND SETTERS FOR ATTRIBUTES OF BOOK

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    /**
     * @author Rebecca
     *
     * @return a string representation of the book
     */
    @Override
    public String toString() {
        return "Core.objects.Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                ", series='" + series + '\'' +
                ", numberOfPages=" + numberOfPages +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Book other = (Book) o;
        //Just checking for duplicates based on title.
        //If title is the same, then the object counts as a duplicate
        return this.title.equalsIgnoreCase(other.getTitle());
    }

    @Override
    public int compareTo(Book o) {
        return title.compareToIgnoreCase(o.title);
    }
}
