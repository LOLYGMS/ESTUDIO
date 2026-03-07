public class Ejercicio3 {

    public static void main(String[] args) {

        double temperatura = 22.5;  // cambia este valor para probar

        System.out.println("Temperatura: " + temperatura + "°C");
        System.out.print("Clasificación: ");

        if (temperatura < 0) {
            System.out.println("Bajo cero — ¡congelante!");
        } else if (temperatura >= 0 && temperatura < 15) {
            System.out.println("Frío");
        } else if (temperatura >= 15 && temperatura < 25) {
            System.out.println("Agradable");
        } else if (temperatura >= 25 && temperatura < 35) {
            System.out.println("Caluroso");
        } else {
            System.out.println("Extremo — ¡cuidado!");
        }
    }
}