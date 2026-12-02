import java.util.Scanner;

public class BucleFor {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        double precioTotal = 0;
        double precio;
        int cantidad;
        final double descuento = 0.10;
        int articulos;
        System.out.println("introduce la cantidad de articulos");
        articulos = sc.nextInt();
        for (int i = 0; i < articulos; i++) {
            System.out.println("introduce el precio");
            precio = sc.nextDouble();
            System.out.println("introduce la cantidad");
            cantidad = sc.nextInt();
            precioTotal = precioTotal + precio * cantidad;

        }
        precioTotal = precioTotal - (precioTotal * descuento / 100);
        System.out.println(precioTotal);

        sc.close();

    }
}
