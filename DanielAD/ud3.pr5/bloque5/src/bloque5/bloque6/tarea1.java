package bloque5.bloque6;
import java.util.Scanner;

public class tarea1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        final int mayorEdad = 18;
        int edad;
        boolean tieneCarnet;

        System.out.println("¿que edad tienes?");
        edad = sc.nextInt();
        System.out.println("¿tiene carnet de conducir? responde (true or false)");
        tieneCarnet = sc.nextBoolean();
        if(edad >= 18 && tieneCarnet == true){
                System.out.println("puedes conducir");
        }
        System.out.println("no puedes conducir");
    }
}

/* Pide edad y si tiene carnet (boolean). Puede conducir solamente si tiene 18 años o más y tiene carnet. */