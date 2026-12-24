package entities;

public class Manuel extends Livre {
    private final String niveau;

    public Manuel(String titre, String auteur, int nbrPages, String niveau) {
        super(titre, auteur, nbrPages);
        this.niveau = niveau;
    }

    @Override
    public String toString() {
        return "Manuel " + super.toString() + ", niveau : " + niveau;
    }
}
