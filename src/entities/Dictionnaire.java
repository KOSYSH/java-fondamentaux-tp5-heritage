package entities;

public class Dictionnaire extends Document {
    private final String langue;

    public Dictionnaire(String titre, String langue) {
        super(titre);
        this.langue = langue;
    }

    @Override
    public String toString() {
        return "Dictionnaire " + super.toString() + ", langue : " + langue;
    }
}
