public class Ejercicio4_2 {

    // Retorna el área de un rectángulo
    public static double areaRectangulo(double largo, double ancho) {
        return largo * ancho;   // fórmula: largo × ancho
    }

    // Retorna el perímetro de un rectángulo
    public static double perimetroRectangulo(double largo, double ancho) {
        return 2 * (largo + ancho);
    }

    // Retorna el área de un círculo  (π × r²)
    public static double areaCirculo(double radio) {
        double pi = 3.14159;
        return pi * radio * radio;
    }

    // Retorna el cuadrado de un número
    public static double cuadrado(double n) {
        return n * n;
    }

    // --- MAIN ---
    public static void main(String[] args) {

        double largo = 8.0;
        double ancho = 5.0;
        double radio = 4.0;

        System.out.println("===== CALCULADORA GEOMÉTRICA =====");

        // Llama a cada método y muestra el resultado
        double area = areaRectangulo(largo, ancho);
        System.out.println("Área rectángulo    : " + area);

        System.out.println("Perímetro rectángulo: " + perimetroRectangulo(largo, ancho));
        System.out.println("Área círculo (r=4) : " + areaCirculo(radio));
        System.out.println("Cuadrado de 7      : " + cuadrado(7));
    }
}