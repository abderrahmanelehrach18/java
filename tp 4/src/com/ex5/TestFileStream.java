package com.ex5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Stream;

public class TestFileStream {
    public static void main(String[] args) {
        Path path = Paths.get("src/com/ex5/input.txt");

        if (!Files.exists(path)) {
            System.out.println("Le fichier n'existe pas : " + path.toAbsolutePath());
            return;
        }

        try {
            try (Stream<String> lines = Files.lines(path)) {
                long count = lines
                    .flatMap(line -> Arrays.stream(line.split(" ")))
                    .filter(word -> !word.isEmpty())
                    .count();
                System.out.println("Nombre de mots : " + count);
            }

            try (Stream<String> lines = Files.lines(path)) {
                lines
                    .flatMap(line -> Arrays.stream(line.split(" ")))
                    .filter(word -> !word.isEmpty())
                    .max(Comparator.comparingInt(String::length))
                    .ifPresent(longest -> System.out.println("Mot le plus long : " + longest));
            }

            try (Stream<String> lines = Files.lines(path)) {
                lines
                    .flatMap(line -> Arrays.stream(line.split(" ")))
                    .filter(word -> !word.isEmpty())
                    .filter(w -> w.matches("^[AEIOUYaeiouy].*"))
                    .forEach(System.out::println);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}