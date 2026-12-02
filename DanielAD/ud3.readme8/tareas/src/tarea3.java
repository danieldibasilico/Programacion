import java.util.Scanner;

public class tarea3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int venta = 0;
        int libro = 0;
        int RecaudaciónTotal=0;
        double precioMedio;

        do {
            System.out.println("precio de libro vendido: ");
            venta = sc.nextInt();
            if (venta >0) {
                libro++;
                RecaudaciónTotal = venta + RecaudaciónTotal;
                System.out.println("precio del libro " + venta);
            }else{
            System.out.println("no se ha realizado una venta");}
        } while (venta != 0);
        System.out.println("resultados del dia de hoy...");
        precioMedio = ((double)RecaudaciónTotal/libro);
        System.out.println("libros vendidos: " + libro);
        System.out.println("recaudacion total: " + RecaudaciónTotal);
        System.out.println("precio medio: " + precioMedio + "%");
        sc.close();
    }
}
/*
 * Durante la Semana Cervantina se venden ejemplares de diferentes obras.
 * 
 * El programa debe pedir continuamente el precio de cada libro vendido.
 * 
 * Si se introduce un precio mayor que 0, se considera una venta.
 * 
 * Si se introduce 0, termina la venta.
 * 
 * Al finalizar debe mostrar:
 * 
 * Número de libros vendidos. Recaudación total.
 * 
 * Precio medio de los libros vendidos.
 * 
 * Ejemplo:
 * 
 * Precio del libro: 15
 * Precio del libro: 20
 * Precio del libro: 12
 * Precio del libro: 18
 * Precio del libro: 0
 * 
 * Libros vendidos: 4
 * Recaudación: 65 €
 * Precio medio: 16.25 €
 * 
 */