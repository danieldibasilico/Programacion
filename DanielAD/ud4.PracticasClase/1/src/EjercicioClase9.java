import java.util.Scanner;

public class EjercicioClase9 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int[] numeros = { 1, 2, 3, 7, 4, 3, -1, -7, -3, -6 };
        int numerosPositivos = contarPositivos(numeros);
        int[] numerosFIltrados = filtrarPositivos(numeros);
        mostrarArray(numerosFIltrados);
    }

    public static int contarPositivos(int[] numeros) {
        int contador = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > 0) {
                contador++;
            }

        }
        System.out.println("total numero positivos: " + contador);
        return contador;

    }

    public static int[] filtrarPositivos(int[] numeros) {
        int[] numerosPositivos = new int[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > 0) {
                numerosPositivos[i] = numeros[i];

            }

        }

        return numerosPositivos;
    }

    public static void mostrarArray(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("numeros positivos" + numeros[i]);
        }
    }

}
/*
 * Crea una función 'contarPositivos(..) que recibe un array de números (que
 * pueden ser positivos y negativos)
 * Crea una función 'filtrarPositivos() que recibe un array de números (que
 * pueden ser positivos y negativos)
 * Devolverá un array solamente con los números positivos (no tendrá posiciones
 * vacías)
 * Crea una función para mostrar los arrays
 */