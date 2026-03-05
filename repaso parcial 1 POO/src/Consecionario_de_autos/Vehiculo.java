package Consecionario_de_autos;

public class Vehiculo {
    //caracteristicas, atibutos
    String marca;
    int modelo;
    int cilindraje;
    String color;
    String nombreusuario;

    //ahora la accion(Método
    public void encender() {
        System.out.println("---------------------------------");
        System.out.println("!!RUNNNN RUNNN.... EL " + marca + " modelo " + modelo + " color " + color +
                " está encendido");
        System.out.println("Puede pasar por el auto en nuestra sede principal, MUCHAS GRACIAS POR PREFERIRNOS "+nombreusuario);
    }

}
