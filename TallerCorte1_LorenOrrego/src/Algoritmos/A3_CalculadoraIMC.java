package Algoritmos;

import java.util.Scanner;

public class A3_CalculadoraIMC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Peso (kg): ");
        double peso = sc.nextDouble();

        System.out.print("Altura (m): ");
        double altura = sc.nextDouble();

        double imc = peso / (altura * altura);

        System.out.println("IMC: " + String.format("%.2f", imc));

        sc.close();
    }
}
