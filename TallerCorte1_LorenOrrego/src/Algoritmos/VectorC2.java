package Algoritmos;

import java.util.Scanner;

public class VectorC2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[4];

        // 1. Llenar con Scanner
        System.out.println("Ingresa 4 nombres de compañeros:");
        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Compañero " + (i+1) + ": ");
            nombres[i] = sc.nextLine();
        }

        // 2. Mostrar todos
        System.out.println("\n--- LISTA DEL GRUPO ---");
        for (int i = 0; i < nombres.length; i++) {
            System.out.println((i+1) + ". " + nombres[i]);
        }

        // 3. Buscar un nombre
        System.out.print("\n¿Qué nombre quieres buscar? ");
        String buscar = sc.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equalsIgnoreCase(buscar)) {   // ignora mayúsculas/minúsculas
                System.out.println("¡Encontrado! Está en la posición " + (i+1));
                encontrado = true;
                break;   // detiene el ciclo
            }
        }

        if (!encontrado) {
            System.out.println(buscar + " no está en la lista.");
        }

        sc.close();
    }
}