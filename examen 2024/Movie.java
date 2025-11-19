public class Movie extends Content{
    private int duree;

    public Movie(String title, String genre, boolean isFree, int duree) {
        super(title, genre, isFree);
        this.duree=duree;
    }
    public void afficheDetails(){
        System.out.println("Film: " + getTitle() + ", Genre: " + getGenre() + ", Durée: " + duree + " minutes, Gratuit: " + isFree());
    }
    public int getDuration() {
        return duree;
    }
    
}