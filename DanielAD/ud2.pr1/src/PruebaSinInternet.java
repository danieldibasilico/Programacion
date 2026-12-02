import java.util.Scanner;

public class PruebaSinInternet {
    public static void main(String[] args) {
        // completa la declaración de variables
        String direccion;
        int numero;
        String letra;
        int cantidad;
        boolean pedido = true;
        double total;
        Scanner sc = new Scanner(System.in);
        final String articulo = "Artículo1";
        final double precio = 13.5;
        System.out.println("Introduce lo datos del pedido");

        // completa el código
        // pide la dirección
        System.out.println("Introduce tu direccion");
        direccion = sc.nextLine();
        // pide el número
        System.out.println("Introduce tu numero de calle");
        numero = sc.nextInt();
        sc.nextLine();
        // pide la letra
        System.out.println("Introduce la letra");
        letra = sc.nextLine();
        // pide la cantidad
        System.out.println("Introduce la cantidad");
        cantidad = sc.nextInt();

        // Muestra si el pedido es correcto
        // completa:
        // NECESITO EXPLICACION
        pedido = ((numero >= 1 && numero <= 5) && (cantidad >= 1 && cantidad <= 1000));
        pedido = ((!direccion.isEmpty()) && (!letra.isEmpty()));
        System.out.println("EL pedido es correcto");
        // MUESTRA EL PRECIO FINAL DEL PEDIDO TENIENDO EN CUENTA LA CANTIDAD
        // SI ME DAJE UN INT CON UN DOUBLE
        total = cantidad * cantidad;
        System.out.println("El precio final del pedido es: " + total);
    }
}
