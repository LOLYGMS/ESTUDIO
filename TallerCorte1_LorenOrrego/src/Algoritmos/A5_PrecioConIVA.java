package Algoritmos;

import java.util.Scanner;

public class A5_PrecioConIVA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Precio base: ");
        double precio = sc.nextDouble();

        double iva = precio * 0.19;
        double total = precio + iva;

        System.out.println("IVA (19%)  : " + iva);
        System.out.println("Total      : " + total);

        sc.close();
    }
}