public class EstaPermitidoContinuar {
public static void main(String[] args) {
    boolean tieneCarnet = true;
    boolean tieneSeguro = true;
    boolean motoAveriada = false;
    boolean puedeCircular;

    puedeCircular = tieneCarnet && tieneSeguro && !motoAveriada;

    System.out.println("el coche puede circular? " + puedeCircular);

    }
}