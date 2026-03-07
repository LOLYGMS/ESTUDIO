package Algoritmos;

import java.util.Scanner;

public class A1_TrianguloEquilatero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Lado del triángulo: ");
        double lado = sc.nextDouble();

        double perimetro = 3 * lado;
        double area = (Math.sqrt(3) / 4) * (lado * lado);

        System.out.println("Perímetro: " + perimetro);
        System.out.println("Área: " + area);

        sc.close();
    }
}