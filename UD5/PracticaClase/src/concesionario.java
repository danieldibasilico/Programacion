public class concesionario {
    public static void main(String[] args) {

        coche fiat = new coche();
        coche ferrari = new coche();

        fiat.setPrecio(800);
        System.out.println(fiat.getPrecio());
        fiat.setColor("Blanco");
        fiat.descuento();
        System.out.println(fiat.getPrecio());
        

        ferrari.setPrecio(2000);
        System.out.println(ferrari.getPrecio());
        ferrari.setColor("Blanco");
        ferrari.descuento();
        System.out.println(ferrari.getPrecio());
    }

}
