package ca.ucalgary.rebeccaglover.groupprojectui2.objects;

public class CompletedBook extends Book {
    private int personalRating;

    public CompletedBook(String title, String author, String genre, String series, int numberOfPages, int personalRating) {
        super(title, author, genre, series, numberOfPages);
        this.personalRating = personalRating;
    }

    public int getPersonalRating() {
        return personalRating;
    }

    public void setPersonalRating(int personalRating) {
        this.personalRating = personalRating;
    }

    @Override
    public String toString() {
        return "Core.objects.CompletedBook{" +
                "personalRating=" + personalRating +
                '}';
    }
}
