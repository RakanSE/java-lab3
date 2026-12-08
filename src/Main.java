import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {

        Store store = new Store();

        Book b1 = new Book("Clean Code", "Robert Martin", "111", 50, 5);
        Novel n1 = new Novel("The Alchemist", "Paulo Coelho", "222", 30, 3, "Fiction");
        AcademicBook a1 = new AcademicBook("Java Basics", "Ahmed Ali", "333", 80, 2, "Programming");

        Movie m1 = new Movie("Inception", "Nolan", "444", 20, 148);
        Movie m2 = new Movie("Interstellar", "Nolan", "555", 25, 169);
        Movie m3 = new Movie("Toy Story", "Lasseter", "666", 15, 81);

        Music mu1 = new Music("Song A", "Studio X", "777", 12, "Adele");
        Music mu2 = new Music("Song B", "Studio X", "888", 5, "Adele");
        Music mu3 = new Music("Song C", "Studio Y", "999", 8, "Coldplay");

        store.addMedia(b1);
        store.addMedia(n1);
        store.addMedia(a1);
        store.addMedia(m1);
        store.addMedia(m2);
        store.addMedia(m3);
        store.addMedia(mu1);
        store.addMedia(mu2);
        store.addMedia(mu3);

        User u1 = new User("Rakan", "rakan@gmail.com");
        User u2 = new User("Sara", "sara@gmail.com");

        store.addUser(u1);
        store.addUser(u2);

        store.displayUsers();

        System.out.println("======================================");

        store.displayMedias();

        System.out.println("======================================");

        // Shopping cart
        u1.addToCart(b1);
        u1.addToCart(m1);
        u1.addToCart(mu1);
        u1.removeFromCart(mu1);
        u1.checkOut();

        System.out.println("Purchased: " + u1.getPurchaseCount() + " items");
        System.out.println("Stock of " + b1.getTitle() + ": " + b1.getStock());


        System.out.println("======================================");

        // Reviews
        n1.addReview(new Review("Rakan", 5, "Amazing"));
        n1.addReview(new Review("Sara", 4, "Good"));
        n1.addReview(new Review("Ali", 5, "Loved it"));

        System.out.println("Average rating of " + n1.getTitle() + ": " + n1.getAverageRating());
        System.out.println(n1.getMediaType());

        b1.addReview(new Review("Sara", 3, "Ok"));
        System.out.println("Average rating of " + b1.getTitle() + ": " + b1.getAverageRating());
        System.out.println(b1.getMediaType());


        System.out.println("======================================");

        // Restock
        a1.restock(10);

        System.out.println("======================================");

        // Movies
        m3.watch(u2);
        System.out.println(m1.getMediaType());
        System.out.println(m3.getMediaType());

        Movie[] movieCatalog = {m1, m2, m3};
        System.out.println("Similar to " + m1.getTitle() + ":");
        Movie[] similar = m1.recommendSimilarMovies(movieCatalog);
        for (int i = 0; i < similar.length; i++){
            System.out.println(similar[i].getTitle());
        }

        System.out.println("======================================");

        // Music
        mu2.listen(u2);
        System.out.println(mu1.getMediaType());
        System.out.println(mu2.getMediaType());

        ArrayList<Music> musicCatalog = new ArrayList<>();
        musicCatalog.add(mu1);
        musicCatalog.add(mu2);
        musicCatalog.add(mu3);
        System.out.println("Playlist for " + mu1.getArtist() + ":");
        ArrayList<Music> playlist = mu1.generatePlaylist(musicCatalog);
        for (int i = 0; i < playlist.size(); i++){
            System.out.println(playlist.get(i).getTitle());
        }

        System.out.println("======================================");

        // Search
        Book found = store.searchBook("the alchemist");
        if (found != null){
            System.out.println("Found: " + found);
        }
        else {
            System.out.println("Book not found");
        }

        Book notFound = store.searchBook("Harry Potter");
        if (notFound != null){
            System.out.println("Found: " + notFound);
        }
        else {
            System.out.println("Book not found");
        }
    }
}
