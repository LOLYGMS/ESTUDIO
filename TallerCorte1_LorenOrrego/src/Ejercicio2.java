public class Ejercicio2 {

    public static void main(String[] args) {

        int a = 17;
        int b = 5;

        System.out.println("===== CALCULADORA =====");
        System.out.println("a = " + a + "  |  b = " + b);
        System.out.println("-----------------------");

        System.out.println("Suma           : " + (a + b));
        System.out.println("Resta          : " + (a - b));
        System.out.println("Multiplicación : " + (a * b));
        System.out.println("División entera: " + (a / b));
        System.out.println("División real  : " + ((double)a / b));
        System.out.println("Módulo (resto) : " + (a % b));

        System.out.println("-----------------------");
        a++;   // incremento
        System.out.println("a luego de a++ : " + a);
        a--;   // decremento
        System.out.println("a luego de a-- : " + a);
    }
}