
public class ejerciciosClase {
    static String[] naturaleza = { "Sol", "Mar", "Cielo", "Campo", "Luna", "Árboles" };
    static String palabra;

    public static void main(String[] args) {
        /*
         * ejercicio1
         * // Crea un programa que pida diez números reales por teclado, los
         * // almacene en un array, y luego muestre todos sus valores. (VERSIÓN
         * AVANZADA)
         * // Crea un programa que pida diez números reales por teclado, los almacene en
         * un
         * // array. Añade una función que reciba el array y luego muestre todos sus
         * // valores.
         * System.out.println("dame 10 numeros");
         * Scanner sc = new Scanner(System.in);
         * int numeros;
         * int[] valores = new int[10];
         * for (int i = 0; i < 10; i++) {
         * valores[i] = sc.nextInt();
         * }
         * leerArray(valores);
         * }
         * 
         * public static void leerArray(int[] valores) {
         * for (int i = 0; i < valores.length; i++) {
         * System.out.println("posicion numero: " + (i + 1) + " con valor de: " +
         * valores[i]);
         * }
         */

        /*
         * ejercicio2
         * Crea un programa que pida diez números reales por teclado, los almacene en un
         * array, y luego muestre la suma de todos los valores.
         * 
         * System.out.println("dame 10 numeros");
         * Scanner sc = new Scanner(System.in);
         * int numeros;
         * int[] valores = new int[10];
         * for (int i = 0; i < 10; i++) {
         * valores[i] = sc.nextInt();
         * }
         * int suma = 0;
         * for (int i = 0; i < valores.length; i++) {
         * suma += valores[i];
         * }
         * System.out.println(suma);
         */

        /*
         * EJERCICIO3
         * Crea un programa que pida diez números reales por teclado, los almacene en un
         * array, y luego lo recorra para averiguar el máximo y mínimo y mostrarlos por
         * pantalla.
         * Scanner sc = new Scanner(System.in);
         * int[] array = { 5, 8, 3, 10, 28, 15 };
         * int max = array[0];
         * int min = array[0];
         * // int[] array = new int[10];
         * System.out.println("escribe 10 numeros: ");
         * for (int i = 0; i < array.length; i++) {
         * // array[i] = sc.nextInt();}
         * for (int i = 0; i < array.length; i++) {
         * if (array[i] > max) {
         * max = array[i];}
         * if (array[i] < min) {
         * min = array[i]; } }
         * System.out.println("el menor es: " + min);
         * System.out.println("el mayor es: " + max);
         */

        /*
         * EJERCICIO4
         * Crea un programa que pida veinte números enteros por teclado, los almacene en
         * un array y luego muestre por separado la suma de todos los valores positivos
         * y negativos.
         * System.out.println("dame 20 numeros");
         * Scanner sc = new Scanner(System.in);
         * int[] valores = new int[20];
         * for (int i = 0; i < 5; i++) {
         * valores[i] = sc.nextInt();}
         * int suma = 0;
         * int resta = 0;
         * for (int i = 0; i < valores.length; i++) {
         * if (valores[i] > 0) {
         * suma += valores[i];}
         * if (valores[i] < 0) {
         * resta += valores[i];}}
         * System.out.println(suma);
         * System.out.println(resta);
         */

        /*
         * EJERCICIO5
         * Tenemos una colección de palabras {"Sol", "Mar", "Cielo", "Campo", "Luna",
         * "Árboles"}. Preguntaremos al usuario una palabra, y debemos comprobar si la
         * palabra es una de nuestras palabras de la categoría "Naturaleza". Debes hacer
         * una función, que busque la palabra que introduce el usuario en el array, y
         * devolverá un booleano. Con el resultado de la función se imprimirá el
         * mensaje: "La palabra xxxx es de la colección "Naturaleza" / "La palabra XXXX
         * no es de nuestra colección"
         * 
         * palabra = pedriPalabra();
         * if (buscarPalabra()) {
         * System.out.println("la palabra: " + palabra +
         * " es de la coleccion naturaleza");} else {
         * System.out.println("la palabra: " + palabra +
         * " NO es de la coleccion naturaleza");}}
         * public static String pedriPalabra() {
         * Scanner sc = new Scanner(System.in);
         * System.out.println("Dime una palabra");
         * return sc.nextLine();}
         * public static boolean buscarPalabra() {
         * for (int i = 0; i < naturaleza.length; i++) {
         * if (palabra.equalsIgnoreCase(naturaleza[i])) {
         * return true;} else {}}
         * return false;}
         */

        /*
         * EJERCICIO 6
         * Crea un programa que mediante una fucnión cree un array con 100 números
         * enteros aleatorios entre 0 y 200, utilizando Math.random()- o la clase
         * Random, y luego le pida al usuario mediante una función un valor entero E.
         * Por último, crea otra función que devolverá cuántos valores del array son
         * igual o superiores a E.
         */
/*
        int[] aleatorios = crearAleatorio();
        int numero = pedirNumero();
        System.out.println(contarOcurrencias(numero, aleatorios));

    }

    public static int contarOcurrencias(int e,int[] aleatorios){
        int contador =0;
        for(int aleatorio:aleatorios){
            if (aleatorio==e) {
                contador++;
            }
        }
        return contador;
    }

    public static int[] crearAleatorio() {
        final int NUMEROS = 100;
        int[] aleatorios = new int[NUMEROS];
        Random rd = new Random();
        for (int i = 0; i < NUMEROS; i++) {
            aleatorios[i] = rd.nextInt(200);
            System.out.print(aleatorios[i] + ", ");
        }
        return aleatorios;
    }

    public static int pedirNumero() {
        Scanner sc = new Scanner(System.in);
        int numero = -1;
        do {
            try {
                System.out.println("Introduce un numero entero positivo");
                numero = sc.nextInt();
                if (numero < 0) {
                    System.out.println("no has introducido un numero");
                    continue;
                }
            } catch (Exception e) {
                System.out.println("no has introducido un numero");
                sc.nextLine();
            }
        } while (numero < 0);
        return numero; */


        
    }
}
