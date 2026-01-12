package com.ex4;

import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestAdvancedStream {
    public static void main(String[] args) {
        List<Etudiant> etudiants = Arrays.asList(
            new Etudiant("Alice", 16.5, Arrays.asList("Maths", "Physique")),
            new Etudiant("Bob", 9.0, Arrays.asList("Histoire", "Geo")),
            new Etudiant("Charlie", 12.5, Arrays.asList("Maths", "Info")),
            new Etudiant("David", 14.0, Arrays.asList("Physique", "Chimie")),
            new Etudiant("Eve", 18.0, Arrays.asList("Info", "IA"))
        );

        Map<String, List<Etudiant>> parMention = etudiants.stream()
            .collect(Collectors.groupingBy(e -> {
                if (e.getMoyenne() >= 16) return "Très Bien";
                else if (e.getMoyenne() >= 14) return "Bien";
                else if (e.getMoyenne() >= 12) return "Assez Bien";
                else if (e.getMoyenne() >= 10) return "Passable";
                else return "Recalé";
            }));
        
        parMention.forEach((mention, liste) -> {
            System.out.println(mention + " : " + liste);
        });

        DoubleSummaryStatistics stats = etudiants.stream()
            .collect(Collectors.summarizingDouble(Etudiant::getMoyenne));
        System.out.println("Min : " + stats.getMin());
        System.out.println("Max : " + stats.getMax());
        System.out.println("Moyenne : " + stats.getAverage());
        System.out.println("Nombre : " + stats.getCount());

        etudiants.stream()
            .flatMap(e -> e.getMatieres().stream())
            .distinct() 
            .forEach(m -> System.out.print(m + " "));
        System.out.println();
    }
}