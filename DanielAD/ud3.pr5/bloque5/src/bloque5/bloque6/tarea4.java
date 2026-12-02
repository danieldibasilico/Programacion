package bloque5.bloque6;
import java.util.Scanner;

public class tarea4 {
        public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int numero;
        boolean tieneCarnet;

        System.out.println("indica un numero entre 10 y 20");
        numero = sc.nextInt();
        if(numero <= 20 && numero >= 10){
                System.out.println("numero dentro del margen");
        }
        System.out.println("numero fuera del margen");
    }
}
/*Pide un número y comprueba si está entre 10 y 20, ambos incluidos. */