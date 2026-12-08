import java.util.ArrayList;

public class Music extends Media {

    private String artist;

    public Music(String title, String auteur, String ISBN, double price, String artist){
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }

    public void setArtist(String artist) { this.artist = artist;}

    public String getArtist() { return artist;}

    public void listen(User user){
        System.out.println(user.getUsername() + " is listening to " + getTitle());
    }

    public ArrayList<Music> generatePlaylist(ArrayList<Music> musicCatalog){
        ArrayList<Music> playlist = new ArrayList<>();
        for (int i = 0; i < musicCatalog.size(); i++){
            if (musicCatalog.get(i).getArtist().equals(artist)){
                playlist.add(musicCatalog.get(i));
            }
        }
        return playlist;
    }

    public String getMediaType(){
        if (getPrice() >= 10){
            return "Premium Music";
        }
        else {
            return "Music";
        }
    }

    public String toString(){
        return super.toString() + ", Artist: " + artist;
    }
}