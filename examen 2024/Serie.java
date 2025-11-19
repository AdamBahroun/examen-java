public class Serie extends Content{
    private int nbp;
    private int dp;
    public Serie(String title, String genre, boolean isFree, int nbp,int dp) {
        super(title, genre, isFree);
        this.nbp=nbp;
        this.dp=dp;
    }
    public void afficheDetails(){
        System.out.println("Série: " + getTitle() + ", Genre: " + getGenre() + ", Nombre d'épisodes: " + nbp + ", Gratuit: " + isFree());
    }
    public int getNbp() {
        return nbp;
    }
    public int getDp() {
        return dp;
    }
    public int getDuration() {
        return nbp*dp;
    }
    
}
