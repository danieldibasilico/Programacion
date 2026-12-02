public class DescuentoAFamilia {
    public static void main(String[] args) {
        int edadNiño = 7;
        int edadAdulto = 50;
        int edadAnciano = 70;
        boolean descuento;

        System.out.println("Bienvenido al sistema de descuentos para familias.");
        descuento = (edadNiño <8) && (edadAdulto >=25) && (edadAnciano >=65);
        System.out.println("¿El cliente es elegible para un descuento familiar? " + descuento);

    }
}
