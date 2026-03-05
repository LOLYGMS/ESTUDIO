package Consecionario_de_autos;/*importamos la libreria Scanner para que el programa
 pueda escuchar lo que el usuario le escriba
 */
import java.util.Scanner;
// Inicializamos la clase
public class Auto {
    //le indicamos al programa que vamos a iniciar
        public static void main (String[] args){
            /*Crea un aparato llamado lector que esté pendiente de lo
             que entra (in) por el sistema (System), es decir, el teclado
             */
            Scanner Lector= new Scanner(System.in);

            //ahora vamos a crear las variables
            String marca="";
            int modelo=0;
            int cilindraje=0;
            String color="";
            String nombreusuario="";

            System.out.println("Digite su nombre" );
            nombreusuario=Lector.nextLine();/*next.line porque hay nombres que no
            son de una sola palabra, si pongo solo next me lee solo la primera palabra,
            el resto lo deja al aire y no lo toma*/

            System.out.println("Bienvenido "+nombreusuario+" a la CONSTUCTORA AUTOS PRO,"+
                    "digite la marca del auto");
            marca=Lector.nextLine();
            System.out.println( marca+ "....Que buena opcion!!. Ahora digite el modelo");
            modelo= Lector.nextInt();
            Lector.nextLine();
            System.out.println("ahora que cilindraje desea");
            cilindraje= Lector.nextInt();
            Lector.nextLine();
            System.out.println("Escoja un color");
            color= Lector.next();

            //ahora creo el objeto
            Vehiculo carro1= new Vehiculo();
            //importo lo que el usuario mande
            carro1.marca=marca;
            carro1.modelo=modelo;
            carro1.cilindraje=cilindraje;
            carro1.color=color;
            carro1.nombreusuario=nombreusuario;

            //usamos el objeto o importamos el molde Consecionario_de_autos.Vehiculo
            carro1.encender();
    }

}
