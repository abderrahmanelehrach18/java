package com.formes;

public class Main {
    public static void main(String[] args) {
        Forme[] formes = new Forme[3];
        formes[0] = new Cercle(5);
        formes[1] = new Rectangle(4, 6);
        formes[2] = new Cercle(3);

        for (Forme forme : formes) {
            forme.afficherType();
            System.out.println("Aire : " + forme.calcularAire());


            if (forme instanceof Cercle) {
                Cercle c = (Cercle) forme;
                System.out.println("Rayon : " + c.getRayon());
            } else if (forme instanceof Rectangle) {
                Rectangle r = (Rectangle) forme;
                System.out.println("Longueur : " + r.getLongueur() + ", Largeur : " + r.getLargeur());
            }
            System.out.println();
        }

        testerCast();
        scenarioErreur();
    }

    public static void testerCast() {
        System.out.println("=== Test de Casting ===");
        Cercle cercle = new Cercle(10);
        Forme forme = cercle; // Upcast

        if (forme instanceof Cercle) {
            Cercle cercleDowncast = (Cercle) forme; // Downcast
            System.out.println("Downcast réussi ! Rayon : " + cercleDowncast.getRayon());
        } else {
            System.out.println("Downcast échoué !");
        }
        System.out.println();
    }

    public static void scenarioErreur() {
        System.out.println(" - Scénario d'erreur :");
        try {
            Forme forme = new Cercle(7);
            Rectangle rect = (Rectangle) forme;
        } catch (ClassCastException e) {
            System.out.println("Erreur de casting : " + e.getMessage());
        }
    }
}