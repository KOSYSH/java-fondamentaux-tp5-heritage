package entities;

public class Roman extends Livre {
    private final double prix;

    public Roman(String titre, String auteur, int nbrPages, double prix) {
        super(titre, auteur, nbrPages);
        this.prix = prix;
    }

    @Override
    public String toString() {
        return "Roman " + super.toString() + ", prix : " + prix;
    }
}
