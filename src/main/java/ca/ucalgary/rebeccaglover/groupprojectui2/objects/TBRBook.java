package ca.ucalgary.rebeccaglover.groupprojectui2.objects;

public class TBRBook extends Book {

    private int goodReadsRating;

    public TBRBook(String title, String author, String genre, String series, int numberOfPages, int goodReadsRating) {
        super(title, author, genre, series, numberOfPages);
        this.goodReadsRating = goodReadsRating;
    }

    public int getGoodReadsRating() {
        return goodReadsRating;
    }

    @Override
    public String toString() {
        return "Core.objects.TBRBook{" +
                "goodReadsRating=" + goodReadsRating +
                '}';
    }
}
