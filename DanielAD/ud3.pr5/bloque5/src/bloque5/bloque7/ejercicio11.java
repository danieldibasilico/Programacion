package bloque5.bloque7;

import java.util.Scanner;

public class ejercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int ayo = 365;
        int ayoActual;
        int division = 4;
        int division2 = 400;
        System.out.println("Introduce el año actual");
        ayoActual = sc.nextInt();

        if (ayoActual % division == 0 && ayoActual % division2 == 0 && ayoActual % 400 == 0) {
            System.out.println("es un año bisiesto");
        }
        System.out.println("no es un año bisiesto");
        sc.close();

    }
}
/*
 * Ejercicio 8: Determinar si un año es bisiesto o no
 * Escribe un programa que determine si un año es bisiesto. Un año es bisiesto
 * si es divisible por 4,
 * pero no por 100, a menos que también sea divisible por 400
 */
