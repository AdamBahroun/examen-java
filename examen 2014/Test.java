public class Test {
    public static void main(String[] args) {
        ParcAttraction parc=new ParcAttraction("Aventura Park", 10);
        ConditionAge conditionEnfant=new ConditionAge(5);
        ConditionAge conditionAdulte=new ConditionAge(12);
        Attraction manègeEnfant=new Attraction("Petit train", 5.0, conditionEnfant);
        Attraction grandHuit=new Attraction("Grand Huit", 15.0, conditionAdulte);
        parc.ajouteAttraction(manègeEnfant);
        parc.ajouteAttraction(grandHuit);
        Personne enfant=new Personne("salah", 6, 120);
        Personne adulte=new Personne("rayan", 25, 175);
        Personne bébé=new Personne("tayeb", 3, 95);
        manègeEnfant.utilise(enfant);
        grandHuit.utilise(adulte);   
        grandHuit.utilise(bébé);
        parc.affiche();
    }
}