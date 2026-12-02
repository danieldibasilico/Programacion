import java.util.Scanner;

public class UnaCompraSencilla {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Ingrese precio de la unidad:");
    int precio = sc.nextInt();
    System.out.println("Ingreso cantidad de unidades:");
    int unidades = sc.nextInt();
    int precioTotal = precio * unidades;
    System.out.println("Precio total: " + precioTotal);
    }   
}