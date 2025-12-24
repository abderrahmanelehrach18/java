package com.formes;

public class Cercle extends Forme {
    private double rayon;

    public Cercle(double rayon) {
        this.rayon = rayon;
    }

    @Override
    public double calcularAire() {
        return Math.PI * rayon * rayon;
    }

    @Override
    public void afficherType() {
        System.out.println("Cercle");
    }

    public double getRayon() {
        return rayon;
    }
}