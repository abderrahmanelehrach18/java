package com.garage;

public class Vehicule {
    protected String marque;
    protected String modele;
    protected int annee;

    public Vehicule(String marque, String modele, int annee) {
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
    }

    public void afficherDetails() {
        System.out.println("Marque : " + marque + ", Modele : " + modele + ", Année : " + annee);
    }
}