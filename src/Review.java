public class Review {

    private String username;
    private int rating;
    private String comment;

    public Review (String username, int rating, String comment){

        this.username = username;
        this.rating = rating;
        this.comment = comment;
    }

    public void setUsername (String username) { this.username = username;}

    public String getUsername() { return username;}


    public void setRating (int rating) { this.rating = rating;}

    public int getRating() { return  rating;}


    public void setComment (String comment) { this.comment = comment;}

    public String getComment() { return comment;}

}
