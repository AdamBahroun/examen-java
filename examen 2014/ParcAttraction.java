public class ParcAttraction {
    private String nom;
    private Attraction[] lesAttractions;
    private int nb_attraction;
    private int taille;
    
    public ParcAttraction(String nom, int taille) {
        this.nom=nom;
        this.taille=taille;
        this.lesAttractions=new Attraction[taille];
        this.nb_attraction=0;
    }
    public void ajouteAttraction(Attraction a){
        if(nb_attraction<taille){
            lesAttractions[nb_attraction]=a;
            nb_attraction++;
        } else {
            System.out.println("Capacité maximale d'attractions atteinte.");   
        }
    }
    public float getRecette(){
        float s=0;
        for (int i=0; i < lesAttractions.length; i++) {
            s+=lesAttractions[i].getRecette();
        }
        return s;
    }
    public void affiche(){
        for (int i=0; i < nb_attraction; i++) {
            lesAttractions[i].affiche();        }
    }

}