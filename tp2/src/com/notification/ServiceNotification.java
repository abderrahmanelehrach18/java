package com.notification;

public class ServiceNotification implements ObservateurEvenement {
    private String typeService;

    public ServiceNotification(String typeService) {
        this.typeService = typeService;
    }

    @Override
    public void mettreAJour(String evenement, Object donnees) {
        switch (typeService) {
            case "EmailSender":
                System.out.println("[Service Email]: Envoi d'un email pour l'événement '" + evenement + "'");
                if (donnees instanceof Utilisateur) {
                    ((Utilisateur) donnees).recevoirNotification("Message spécifique pour l'email lié à l'événement " + evenement);
                }
                break;

            case "SMSSender":
                System.out.println("[Service SMS]: Envoi d'un SMS pour l'événement '" + evenement + "'");
                if (donnees instanceof Utilisateur) {
                    ((Utilisateur) donnees).recevoirNotification("Message spécifique pour le SMS lié à l'événement " + evenement);
                }
                break;

            default:
                System.out.println("[Service " + typeService + "]: Traitement générique pour l'événement '" + evenement + "'");
        }
    }
}