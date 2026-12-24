package entities;

public class Revue extends Document {
    private final String mois;
    private final int annee;

    public Revue(String titre, String mois, int annee) {
        super(titre);
        this.mois = mois;
        this.annee = annee;
    }

    @Override
    public String toString() {
        return "Revue " + super.toString() + ", " + mois + " " + annee;
    }
}
