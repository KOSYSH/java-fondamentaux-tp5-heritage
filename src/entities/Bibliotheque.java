package entities;

public class Bibliotheque {
    private final Document[] documents;
    private int taille;

    public Bibliotheque(int capacite) {
        if (capacite < 0) {
            throw new IllegalArgumentException("La capacité doit être positive ou nulle.");
        }
        documents = new Document[capacite];
    }

    public void afficherDocuments() {
        if (taille == 0) {
            System.out.println("Aucun document.");
        }
        for (int i = 0; i < taille; i++) {
            System.out.println(documents[i]);
        }
    }

    public boolean ajouter(Document doc) {
        if (doc == null || taille == documents.length || document(doc.getNumEnreg()) != null) {
            return false;
        }
        documents[taille++] = doc;
        return true;
    }

    public boolean supprimer(Document doc) {
        for (int i = 0; i < taille; i++) {
            if (documents[i] == doc) {
                System.arraycopy(documents, i + 1, documents, i, taille - i - 1);
                documents[--taille] = null;
                return true;
            }
        }
        return false;
    }

    public Document document(int numEnrg) {
        for (int i = 0; i < taille; i++) {
            if (documents[i].getNumEnreg() == numEnrg) {
                return documents[i];
            }
        }
        return null;
    }

    public void afficherAuteurs() {
        for (int i = 0; i < taille; i++) {
            if (documents[i] instanceof Livre) {
                System.out.println(((Livre) documents[i]).getAuteur());
            }
        }
    }

    @Override
    public String toString() {
        return "Bibliothèque — " + taille + "/" + documents.length + " documents";
    }
}
