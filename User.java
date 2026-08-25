import java.util.ArrayList;
import java.util.List;

public class User {

    private String username;
    private String email;

    private List<Media> purchasedMedia;
    private List<Media> shoppingCart;

    public User(String username, String email) {
        this.username = username;
        this.email = email;

        purchasedMedia = new ArrayList<>();
        shoppingCart = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public List<Media> getPurchasedMedia() {
        return purchasedMedia;
    }

    public List<Media> getShoppingCart() {
        return shoppingCart;
    }

    public void addToCart(Media media) {

        if (media != null) {
            shoppingCart.add(media);

            System.out.println(
                    media.getTitle() +
                            " added to " +
                            username +
                            "'s shopping cart."
            );
        }
    }

    public void removeFromCart(Media media) {

        if (shoppingCart.remove(media)) {

            System.out.println(
                    media.getTitle() +
                            " removed from the shopping cart."
            );

        } else {

            System.out.println(
                    "Media not found in shopping cart."
            );
        }
    }

    public void checkout() {

        if (shoppingCart.isEmpty()) {
            System.out.println("Shopping cart is empty.");
            return;
        }

        for (Media media : shoppingCart) {

            if (media instanceof Book) {

                Book book = (Book) media;

                if (book.getQuantity() > 0) {

                    book.decreaseStock();
                    purchasedMedia.add(book);

                } else {

                    System.out.println(
                            book.getTitle() +
                                    " is out of stock."
                    );
                }

            } else {

                purchasedMedia.add(media);
            }
        }

        shoppingCart.clear();

        System.out.println(
                username + " completed the purchase."
        );
    }
}