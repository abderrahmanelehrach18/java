package com.company;

public class Project {
    private String nomProjet;
    private Developer[] equipe;
    private int nombreDeveloppeurs;
    private final int TAILLE_MAX = 5;

    public Project(String nomProjet) {
        this.nomProjet = nomProjet;
        this.equipe = new Developer[TAILLE_MAX];
        this.nombreDeveloppeurs = 0;
    }

    public void ajouterDeveloppeur(Developer dev) {
        if (nombreDeveloppeurs < TAILLE_MAX) {
            equipe[nombreDeveloppeurs++] = dev;
        } else {
            System.out.println("L'équipe est complète !");
        }
    }

    public void afficherEquipe() {
        System.out.println("Projet : " + nomProjet);
        System.out.println("Développeurs dans l'équipe : ");
        for (int i = 0; i < nombreDeveloppeurs; i++) {
            System.out.println(" - " + equipe[i].getNom());
        }
    }
}