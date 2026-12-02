import java.util.Scanner;

public class EjercicioClase3 {
    public static void main(String[] args) {

        /*
         * Objetivo: practicar el manejo de cadenas de caracteres (String) en Java.
         * Requisitos
         * Escribe una función llamada nombrePagina(String url) que reciba una URL y
         * devuelva el nombre del último recurso indicado en ella.
         * Para obtenerlo, debes tener en cuenta las siguientes condiciones:
         * Si la URL termina en /, la función devolverá la cadena "index.html", ya que
         * no se indica explícitamente el nombre de un recurso después de la última
         * barra.
         * Si la URL no termina en /, la función devolverá la cadena que aparece después
         * del último carácter /.
         * Ejemplos
         * URL recibida Resultado
         * https://github.com/DAW-1B/programacion/blob/main/UT4/readmeII.md readmeII.md
         * https://www.ejemplo.com/documentacion/manual.pdf manual.pdf
         * https://www.ejemplo.com/imagenes/ index.html
         * https://www.ejemplo.com/ index.html
         * https://www.ejemplo.com/index.html index.html
         * Restricciones
         * La función debe recibir una cadena y devolver otra cadena.
         * Debes resolver el ejercicio utilizando los métodos de la clase String.
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("dame al url");
        String url = sc.nextLine();
        String ultimo = nombrePagina(url);
        System.out.println(ultimo);
        sc.close();
    }
    public static String nombrePagina(String url) {
        if (url.endsWith("/")) {
            return "index.html";
        } else if (!url.endsWith("/")) {
            int posicion = url.lastIndexOf("/");
            return url.substring(posicion);
        }
        return "fallo";
    }
}
