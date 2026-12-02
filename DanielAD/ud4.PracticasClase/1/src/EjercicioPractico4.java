public class EjercicioPractico4 {
    public static void main(String[] args) {

        String[] palabras = { "casa", "perro", "programacion", "sol", "ordenador",
                "mesa", "teclado", "java", "arbol", "pantalla",
                "gato", "universidad", "libro", "clase", "raton",
                "examen", "ventana", "bus", "variable", "función" };
        int numeroMaximoPalabras = 5;
        int contador = contarLargas(palabras, numeroMaximoPalabras);
        System.out
                .println("numero de palabras con mas de " + numeroMaximoPalabras + " caracteres" + " son: " + contador);
        String[] palabrasLargas = filtrarLargas(palabras, numeroMaximoPalabras);
        mostrarArray(palabrasLargas);

    }

    public static int contarLargas(String[] palabras, int numeroMaximoPalabras) {
        int contador = 0;
        for (String letra : palabras) {
            if (letra.length() > numeroMaximoPalabras) {
                contador++;
            }
        }

        return contador;

    }

    public static String[] filtrarLargas(String[] palabras, int numeroMaximoPalabras) {
        String[] palabrasLargas = new String[contarLargas(palabras, numeroMaximoPalabras)];
        int j=0;
        for (int i = 0; i < palabras.length; i++) {
            if (palabras[i].length() > numeroMaximoPalabras) {
                palabrasLargas[j] = palabras[i];
                j++;
            }

        }

        return palabrasLargas;

    }

    public static void mostrarArray(String[] palabras) {
        for (String i : palabras) {
            System.out.print(i + ",");
        }
    }

}

/*
 * Ejercicio 5: Palabras (String)
 * Crea una función contarLargas(String[] a, int n) que devuelve cuántas
 * palabras tienen más de n letras. Usa length() para la palabra.
 * Crea una función filtrarLargas(String[] a, int n) que devuelve un array solo
 * con esas palabras (sin posiciones vacías).
 * Crea una función mostrar(String[] a).
 */