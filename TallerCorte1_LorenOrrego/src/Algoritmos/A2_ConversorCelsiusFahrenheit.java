package Algoritmos;

import java.util.Scanner;

public class A2_ConversorCelsiusFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Temperatura en °C: ");
        double celsius = sc.nextDouble();

        double fahrenheit = celsius * (9.0/5) + 32;

        System.out.println("En Fahrenheit: " + fahrenheit + "°F");

        if (celsius > 0) {
            System.out.println("La temperatura es positiva.");
        } else if (celsius < 0) {
            System.out.println("La temperatura es negativa.");
        } else {
            System.out.println("La temperatura es cero.");
        }

        sc.close();
    }
}