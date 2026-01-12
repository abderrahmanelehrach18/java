package com.ex1;

public class testLambda {
    public static void main(String[] args) {
        double m = 5;
        double n = 3;

        Operation addition = (x, y) -> x + y;
        System.out.println("5 + 3 = " + addition.calculer(m, n));
        
        Operation soustraction = (x, y) -> x - y;
        System.out.println("5 - 3 = " + soustraction.calculer(m, n));
        
        Operation multiplication = (x, y) -> x * y;
        System.out.println("5 * 3 = " + multiplication.calculer(m, n));
        
        Operation division = (x, y) -> {
            if (y != 0) {
                return x / y;
            } else {
                System.out.println("la division par 0 est impossible !!");
                return 0;
            }
        };
        System.out.println("5 / 3 = " + division.calculer(m, n));
    }
}