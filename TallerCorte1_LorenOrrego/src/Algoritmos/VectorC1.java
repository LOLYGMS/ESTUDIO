package Algoritmos;

import java.util.Scanner;

public class VectorC1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[5];   // arreglo para 5 notas

        // Llenar el arreglo con Scanner
        System.out.println("Ingresa las 5 calificaciones:");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Calcular suma, mayor y menor
        double suma = 0;
        double mayor = notas[0];
        double menor = notas[0];

        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
            if (notas[i] > mayor) { mayor = notas[i]; }
            if (notas[i] < menor) { menor = notas[i]; }
        }

        double promedio = suma / notas.length;

        // Mostrar resultados
        System.out.println("\n--- RESULTADO ---");
        System.out.print("Notas: ");
        for (double n : notas) {
            System.out.print(n + "  ");
        }

        System.out.println("\nPromedio   : " + String.format("%.2f", promedio));
        System.out.println("Nota mayor : " + mayor);
        System.out.println("Nota menor : " + menor);

        if (promedio >= 3.0) {
            System.out.println("Estado: APROBADO ✓");
        } else {
            System.out.println("Estado: REPROBADO ✗");
        }

        sc.close();
    }
}