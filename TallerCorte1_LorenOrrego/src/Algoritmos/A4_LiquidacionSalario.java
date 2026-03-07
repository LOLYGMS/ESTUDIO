package Algoritmos;

import java.util.Scanner;

public class A4_LiquidacionSalario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Salario bruto: ");
        double bruto = sc.nextDouble();

        double salud = bruto * 0.04;
        double pension = bruto * 0.04;
        double neto = bruto - salud - pension;

        System.out.println("Descuento salud  : " + salud);
        System.out.println("Descuento pensión: " + pension);
        System.out.println("Salario neto: " + neto);

        sc.close();
    }
}