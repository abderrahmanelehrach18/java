package com.notification;

import java.util.List;

public interface SujetEvenement {
    void ajouterObservateur(ObservateurEvenement observateur);
    void retirerObservateur(ObservateurEvenement observateur);
    void notifierObservateurs(String evenement, Object donnees);
}