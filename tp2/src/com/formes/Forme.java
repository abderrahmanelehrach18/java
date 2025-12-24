package com.formes;

public abstract class Forme {
    public abstract double calcularAire();

    public void afficherType() {
        System.out.println("Forme géométrique");
    }
}