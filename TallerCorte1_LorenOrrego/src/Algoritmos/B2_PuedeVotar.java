package Algoritmos;

import java.util.Scanner;

public class B2_PuedeVotar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa tu edad: ");
        int edad = sc.nextInt();

        if (edad >= 18) {
            System.out.println("Puedes votar.");
        } else {
            int faltan = 18 - edad;
            System.out.println("No puedes votar aún.");
            System.out.println("Te faltan " + faltan + " año(s).");
        }

        sc.close();
    }
}