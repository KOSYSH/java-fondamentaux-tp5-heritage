package test;

import entities.Bibliotheque;
import entities.Dictionnaire;
import entities.Document;
import entities.Livre;
import entities.Manuel;
import entities.Revue;
import entities.Roman;
import java.util.Scanner;

public class TestBibliotheque {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        System.out.println("Capacité de la bibliothèque (au moins 2) ?");
        if (!clavier.hasNextLine()) {
            return;
        }
        try {
            int capacite = entier(clavier);
            if (capacite < 2) {
                System.out.println("Il faut deux places pour les documents de départ.");
                return;
            }
            Bibliotheque bibliotheque = new Bibliotheque(capacite);
            bibliotheque.ajouter(new Roman("Les Misérables", "Victor Hugo", 1488, 19.5));
            bibliotheque.ajouter(new Dictionnaire("Le Robert", "français"));
            menu(clavier, bibliotheque);
        } catch (IllegalArgumentException e) {
            System.out.println("Capacité invalide. Saisir un entier.");
        }
    }

    private static void menu(Scanner clavier, Bibliotheque bibliotheque) {
        System.out.println("1 Afficher | 2 Ajouter | 3 Supprimer | 4 Rechercher | 5 Auteurs | 0 Quitter");
        while (clavier.hasNextLine()) {
            try {
                switch (entier(clavier)) {
                    case 0:
                        System.out.println("Bibliothèque fermée.");
                        return;
                    case 1:
                        System.out.println(bibliotheque);
                        bibliotheque.afficherDocuments();
                        break;
                    case 2:
                        Document nouveau = saisirDocument(clavier);
                        System.out.println(bibliotheque.ajouter(nouveau)
                                ? "Document ajouté : " + nouveau : "Ajout impossible : bibliothèque pleine.");
                        break;
                    case 3:
                        System.out.println("Numéro du document à supprimer ?");
                        Document cible = bibliotheque.document(entier(clavier));
                        System.out.println(bibliotheque.supprimer(cible) ? "Document supprimé." : "Document introuvable.");
                        break;
                    case 4:
                        System.out.println("Numéro du document à rechercher ?");
                        Document trouve = bibliotheque.document(entier(clavier));
                        System.out.println(trouve == null ? "Document introuvable." : trouve);
                        break;
                    case 5:
                        System.out.println("Auteurs");
                        bibliotheque.afficherAuteurs();
                        break;
                    default:
                        System.out.println("Choix inconnu.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Saisie invalide : " + e.getMessage());
            }
            System.out.println("Choix suivant ?");
        }
    }

    private static Document saisirDocument(Scanner clavier) {
        System.out.println("Type : 1 Document | 2 Livre | 3 Roman | 4 Manuel | 5 Revue | 6 Dictionnaire");
        int type = entier(clavier);
        if (type < 1 || type > 6) {
            throw new IllegalArgumentException("Type inconnu.");
        }
        String titre = lire(clavier, "Titre ?");
        switch (type) {
            case 1:
                return new Document(titre);
            case 5:
                String mois = lire(clavier, "Mois ?");
                System.out.println("Année ?");
                return new Revue(titre, mois, entier(clavier));
            case 6:
                return new Dictionnaire(titre, lire(clavier, "Langue ?"));
            default:
                String auteur = lire(clavier, "Auteur ?");
                System.out.println("Nombre de pages ?");
                int pages = entier(clavier);
                if (pages < 1) {
                    throw new IllegalArgumentException("Le nombre de pages doit être positif.");
                }
                if (type == 3) {
                    double prix = Double.parseDouble(lire(clavier, "Prix ?"));
                    if (!Double.isFinite(prix) || prix < 0) {
                        throw new IllegalArgumentException("Prix invalide.");
                    }
                    return new Roman(titre, auteur, pages, prix);
                }
                if (type == 4) {
                    return new Manuel(titre, auteur, pages, lire(clavier, "Niveau ?"));
                }
                return new Livre(titre, auteur, pages);
        }
    }

    private static String lire(Scanner clavier, String message) {
        System.out.println(message);
        if (!clavier.hasNextLine()) {
            throw new IllegalArgumentException("Entrée incomplète.");
        }
        String texte = clavier.nextLine().trim();
        if (texte.isEmpty()) {
            throw new IllegalArgumentException("Valeur vide.");
        }
        return texte;
    }

    private static int entier(Scanner clavier) {
        if (!clavier.hasNextLine()) {
            throw new IllegalArgumentException("Entrée incomplète.");
        }
        return Integer.parseInt(clavier.nextLine().trim());
    }
}
