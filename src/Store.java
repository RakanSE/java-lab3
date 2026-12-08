public class Store {

    private User[] users = new User[100];
    private int userCount = 0;
    private Media[] medias = new Media[100];
    private int mediaCount = 0;

    public void addUser(User user){
        if (userCount < users.length){
            users[userCount] = user;
            userCount++;
        }
        else {
            System.out.println("Users list is full!");
        }
    }

    public void displayUsers(){
        System.out.println("Users:");
        for (int i = 0; i < userCount; i++){
            System.out.println(users[i]);
        }
    }

    public void addMedia(Media media){
        if (mediaCount < medias.length){
            medias[mediaCount] = media;
            mediaCount++;
        }
        else {
            System.out.println("Medias list is full!");
        }
    }

    public void displayMedias(){
        System.out.println("Available medias:");
        for (int i = 0; i < mediaCount; i++){
            System.out.println(medias[i]);
        }
    }

    public Book searchBook(String title){
        for (int i = 0; i < mediaCount; i++){
            Media m = medias[i];
            if (m instanceof Book && m.getTitle().equalsIgnoreCase(title)){
                return (Book) m;
            }
        }
        return null;
    }
}