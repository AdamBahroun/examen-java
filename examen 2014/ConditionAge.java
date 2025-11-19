
public class ConditionAge implements ConditionAcces {
    private int ageMin;
    
    public ConditionAge(int ageMin) {
        this.ageMin=ageMin;
    }
    public boolean accesPossible(Personne p) {
        return p.getAge() > ageMin;
    }
    public int getAgeMin() {
        return ageMin;
    }
}