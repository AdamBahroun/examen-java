public class Main {
    public static void main(String[] args) {
        Content[] contents=new Content[10];
        User[] users=new User[10];
        StreamingPlatform netflix=new StreamingPlatform(contents, users, 0, 0);
        
        Movie inception=new Movie("Inception", "Sci-Fi", false, 148);
        Serie strangerThings=new Serie("Stranger Things", "Thriller", false, 25, 50);
        Movie charlieChaplin=new Movie("Charlie Chaplin", "Comedy", true, 75);
        Serie friends=new Serie("Friends", "Comedy", true, 236, 22);
        
        netflix.addContent(inception);
        netflix.addContent(strangerThings);
        netflix.addContent(charlieChaplin);
        netflix.addContent(friends);
        
        Content[] watched1=new Content[100];
        Content[] watched2=new Content[100];
        User imene=new User("Imene", false, watched1, 0);
        User jihene=new User("Jihene", true, watched2, 0);
        
        netflix.addUser(imene);
        netflix.addUser(jihene);
        
        System.out.println("Bienvenue sur notre plateforme de streaming !");
        System.out.println();
        
        System.out.println("Imene (sans abonnement) veut regarder Inception:");
        try {
            netflix.playContent(imene, "Inception");
        } catch (ContentNotFoundException | AccessDeniedException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
        
        System.out.println();
        System.out.println("Imene regarde Charlie Chaplin:");
        try {
            netflix.playContent(imene, "Charlie Chaplin");
        } catch (ContentNotFoundException | AccessDeniedException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
        
        System.out.println();
        System.out.println("Jihene (avec abonnement) regarde Stranger Things:");
        try {
            netflix.playContent(jihene, "Stranger Things");
        } catch (ContentNotFoundException | AccessDeniedException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
        
        System.out.println();
        System.out.println("Jihene regarde Friends:");
        try {
            netflix.playContent(jihene, "Friends");
        } catch (ContentNotFoundException | AccessDeniedException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
        
        System.out.println();
        System.out.println("Jihene cherche un film qui n'existe pas:");
        try {
            netflix.playContent(jihene, "Titanic");
        } catch (ContentNotFoundException | AccessDeniedException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
        
        System.out.println();
        System.out.println("Recommandations pour Jihene:");
        Content[] recommendations=netflix.getRecommendations(jihene);
        if (recommendations.length == 0) {
            System.out.println("Aucune recommandation pour le moment");
        } else {
            for (Content rec : recommendations) {
                rec.afficheDetails();
            }
        }
        
        System.out.println();
        System.out.println("Statistiques:");
        System.out.println("Imene a regardé " + imene.getNbWatched() + " contenu(s)");
        System.out.println("Jihene a regardé " + jihene.getNbWatched() + " contenu(s)");
    }
}