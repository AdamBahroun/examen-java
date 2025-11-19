public class User{
    private String name;
    private boolean isSubscribed;
    private Content[] watchedContent;
    private int nbWatched;
    final int MAX_WATCHED=100;
    public User(String name, boolean isSubscribed, Content[] watchedContent, int nbWatched) {
        this.name=name;
        this.isSubscribed=isSubscribed;
        this.watchedContent=watchedContent;
        this.nbWatched=nbWatched;
    }
    public boolean canPlay(Content content){
        return isSubscribed || content.isFree();
    }
    public void addWatchedContent(Content content){
        if(nbWatched<MAX_WATCHED){
            watchedContent[nbWatched]=content;
            nbWatched++;
        }else{
            System.out.println("Liste de contenus regardés pleine.");
        }
    }
    public Content[] getWatchedContent() {
        return watchedContent;
    }
    public int getNbWatched() {
        return nbWatched;
    }
    public String[] getWatchedGenres(){
        String[] genres=new String[nbWatched];
        for(int i=0;i<nbWatched;i++){
            boolean exist=false;
            for(int j=0; j<genres.length;j++){
                if(watchedContent[i].getGenre()==genres[i]){
                    exist=true;
                    break;
                }}
            if (!exist){
            genres[i]=watchedContent[i].getGenre();}
            }
        return genres;
    }
}