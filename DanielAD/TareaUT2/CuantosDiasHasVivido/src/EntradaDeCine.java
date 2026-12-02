import java.util.Scanner;

public class EntradaDeCine {
    public static void main(String[] args) {
        int edad = 0; String nombre; int numeroEntradas = 0; final int precioentrada = 8; int entradas; boolean entradaInfantil = true;
        Scanner scNumero = new Scanner(System.in);
        Scanner scLetra = new Scanner(System.in);
        
        System.out.println("Escribre tu nombre: ");
        nombre = scLetra.nextLine();
        System.out.println("Escribe tu edad: ");
        edad = scNumero.nextInt();
        System.out.println("Escribe el numero de entradas que necesitas: ");
        numeroEntradas = scNumero.nextInt();
        entradas = numeroEntradas*precioentrada;
        entradaInfantil = (edad <= 12);

        System.out.println("Hola " + nombre + ", el precio total: " + entradas + "$ tiene derecho a entrada infantil: " + entradaInfantil);

    }
}
