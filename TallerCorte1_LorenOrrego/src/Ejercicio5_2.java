import java.util.Scanner;

public class Ejercicio5_2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CALCULADORA INTERACTIVA =====");

        System.out.print("Ingresa el primer número : ");
        double num1 = sc.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double num2 = sc.nextDouble();

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Suma          : " + (num1 + num2));
        System.out.println("Resta         : " + (num1 - num2));
        System.out.println("Multiplicación: " + (num1 * num2));

        // Validación antes de dividir
        if (num2 == 0) {
            System.out.println("División      : No es posible dividir entre cero.");
        } else {
            System.out.println("División      : " + (num1 / num2));
        }

        // RETO: módulo (solo si ambos son enteros)
        int n1 = (int) num1;
        int n2 = (int) num2;
        if (num2 != 0) {
            System.out.println("Módulo (resto): " + (n1 % n2));
        }

        sc.close();
    }
}