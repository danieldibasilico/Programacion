package bloque5.bloque6;
import java.util.Scanner;

public class tarea3 {
    public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
        int total;
        boolean entradaVIP;

        System.out.println("¿cuanto has gastado?");
        total = sc.nextInt();
        System.out.println("¿tienes tarjeta responde (true or false)");
        entradaVIP = sc.nextBoolean();
        if (total >= 100 || entradaVIP == true) {
            System.out.println("tienes descuento");
        }
        System.out.println("no tiene descuento");
    }
}
/*
 * Pide el importe de una compra y si el cliente tiene tarjeta (boolean).
 * Obtiene descuento si gasta más de 100 € o tiene tarjeta.
 */
