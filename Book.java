import java.util.ArrayList;
import java.util.List;

public class Book extends Media {

    private int quantity;
    private List<Review> reviews;

    public Book(String title, String auteur, String ISBN, double price, int quantity) {
        super(title, auteur, ISBN, price);
        this.quantity = quantity;
        this.reviews = new ArrayList<>();
    }

    public int getQuantity() {
        return quantity;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public double getAverageRating() {

        if (reviews.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for (Review review : reviews) {
            total += review.getRating();
        }

        return total / reviews.size();
    }

    public void purchase(User user) {

        if (quantity > 0) {
            user.addToCart(this);
        } else {
            System.out.println("Book is out of stock.");
        }
    }

    public boolean isBestseller() {
        return getAverageRating() >= 4.5;
    }

    public void restock(int quantity) {

        if (quantity > 0) {
            this.quantity += quantity;

            System.out.println(
                    getTitle() + " has been restocked. " +
                            "New quantity: " + this.quantity
            );
        }
    }

    public void decreaseStock() {

        if (quantity > 0) {
            quantity--;
        }
    }

    @Override
    public String getMediaType() {

        if (isBestseller()) {
            return "Bestselling Book";
        }

        return "Book";
    }

    @Override
    public String toString() {

        return super.toString() +
                ", Quantity: " + quantity +
                ", Average Rating: " + getAverageRating() +
                ", Type: " + getMediaType();
    }
}