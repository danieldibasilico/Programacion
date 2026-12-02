public class LaCuentaDelRestaurante {
    public static void main(String[] args) {
        double comida = 42.50; 
        double bebida = 8.75;
        double postre = 6.60;
        double total = comida+bebida+postre;
        double descuento = -10;
        double propina = -5;
        //primera cuenta
        System.out.println("Cuenta");
        System.out.println("comida: " + comida );
        System.out.println("bebida: " + bebida );
        System.out.println("postre: " + postre );
        System.out.println("descuento: " + descuento);
        System.out.println("propina: " + propina );
        System.out.println("total: " + (total+descuento+propina));
    }
}
