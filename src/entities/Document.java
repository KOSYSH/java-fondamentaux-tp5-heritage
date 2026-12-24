package entities;

public class Document {
    private static int compteur;
    private final int numEnreg;
    private final String titre;

    public Document(String titre) {
        numEnreg = ++compteur;
        this.titre = titre;
    }

    public int getNumEnreg() {
        return numEnreg;
    }

    public String getTitre() {
        return titre;
    }

    @Override
    public String toString() {
        return "#" + numEnreg + " — " + titre;
    }
}
