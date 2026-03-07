public class Ejercicio4 {

    // Método 1: bienvenida sin parámetros
    public static void mostrarBienvenida() {
        System.out.println("================================");
        System.out.println("   BIENVENIDO A ESTRUCTURA DE DATOS");
        System.out.println("================================");
    }

    // Método 2: mostrar datos — recibe parámetros
    public static void mostrarDatos(String nombre, int edad, String carrera) {
        System.out.println("Nombre  : " + nombre);
        System.out.println("Edad    : " + edad + " años");
        System.out.println("Carrera : " + carrera);
    }

    // Método 3: despedida
    public static void mostrarDespedida() {
        // ESCRIBE aquí el código para imprimir un mensaje de despedida
        System.out.println("================================");
        System.out.println("     ¡GRACIAS POR SU VISITA!");
        System.out.println("================================");
    }

    // Método principal — punto de entrada
    public static void main(String[] args) {
        mostrarBienvenida();           // llama al método sin argumentos

        System.out.println();          // línea en blanco

        mostrarDatos("Ana García", 20, "Ingeniería de Sistemas");  // llama con argumentos

        System.out.println();

        mostrarDespedida();
    }
}