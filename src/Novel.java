public class Novel extends Book {

    private String genre;

    public Novel(String title, String auteur, String ISBN, double price, int stock, String genre){
        super(title, auteur, ISBN, price, stock);
        this.genre = genre;
    }

    public void setGenre(String genre) { this.genre = genre;}

    public String getGenre() { return genre;}

    public String getMediaType(){
        if (isBestSeller()){
            return "Bestselling Novel";
        }
        else {
            return "Novel";
        }
    }

    public String toString(){
        return super.toString() + ", Genre: " + genre;
    }
}