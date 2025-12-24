package com.notification;

import java.util.ArrayList;
import java.util.List;

public class SystemeSurveillance implements SujetEvenement {
    private String nomSysteme;
    private List<ObservateurEvenement> observateurs;

    public SystemeSurveillance(String nomSysteme) {
        this.nomSysteme = nomSysteme;
        this.observateurs = new ArrayList<>();
    }

    @Override
    public void ajouterObservateur(ObservateurEvenement observateur) {
        observateurs.add(observateur);
        System.out.println("Observateur ajouté au système " + nomSysteme);
    }

    @Override
    public void retirerObservateur(ObservateurEvenement observateur) {
        observateurs.remove(observateur);
        System.out.println("Observateur retiré du système " + nomSysteme);
    }

    @Override
    public void notifierObservateurs(String evenement, Object donnees) {
        System.out.println("\n[" + nomSysteme + "] Notification des observateurs pour l'événement: " + evenement);
        for (ObservateurEvenement obs : observateurs) {
            obs.mettreAJour(evenement, donnees);
        }
    }
}