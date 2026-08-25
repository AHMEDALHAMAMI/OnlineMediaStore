import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // =========================
        // Create Store
        // =========================

        Store store = new Store();


        // =========================
        // Create Users
        // =========================

        User user1 = new User(
                "Ahmed",
                "ahmed@gmail.com"
        );

        User user2 = new User(
                "Mohammed",
                "mohammed@gmail.com"
        );

        store.addUser(user1);
        store.addUser(user2);


        // =========================
        // Create Books
        // =========================

        Book book1 = new Book(
                "Java Programming",
                "James Gosling",
                "ISBN001",
                80.0,
                5
        );

        Novel novel1 = new Novel(
                "The Hobbit",
                "J.R.R. Tolkien",
                "ISBN002",
                50.0,
                10,
                "Fantasy"
        );

        AcademicBook academicBook1 = new AcademicBook(
                "Clean Code",
                "Robert Martin",
                "ISBN003",
                100.0,
                3,
                "Computer Science"
        );


        // =========================
        // Create Movies
        // =========================

        Movie movie1 = new Movie(
                "Inception",
                "Christopher Nolan",
                "ISBN004",
                40.0,
                148
        );

        Movie movie2 = new Movie(
                "Interstellar",
                "Christopher Nolan",
                "ISBN005",
                45.0,
                169
        );

        Movie movie3 = new Movie(
                "Another Movie",
                "Steven Spielberg",
                "ISBN006",
                35.0,
                100
        );


        // =========================
        // Create Music
        // =========================

        Music music1 = new Music(
                "Album 1",
                "Artist A",
                "ISBN007",
                15.0,
                "Artist A"
        );

        Music music2 = new Music(
                "Album 2",
                "Artist A",
                "ISBN008",
                8.0,
                "Artist A"
        );

        Music music3 = new Music(
                "Album 3",
                "Artist B",
                "ISBN009",
                12.0,
                "Artist B"
        );


        // =========================
        // Add Media to Store
        // =========================

        store.addMedia(book1);
        store.addMedia(novel1);
        store.addMedia(academicBook1);

        store.addMedia(movie1);
        store.addMedia(movie2);
        store.addMedia(movie3);

        store.addMedia(music1);
        store.addMedia(music2);
        store.addMedia(music3);


        // =========================
        // Add Reviews
        // =========================

        novel1.addReview(
                new Review(
                        "Ahmed",
                        5,
                        "Excellent book!"
                )
        );

        novel1.addReview(
                new Review(
                        "Mohammed",
                        5,
                        "Amazing book!"
                )
        );

        academicBook1.addReview(
                new Review(
                        "Ahmed",
                        4,
                        "Very useful book."
                )
        );


        // =========================
        // Display Media
        // =========================

        System.out.println("\n========== MEDIA ==========");

        store.displayMedia();


        // =========================
        // Display Ratings
        // =========================

        System.out.println("\n========== RATINGS ==========");

        System.out.println(
                novel1.getTitle() +
                        " average rating: " +
                        novel1.getAverageRating()
        );

        System.out.println(
                novel1.getTitle() +
                        " type: " +
                        novel1.getMediaType()
        );


        // =========================
        // Add Media to Shopping Cart
        // =========================

        System.out.println("\n========== SHOPPING CART ==========");

        novel1.purchase(user1);

        movie1.watch(user1);

        music1.listen(user1);


        // =========================
        // Display Shopping Cart
        // =========================

        System.out.println("\nShopping Cart:");

        for (Media media : user1.getShoppingCart()) {

            System.out.println(
                    media.getTitle() +
                            " - " +
                            media.getMediaType()
            );
        }


        // =========================
        // Remove Movie from Cart
        // =========================

        System.out.println("\n========== REMOVE FROM CART ==========");

        user1.removeFromCart(movie1);


        // =========================
        // Checkout
        // =========================

        System.out.println("\n========== CHECKOUT ==========");

        user1.checkout();


        // =========================
        // Display Purchased Media
        // =========================

        System.out.println("\n========== PURCHASED MEDIA ==========");

        for (Media media : user1.getPurchasedMedia()) {

            System.out.println(
                    media.getTitle() +
                            " - " +
                            media.getMediaType()
            );
        }


        // =========================
        // Search for a Book
        // =========================

        System.out.println("\n========== SEARCH BOOK ==========");

        Book foundBook = store.searchBook("The Hobbit");

        if (foundBook != null) {

            System.out.println("Book found:");
            System.out.println(foundBook);

        } else {

            System.out.println("Book not found.");
        }


        // =========================
        // Restock Book
        // =========================

        System.out.println("\n========== RESTOCK ==========");

        System.out.println(
                "Current quantity: " +
                        book1.getQuantity()
        );

        book1.restock(5);

        System.out.println(
                "New quantity: " +
                        book1.getQuantity()
        );


        // =========================
        // Movie Recommendations
        // =========================

        System.out.println("\n========== MOVIE RECOMMENDATIONS ==========");

        List<Movie> movieCatalog = new ArrayList<>();

        movieCatalog.add(movie1);
        movieCatalog.add(movie2);
        movieCatalog.add(movie3);

        List<Movie> recommendations =
                movie1.recommendSimilarMovies(movieCatalog);

        for (Movie movie : recommendations) {

            System.out.println(
                    movie.getTitle()
            );
        }


        // =========================
        // Music Playlist
        // =========================

        System.out.println("\n========== MUSIC PLAYLIST ==========");

        List<Music> musicCatalog = new ArrayList<>();

        musicCatalog.add(music1);
        musicCatalog.add(music2);
        musicCatalog.add(music3);

        List<Music> playlist =
                music1.generatePlaylist(musicCatalog);

        for (Music music : playlist) {

            System.out.println(
                    music.getTitle()
            );
        }


        // =========================
        // Display Users
        // =========================

        System.out.println("\n========== USERS ==========");

        store.displayUsers();
    }
}