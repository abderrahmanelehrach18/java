package com.company;

public class GestionProjet {
    public static void main(String[] args) {
        Developer dev1 = new Developer("mohammed");
        Developer dev2 = new Developer("lina");
        Developer dev3 = new Developer("abderrahmane");

        Project projet = new Project("Système de Gestion");
        projet.ajouterDeveloppeur(dev1);
        projet.ajouterDeveloppeur(dev2);
        projet.ajouterDeveloppeur(dev3);

        projet.afficherEquipe();
    }
}