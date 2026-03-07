public class Ejercicio1_2 {

    public static void main(String[] args) {

        // --- CASO A: Conversión implícita (int → double) --

        int notaentera = 12;

        double notadecimal = 12;

        System.out.println("entero:" + notaentera);

        System.out.println("decimal:" + notadecimal);

        // --- CASO B: Conversión explícita (double → int) ---

        double estatura = 1.49;

        int estaturaentera = (int) estatura;

        System.out.println("estatura entera: " + estaturaentera);

        System.out.println("estatura decimal: " + estatura);

        // --- CASO C: División entera vs. división real --

        int a = 10, b = 3;

        int diventero = a / b;

        double divdecimal = (double) a / b;

        System.out.println("dividiendo en entero: " + diventero);

        System.out.println("diviediendo en decimal:" + divdecimal);

        // --- CASO D (RETO): char ↔ int ---

        char letra = 'n';

        int numero = (int) letra;

        System.out.println("letra:" + letra);

        System.out.println("codigo ASCII:" + numero);
    }
}