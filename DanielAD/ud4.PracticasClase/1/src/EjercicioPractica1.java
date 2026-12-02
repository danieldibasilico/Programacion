public class EjercicioPractica1 {
    public static void main(String[] args) {
        int[] numeros = { 1, 2, 4, 7, 9, 1, 4, 7, 8, 6, 3, 4, 1, 10, 20 };
        int numerosPares = contarPares(numeros);
        System.out.println("cantidad de numeros pares: " + numerosPares);
        int[] numerosFiltrados = filtrarPares(numeros);
        System.out.println("numeros filtrados: ");
        mostrarArray(numerosFiltrados);
    }

    public static int contarPares(int[] numeros) {
        int contador = 0;
        for (int i : numeros) {
            if (i % 2 == 0) {
                contador++;
            }
        }
        return contador;

    }

    public static int[] filtrarPares(int[] numeros) {
        int contador2 = 0;
        int[] nuevoArray = new int[contarPares(numeros)];
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                nuevoArray[contador2] = numeros[i];
                contador2++;
            }
        }
        return nuevoArray;

    }

    public static void mostrarArray(int[] numeros) {
        for (int i : numeros) {
            System.out.print(i + ",");
        }
    }

}
/*
 * Ejercicio 4: Filtrar pares
 * Crea una función contarPares(int[] a) que devuelve cuántos números pares hay.
 * Crea una función filtrarPares(int[] a) que devuelve un array nuevo solo con
 * los pares (sin posiciones vacías). Usa contarPares dentro para saber el
 * tamaño.
 * Crea una función mostrar(int[] a).
 */