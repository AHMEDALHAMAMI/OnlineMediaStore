import java.util.ArrayList;
import java.util.List;

public class Store {

    private List<Media> media;
    private List<User> users;

    public Store() {
        media = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addUser(User user) {

        if (user != null) {
            users.add(user);
        }
    }

    public void displayUsers() {

        System.out.println("Registered Users:");

        for (User user : users) {
            System.out.println(
                    user.getUsername() +
                            " - " +
                            user.getEmail()
            );
        }
    }

    public void addMedia(Media media) {

        if (media != null) {
            this.media.add(media);
        }
    }

    public void displayMedia() {

        System.out.println("Available Media:");

        for (Media item : media) {
            System.out.println(item);
        }
    }

    public Book searchBook(String title) {

        for (Media item : media) {

            if (item instanceof Book &&
                    item.getTitle().equalsIgnoreCase(title)) {

                return (Book) item;
            }
        }

        return null;
    }

    public List<Media> getMedia() {
        return media;
    }

    public List<User> getUsers() {
        return users;
    }
}