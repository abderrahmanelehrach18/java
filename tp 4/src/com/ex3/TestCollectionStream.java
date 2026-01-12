package com.ex3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class TestCollectionStream {
    public static void main(String[] args) {
        List<Etudiant> etudiants = Arrays.asList(
            new Etudiant("Alice", 15.5),
            new Etudiant("Bob", 9.0),
            new Etudiant("Charlie", 12.0),
            new Etudiant("David", 8.5),
            new Etudiant("Eve", 18.0)
        );

        etudiants.stream()
            .filter(e -> e.getMoyenne() > 10)
            .sorted(Comparator.comparingDouble(Etudiant::getMoyenne).reversed())
            .map(e -> e.getNom().toUpperCase())
            .forEach(System.out::println);

        double moyenneGenerale = etudiants.stream()
            .mapToDouble(Etudiant::getMoyenne)
            .average()
            .orElse(0.0);
        
        System.out.println("Moyenne générale : " + moyenneGenerale);
    }
}
