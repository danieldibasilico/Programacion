public class PuedeAccederAlNivel {
    public static void main(String[] args) {
        int nivel = 5;
        int monedas = 110;
        boolean tieneLlave = true;
        boolean puedeAcceder;

        puedeAcceder = nivel >= 5 && monedas >= 100 && tieneLlave;
        System.out.println("estas listo para este nivel?: " + puedeAcceder);

    }
    
}
