import java.util.ArrayList;
public class Book extends Media{

    private int stock;
    private Review[] reviews = new Review[100];
    private int reviewCount = 0;


    public Book(String title, String auteur, String ISBN, double price, int stock){
        super(title, auteur, ISBN, price);
        this.stock = stock;
    }

    public void setStock (int stock) { this.stock = stock;}

    public int getStock() { return stock;}

    public void addReview(Review r){
        if (reviewCount < reviews.length){
            reviews[reviewCount] = r;
            reviewCount++;
        }
        else {
            System.out.println("Reviews list is full!");
        }
    }

    public double getAverageRating(){
        if (reviewCount == 0){
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < reviewCount; i++){
            sum = sum + reviews[i].getRating();
        }
        return sum / reviewCount;
    }

    public void purchase(User user){
        if (stock > 0){
            user.addPurchasedMedia(this);
            stock--;
        }
        else {
            System.out.println(getTitle() + " is out of stock!");
        }
    }

    public boolean isBestSeller(){
        return getAverageRating() >= 4.5;
    }

    public void restock(int quantity){
        stock = stock + quantity;
        System.out.println(getTitle() + " restocked, new stock: " + stock);
    }

    public String getMediaType(){
        if (isBestSeller()){
            return "Bestselling Book";
        }
        else {
            return "Book";
        }
    }

    public String toString(){
        return super.toString() + ", Stock: " + stock + ", Rating: " + getAverageRating();
    }
}


