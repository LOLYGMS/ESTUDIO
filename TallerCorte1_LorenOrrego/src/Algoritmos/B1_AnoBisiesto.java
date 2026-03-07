package Algoritmos;

import java.util.Scanner;

public class B1_AnoBisiesto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un año: ");
        int año = sc.nextInt();

        boolean bisiesto = (año % 4 == 0 && año % 100 != 0) || (año % 400 == 0);

        if (bisiesto) {
            System.out.println(año + " ES un año bisiesto.");
        } else {
            System.out.println(año + " NO es un año bisiesto.");
        }

        sc.close();
    }
}