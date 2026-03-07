package Algoritmos;

import java.util.Scanner;

public class B3_AproboEstudiante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa la nota final (0 a 5): ");
        double nota = sc.nextDouble();

        System.out.print("Categoría: ");

        if (nota < 3.0) {
            System.out.println("Reprobado");
        } else if (nota < 4.0) {
            System.out.println("Aprobado");
        } else if (nota < 4.7) {
            System.out.println("Bueno");
        } else {
            System.out.println("Excelente");
        }

        sc.close();
    }
}
