package bloque5.bloque6;
import java.util.Scanner;

public class tarea5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("¿tienes ITV?");
        final String Correcto = "si";
        String respuesta;
        respuesta = sc.nextLine();

        if (respuesta.equals(Correcto)) {
            System.out.println("¿tienes seguro?");
            respuesta = sc.nextLine();
            if (respuesta.equals(Correcto)) {
                System.out.println("¿tiene combustible?");
                respuesta = sc.nextLine();
                if (respuesta.equals(Correcto)) {
                    System.out.println("Moto en condiciones para conducir");
                }

            }
        }
        System.out.println("moto no disponible para conducir");
    }
}
/*
 * 
 * Pide:
 * 
 * si tiene ITV (boolea
 * 
 * si tiene seguro (boolean)
 * 
 * si tiene combustible (boolean)
 * 
 * La moto puede circular únicamente si cumple las tres condiciones.
 */