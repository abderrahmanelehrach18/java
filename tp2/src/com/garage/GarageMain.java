package com.garage;

public class GarageMain {
    public static void main(String[] args) {
        Voiture voiture = new Voiture("Renault", "Clio", 2020, 5);
        Moto moto = new Moto("Yamaha", "MT-07", 2021, 689);

        voiture.afficherDetails();
        System.out.println();
        moto.afficherDetails();
    }
}
