package com.ex2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Test {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 5, 12, 8, 20, 3, 15, 10, 4);
        System.out.println("Liste originale: " + numbers);

        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isGreaterThanTen = n -> n > 10;

        System.out.print("Nombres pairs: ");
        filterAndPrint(numbers, isEven);

        System.out.print("Nombres > 10: ");
        filterAndPrint(numbers, isGreaterThanTen);

        List<String> words = Arrays.asList("java", "stream", "lambda", "interface");
        System.out.println("Mots originaux: " + words);

        Function<String, String> toUpperCase = s -> s.toUpperCase();
        Function<String, Integer> getLength = s -> s.length();

        System.out.print("Majuscules: ");
        transformAndPrint(words, toUpperCase);

        System.out.print("Longueurs: ");
        transformAndPrint(words, getLength);

        List<Produit> produits = new ArrayList<>();
        produits.add(new Produit("Laptop", 1200.00));
        produits.add(new Produit("Souris", 25.50));
        produits.add(new Produit("Clavier", 75.00));
        produits.add(new Produit("Ecran", 300.00));

        System.out.println("Avant tri: " + produits);

        Comparator<Produit> byPrice = (p1, p2) -> Double.compare(p1.prix, p2.prix);
        Collections.sort(produits, byPrice);
        System.out.println("Après tri par prix (croissant): " + produits);

        Comparator<Produit> byName = (p1, p2) -> p1.nom.compareTo(p2.nom);
        Collections.sort(produits, byName);
        System.out.println("Après tri par nom (alphabétique): " + produits);
    }

    private static <T> void filterAndPrint(List<T> list, Predicate<T> predicate) {
        for (T item : list) {
            if (predicate.test(item)) {
                System.out.print(item + " ");
            }
        }
        System.out.println();
    }

    private static <T, R> void transformAndPrint(List<T> list, Function<T, R> function) {
        for (T item : list) {
            System.out.print(function.apply(item) + " ");
        }
        System.out.println();
    }

    static class Produit {
        String nom;
        double prix;

        public Produit(String nom, double prix) {
            this.nom = nom;
            this.prix = prix;
        }

        @Override
        public String toString() {
            return nom + " (" + prix + "€)";
        }
    }
}