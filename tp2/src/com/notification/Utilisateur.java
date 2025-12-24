package com.notification;

public class Utilisateur implements Notifiable {
    private String nom;
    private String email;

    public Utilisateur(String nom, String email) {
        this.nom = nom;
        this.email = email;
    }

    @Override
    public void recevoirNotification(String message) {
        System.out.println("[Utilisateur: " + nom + "] a reçu une notification: '" + message + "'");
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return nom + " <" + email + ">";
    }
}