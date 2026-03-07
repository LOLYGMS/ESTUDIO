import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingresa tu año de nacimiento: ");
        int anioNacimiento = sc.nextInt();

        int anioActual = 2026;
        int edad       = anioActual - anioNacimiento;           // anioActual - anioNacimiento
        int paraLos100 = 100 - edad;                   // cuántos años le faltan

        System.out.println("\n¡Hola, " + nombre + "!");
        System.out.println("Tienes aproximadamente " + edad + " años.");
        System.out.println("Te faltan " + paraLos100 + " años para cumplir 100.");

        sc.close();
    }
}