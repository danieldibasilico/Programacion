public class EjercicioPractico3 {
    public static void main(String[] args) {
        int[] numeros = { 30, 34, 14, 51, 10, 5, 24, 44, 66, 2 };
        int numeroMenor = buscarMinimo(numeros);
        System.out.println(numeroMenor);
        double media = calcularMedia(numeros);
        System.out.println(media);
    }

    public static int buscarMinimo(int[] numeros) {
        int numeroMenor = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (i >= numeros[i]) {
                numeroMenor = numeros[i];
            }
        }
        return numeroMenor;
    }

    public static double calcularMedia(int[] numeros) {
        int sumaDeNumeros =0;
        for (int i = 0; i < numeros.length; i++) {
                sumaDeNumeros = sumaDeNumeros +numeros[i];
        }
            double resultado = sumaDeNumeros / numeros.length;
        return resultado;
    }

}

/*
 * Ejercicio 4: Mínimo y media
 * Crea una función buscarMinimo(int[] a) que devuelve el número más pequeño.
 * Crea una función calcularMedia(int[] a) que devuelve la media con decimales.
 * Crea una función contarSobreMedia(int[] a) que devuelve cuántos números son
 * mayores que la media. Usa calcularMedia dentro.
 */