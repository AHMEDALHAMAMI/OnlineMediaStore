public class Novel extends Book {

    private String genre;

    public Novel(String title, String auteur, String ISBN,
                 double price, int quantity, String genre) {

        super(title, auteur, ISBN, price, quantity);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String getMediaType() {

        if (getAverageRating() >= 4.5) {
            return "Bestselling Novel";
        }

        return "Novel";
    }

    @Override
    public String toString() {

        return super.toString() +
                ", Genre: " + genre +
                ", Type: " + getMediaType();
    }
}