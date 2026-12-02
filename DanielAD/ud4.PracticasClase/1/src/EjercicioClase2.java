import java.util.Scanner;

public class EjercicioClase2 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        /*
         * /*
         * Desarrolla un programa en Java que permita jugar a adivinar las capitales
         * de
         * varios países europeos.
         * El programa dispone de dos arrays de tipo String: uno contiene los
         * nombres de
         * los países y otro contiene sus respectivas capitales. Ambos arrays están
         * relacionados mediante su posición: el país situado en el índice i tiene
         * como
         * capital la ciudad situada en el mismo índice i del segundo array.
         * Utiliza las siguientes declaraciones e inicializaciones:
         * String[] paises = {
         * "España", "Francia", "Italia", "Alemania",
         * "Portugal", "Bélgica", "Grecia", "Austria",
         * "Noruega", "Polonia"
         * };
         * String[] capitales = {
         * "Madrid", "París", "Roma", "Berlín",
         * "Lisboa", "Bruselas", "Atenas", "Viena",
         * "Oslo", "Varsovia"
         * };
         * Scanner sc = new Scanner(System.in);
         * int aciertos = 0;
         * String[] paises = { "España", "Francia", "Italia", "Alemania",
         * "Portugal", "Bélgica", "Grecia", "Austria",
         * "Noruega", "Polonia" };
         * 
         * String[] capitales = { "Madrid", "París", "Roma", "Berlín", "Lisboa",
         * "Bruselas", "Atenas", "Viena", "Oslo",
         * "Varsovia" };
         * System.out.println("adivina al capital de:  Alemania");
         * String palabra = sc.nextLine();
         * 
         * for (int i = 0; i < capitales.length; i++) {
         * 
         * if (capitales.equals(palabra)) {
         * System.out.println("correcto");
         * aciertos++;
         * } else {
         * System.out.println("incorrecto");
         * }
         * 
         * }
         */

        /*
         * Ejercicio 5. Busca la palabra
         * Objetivo: buscar cadenas y trabajar con sus posiciones.
         * Enunciado
         * Desarrolla un programa que solicite al usuario una palabra y compruebe si
         * está incluida en el siguiente array:
         * String[] palabras = {
         * "Java", "Python", "Kotlin", "C", "JavaScript",
         * "Ruby", "Swift" };
         * Si encuentra la palabra, mostrará su posición en el array. Si no la
         * encuentra, indicará que no está almacenada.
         * La comparación no debe distinguir entre mayúsculas y minúsculas. Para ello,
         * puedes utilizar el método equalsIgnoreCase() de la clase String.
         * Ampliación
         * Solicita una letra al usuario y muestra todas las palabras que comiencen por
         * esa letra.
         * Scanner sc = new Scanner(System.in);
         * String[] palabras = { "Java", "Python", "Kotlin", "C", "JavaScript", "Ruby",
         * "Swift" };
         * System.out.println("escribe una letra");
         * // System.out.println("escribe una palabra");
         * // String palabra = sc.nextLine();
         * char letra = sc.nextLine().charAt(0);
         * // buscarPalabra(palabras,palabra);
         * //palabrasXletra(palabras, letra);
         * }
         * public static void buscarPalabra(String[] palabras, String palabra) {
         * for (int i = 0; i < palabras.length; i++) {
         * if (palabra.equalsIgnoreCase(palabras[i])) {
         * System.out.println("se encuentra la palabra: " + palabras[i]);
         * }
         * }
         * System.out.println("no se ha encontrado la palabra");
         * }
         * public static void palabrasXletra(String[] palabras, char letra) {
         * for (String letra : palabras) {
         * if (letra1.charAt(0)) {
         * System.out.println(
         * "las siguientes palabras comienzan por: " + letra1 + " palabra encontrada: "
         * + palabras[i]);
         * }
         * }
         */

        /*
         * Ejercicio 3. Encuentra el número
         * Objetivo: buscar elementos en un array y contar coincidencias.
         * Enunciadoado
         * 4, 7, 2, 7, 9, 4, 7, 1, 5, 2 };
         * El programa deberá indicar si el número está presente y cuántas veces
         * aparece.
         * No se permite utilizar métodos de búsqueda de librerías. Debes recorrer el
         * array mediante un bucle.
         * Ampliación
         * Muestra todas las posiciones en las que aparece el número introducido.
         */

        /*
         * System.out.println("indica el numero a buscar");
         * int[] numeros = {4, 7, 2, 7, 9, 4, 7, 1, 5, 2 };
         * int numero = sc.nextInt();
         * int contador =0;
         * 
         * for(int i=0; i<numeros.length;i++){
         * if (numeros[i] == numero) {
         * contador++;
         * }
         * }
         * System.out.println("se han encontrado: " + contador +
         * " coincidencia con el numero: " + numero);
         */
        System.out.println("indica el numero a buscar");
        int[] numeros = { 4, 7, 2, 7, 9, 4, 7, 1, 5, 2 };
        int numero = sc.nextInt();
        int contador = 0;
        int contando = buscarNumeros(numeros, numero, contador);
        System.out.println("numero de palabras: " + contando);

    }

    public static int buscarNumeros(int[] numeros, int numero, int contador) {
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == numero) {
                contador++;
            }
        }
        return contador;
    }
}
