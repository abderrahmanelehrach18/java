package com.notification;

public class TestSystemeNotification {
    public static void main(String[] args) {
        Utilisateur alice = new Utilisateur("Alice", "alice@example.com");
        Utilisateur bob = new Utilisateur("Bob", "bob@example.com");

        ServiceNotification emailService = new ServiceNotification("EmailSender");
        ServiceNotification smsService = new ServiceNotification("SMSSender");


        SystemeSurveillance systemeSecurite = new SystemeSurveillance("SystemeSecuritePrincipale");


        systemeSecurite.ajouterObservateur(emailService);
        systemeSecurite.ajouterObservateur(smsService);


        systemeSecurite.notifierObservateurs("alerteCritique", alice);
        systemeSecurite.notifierObservateurs("nouvelleCommande", bob);


        systemeSecurite.notifierObservateurs("testSysteme", "Données de test");
    }
}