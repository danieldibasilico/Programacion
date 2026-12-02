package bloque5.bloque7;

public class Ejercicio8 {
    public static void main(String[] args) {
        String precio1 = "19";
        String cantidad = "3";
        int conversion;
        int conversion2;
        double descuento = 0.10;

        conversion = Integer.valueOf(precio1);
        conversion2 = Integer.valueOf(cantidad);
        double precioTotal = conversion * conversion2;

        System.out.println("precio total = " + precioTotal);

        double decimas = conversion * (double) conversion2;

        System.out.println("precio con decimas = " + decimas);

        precioTotal = decimas - (descuento*precioTotal);

        System.out.println("precio total con descuento = " + precioTotal);

    }
}
