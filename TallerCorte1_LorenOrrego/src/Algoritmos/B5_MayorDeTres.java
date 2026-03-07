package Algoritmos;

import java.util.Scanner;

public class B5_MayorDeTres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Número 1: ");
        int n1 = sc.nextInt();

        System.out.print("Número 2: ");
        int n2 = sc.nextInt();

        System.out.print("Número 3: ");
        int n3 = sc.nextInt();

        int mayor;

        if (n1 >= n2 && n1 >= n3) {
            mayor = n1;
        } else if (n2 >= n1 && n2 >= n3) {
            mayor = n2;
        } else {
            mayor = n3;
        }

        // Verificar empates
        if (n1 == n2 && n2 == n3) {
            System.out.println("Todos los números son iguales: " + n1);
        } else if (n1 == n2 && n1 == mayor) {
            System.out.println("Empate entre " + n1 + " y " + n2 + " (mayor: " + mayor + ")");
        } else if (n1 == n3 && n1 == mayor) {
            System.out.println("Empate entre " + n1 + " y " + n3 + " (mayor: " + mayor + ")");
        } else if (n2 == n3 && n2 == mayor) {
            System.out.println("Empate entre " + n2 + " y " + n3 + " (mayor: " + mayor + ")");
        } else {
            System.out.println("El mayor es: " + mayor);
        }

        sc.close();
    }
}