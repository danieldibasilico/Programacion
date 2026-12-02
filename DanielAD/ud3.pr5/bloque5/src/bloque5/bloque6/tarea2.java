package bloque5.bloque6;
import java.util.Scanner;

public class tarea2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad;
        boolean entradaVIP;

        System.out.println("¿que edad tienes?");
        edad = sc.nextInt();
        System.out.println("¿tienes entrada vip? responde (true or false)");
        entradaVIP = sc.nextBoolean();
        if (edad >= 18 && entradaVIP == true) {
            System.out.println("puedes pasar");
        }
        System.out.println("no puedes conducir");

    }
}
/*
 * Pide edad y si tiene entrada VIP. Puede entrar a una zona especial si tiene
 * al menos 18 años y entrada VIP.
 */
