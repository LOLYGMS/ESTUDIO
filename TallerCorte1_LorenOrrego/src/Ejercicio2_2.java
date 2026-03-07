public class Ejercicio2_2 {

    public static void main(String[] args) {

        int n = 24;

        System.out.println("===== ANÁLISIS DEL NÚMERO " + n + " =====");

        // Relacionales
        System.out.println("¿n es mayor que 10?      " + (n >  10));   // true
        System.out.println("¿n es menor que 10?      " + (n <  10));   // false
        System.out.println("¿n es igual a 24?        " + (n == 24));    // true
        System.out.println("¿n es diferente de 0?    " + (n != 0));     // true

        // Lógicos
        boolean esPar       = (n % 2 == 0);
        boolean esPositivo  = (n > 0);      // mayor que cero
        boolean esMayorDe18 = (n >= 18);     // mayor o igual a 18

        System.out.println("\n¿Es par?         " + esPar);
        System.out.println("¿Es positivo?    " + esPositivo);
        System.out.println("¿Es mayor de 18? " + esMayorDe18);

        // Combinaciones con AND y OR
        System.out.println("\n¿Es par Y mayor de 18?     " + (esPar && esMayorDe18));  // &&
        System.out.println("¿Es par O mayor de 18?     " + (esPar || esMayorDe18));  // ||
        System.out.println("¿NO es par?                " + (!esPar));                // !

        // Rango: ¿n está entre 20 y 30 (inclusive)?
        boolean enRango = (n >= 20) && (n <= 30);
        System.out.println("\n¿Está entre 20 y 30?       " + enRango);  // true
    }
}