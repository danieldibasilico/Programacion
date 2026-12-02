public class EjercicioPractica2 {
    public static void main(String[] args) {

        int[] array1 = { 10, 20, 40, 60 };
        int[] array2 = { 10, 20, 40, 60 };
        int[] resultado = sumarArrays(array1, array2);
        mostrarArray(resultado);

    }

    public static int[] sumarArrays(int[] array1, int[] array2) {
        int[] arraySumado = new int[(array1.length)];
        for (int i = 0; i < array1.length; i++) {
           arraySumado[i] = array1[i] + array2[i];
        }
        return arraySumado;
    }

    public static void mostrarArray(int[] numeros) {
        for (int i : numeros) {
            System.out.print(i + ",");
        }
    }
}

/*
 * Ejercicio 3: Sumar dos arrays
 * Crea una función sumarArrays(int[] a, int[] b) que recibe dos arrays del
 * mismo tamaño y devuelve un array nuevo donde cada posición es la suma de las
 * posiciones de a y b.
 * Crea una función mostrar(int[] a).
 */