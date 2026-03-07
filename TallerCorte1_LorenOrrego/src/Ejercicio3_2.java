public class Ejercicio3_2 {

    public static void main(String[] args) {

        // Arreglo de notas (puedes cambiar los valores)
        double[] notas = {4.5, 2.8, 3.0, 4.2, 1.5, 3.7};

        // 1. Mostrar todas las notas
        System.out.println("===== NOTAS DEL GRUPO =====");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Estudiante " + (i+1) + ": " + notas[i]);
        }

        // 2. Calcular suma y promedio
        double suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma = suma + notas[i];   // acumula la suma
        }
        double promedio = suma / notas.length;
        System.out.println("\nPromedio del grupo: " + String.format("%.2f", promedio));

        // 3. Nota más alta y más baja
        double mayor = notas[0];  // empezamos asumiendo que la primera es la mayor
        double menor = notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > mayor) { mayor = notas[i]; }  // si encontré una mayor, actualizo
            if (notas[i] < menor) { menor = notas[i]; }  // si encontré una menor, actualizo
        }
        System.out.println("Nota más alta : " + mayor);
        System.out.println("Nota más baja : " + menor);

        // 4. Contar aprobados
        int aprobados = 0;
        for (double nota : notas) {
            if (nota >= 3.0) {
                aprobados++;
            }
        }
        System.out.println("\nAprobados: " + aprobados + " de " + notas.length);
    }
}