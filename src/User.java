public class User {

    private String username;
    private String email;
    private Media[] purchaseMediaList = new Media[100];
    private int purchaseCount = 0;
    private Media[] shoppingCart = new Media[100];
    private int cartCount = 0;

    public User (String username, String email){
        this.username = username;
        this.email = email;
    }

    public void setUsername(String username) { this.username = username;}

    public String getUsername() { return username;}


    public void setEmail (String email) { this.email = email;}

    public String getEmail() { return email;}


    public Media[] getPurchaseMediaList() { return purchaseMediaList;}

    public int getPurchaseCount() { return purchaseCount;}

    public Media[] getShoppingCart() { return shoppingCart;}

    public int getCartCount() { return cartCount;}

    public void addPurchasedMedia(Media media){
        if (purchaseCount < purchaseMediaList.length){
            purchaseMediaList[purchaseCount] = media;
            purchaseCount++;
        }
    }

    public void addToCart(Media media){
        if (cartCount < shoppingCart.length){
            shoppingCart[cartCount] = media;
            cartCount++;
            System.out.println(media.getTitle() + " added to cart");
        }
        else {
            System.out.println("Cart is full!");
        }
    }

    public void removeFromCart(Media media){
        for (int i = 0; i < cartCount; i++){
            if (shoppingCart[i] == media){
                for (int j = i; j < cartCount - 1; j++){
                    shoppingCart[j] = shoppingCart[j + 1];
                }
                shoppingCart[cartCount - 1] = null;
                cartCount--;
                System.out.println(media.getTitle() + " removed from cart");
                return;
            }
        }
        System.out.println(media.getTitle() + " is not in the cart");
    }

    public void checkOut(){
        for (int i = 0; i < cartCount; i++){
            Media m = shoppingCart[i];
            if (m instanceof Book){
                Book b = (Book) m;
                b.purchase(this);
            }
            else {
                addPurchasedMedia(m);
            }
            shoppingCart[i] = null;
        }
        cartCount = 0;
        System.out.println("Checkout completed!");
    }

    public String toString(){
        return "User: " + username + ", Email: " + email;
    }
}
