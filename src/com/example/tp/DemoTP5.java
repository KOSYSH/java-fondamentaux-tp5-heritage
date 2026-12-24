package com.example.tp;

public final class DemoTP5 {
    public static void main(String[] args) {
        System.out.println("1. Comptes bancaires");
        com.example.tp.banque.Main.main(args);
        System.out.println("\n2. Zoo");
        com.example.tp.zoo.Main.main(args);
        System.out.println("\n3. Parc de véhicules");
        com.example.tp.flotte.Main.main(args);
        System.out.println("\n4. Bibliothèque interactive");
        test.TestBibliotheque.main(args);
    }
}
