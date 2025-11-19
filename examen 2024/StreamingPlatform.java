public class StreamingPlatform{
      private Content[] contents;
    private User[] users;
    private int nbContents;
    private int nbUsers;

    public StreamingPlatform(Content[] contents, User[] users, int nbContents, int nbUsers) {
        this.contents=contents;
        this.users=users;
        this.nbContents=nbContents;
        this.nbUsers=nbUsers;
    }
    public void addContent(Content content){
            contents[nbContents]=content;
            nbContents++;
    }
    public void addUser(User user) {
            users[nbUsers]=user;
            nbUsers++;
        
    }
    public Content findContent(String title){
        for(int i=0;i<nbContents;i++){
            if(contents[i].getTitle().equals(title)){
                return contents[i];
            }
        }
        System.out.println("n'existe oas ");
        return null;
    }
    public void playContent(User user, String title){
        Content content=findContent(title);
        if(content!=null){
            if(user.canPlay(content)){
                content.play();
                user.addWatchedContent(content);
            }else{
                System.out.println("L'utilisateur n'a pas la permission de lire ce contenu.");
            }
        }
    
    }
    public Content[] getRecommendations(User user) {
    Content[] recs=new Content[10];
    int count=0;
    String[] genres=user.getWatchedGenres();
    for (int i=0; i < nbContents && count < 10; i++) {
        Content c=contents[i];
        boolean watched=false;
        for (int j=0; j<user.getNbWatched(); j++) {
            if (user.getWatchedContent()[j]==c) {
                watched=true;
                break;
            }
        }
        if (!watched) {
            for (String g : genres) {
                if (c.getGenre().equals(g)) {
                    recs[count++]=c;
                    break;
                }
            }
        }
    }
    Content[] result=new Content[count];
    for (int i=0;i<count;i++) {
        result[i]=recs[i];
    }
    return result;
}
}