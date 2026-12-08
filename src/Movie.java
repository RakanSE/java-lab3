public class Movie extends Media {

    private int duration;

    public Movie(String title, String auteur, String ISBN, double price, int duration){
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public void setDuration(int duration) { this.duration = duration;}

    public int getDuration() { return duration;}

    public void watch(User user){
        user.addPurchasedMedia(this);
        System.out.println(user.getUsername() + " is watching " + getTitle());
    }

    public Movie[] recommendSimilarMovies(Movie[] movieCatalog){
        int count = 0;
        for (int i = 0; i < movieCatalog.length; i++){
            if (movieCatalog[i] != this && movieCatalog[i].getAuteur().equals(getAuteur())){
                count++;
            }
        }

        Movie[] similar = new Movie[count];
        int index = 0;
        for (int i = 0; i < movieCatalog.length; i++){
            if (movieCatalog[i] != this && movieCatalog[i].getAuteur().equals(getAuteur())){
                similar[index] = movieCatalog[i];
                index++;
            }
        }
        return similar;
    }

    public String getMediaType(){
        if (duration >= 120){
            return "Long Movie";
        }
        else {
            return "Movie";
        }
    }

    public String toString(){
        return super.toString() + ", Duration: " + duration + " min";
    }
}
