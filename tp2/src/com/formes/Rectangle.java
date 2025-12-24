package com.formes;

public class Rectangle extends Forme {
    private double longueur;
    private double largeur;

    public Rectangle(double longueur, double largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

    @Override
    public double calcularAire() {
        return longueur * largeur;
    }

    @Override
    public void afficherType() {
        System.out.println("Rectangle");
    }

    public double getLongueur() {
        return longueur;
    }

    public double getLargeur() {
        return largeur;
    }
}