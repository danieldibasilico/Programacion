package bloque5.bloque7;

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.println("Escribe tu calificación numerica entre 0 y 100");
        numero = sc.nextInt();

        if (numero >= 90 && numero <= 100) {
            System.out.println("calificación excelente");
        } else if (numero >= 79 && numero <= 89) {
            System.out.println("calificación buena");
        } else if (numero >= 70 && numero <= 79) {
            System.out.println("calificación regular");
        } else if (numero < 70) {
            System.out.println("calificación insuficiente");
        } else {
            System.out.println("numero fuera del rango");
        }
        sc.close();
    }
}
/*
 * Ejercicio 7: Clasificación de notas
 * Escribe un programa que tome una calificación numérica entre 0 y 100 y
 * clasifíquela como sigue:
 * • 90 - 100: Excelente
 * • 80 - 89: Bueno
 * • 70 - 79: Regular
 * • Menor a 70: Insuficiente
 */