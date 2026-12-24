package com.example.tp.zoo;

public class Main {
    public static void main(String[] args) {
        Zoo monZoo = new Zoo();

        // Ajout de 6 animaux pour tester l’agrandissement
        Animal lion = new Mammifere("Lion", 5, "Dorée");
        monZoo.ajouterAnimal(lion);
        monZoo.ajouterAnimal(new Oiseau("Aigle", 3, 2.3));
        monZoo.ajouterAnimal(new Reptile("Crocodile", 12, "Épaisse"));
        monZoo.ajouterAnimal(new Mammifere("Girafe", 7, "Tachetée"));
        monZoo.ajouterAnimal(new Oiseau("Perroquet", 2, 0.4));
        monZoo.ajouterAnimal(new Reptile("Serpent", 4, "Lisse"));

        monZoo.afficherTous();
        lion.seDeplacer();
        System.out.println();

        // Actions spécifiques
        Animal a1 = new Mammifere("Éléphant", 10, "Grise");
        monZoo.ajouterAnimal(a1);
        ((Mammifere)a1).allaiter();

        Animal a2 = new Oiseau("Autruche", 6, 1.8);
        monZoo.ajouterAnimal(a2);
        ((Oiseau)a2).voler();
    }
}
