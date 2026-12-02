import java.util.Scanner;

public class EjercicioClase8 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int[] numeros = pedirNumero();
        mostrarArray(numeros);
        int[] numerosII = invertirNumeros(numeros);
        mostrarArray(numerosII);

    }

    public static int[] pedirNumero() {
        int cantidadArray;
        System.out.println("dime el tamaño del array");
        cantidadArray = comprobarNumero();
        int[] numeros = new int[cantidadArray];
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Introduce un numero");
            numeros[i] = comprobarNumero();
        }

        return numeros;

    }

    public static int[] invertirNumeros(int[] numeros) {
        int[] numeroAlReves = new int[numeros.length];
        int contador = numeros.length - 1;
        for (int i = 0; i < numeros.length; i++) {
            numeroAlReves[i] = numeros[contador];
            contador--;
        }
        return numeroAlReves;

    }

    public static void mostrarArray(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + ",");
        }
        System.out.println();

    }

    public static int comprobarNumero() {
        int numero = 0;
        boolean continua = true;
        do {
            try {
                numero = Integer.parseInt(sc.nextLine());
                if (numero > 0) {
                    return numero;
                }
                System.out.println("Esto no es un caracter valido, introduce un numero");

            } catch (Exception e) {
                System.out.println("Esto no es un caracter valido, introduce un numero");
            }

        } while (continua);
        return numero;

    }

}
/*
 * #REPASO
 * ##Ejercicio 1
 * Crea una función que pedirá al usuario distintos números al comenzar pedirá
 * cuántos números quiere introducir
 * Crea una función que invertirá los números introducidos por el
 * usuario
 * Por ejemplo: {1,5,2,7}
 * devolverá : {7,2,5,1}
 * Crea una función para mostrar los números, que utilizaremos para
 * mostrar los números que ha introducido el usuario,
 * y los números invertidos.
 */
