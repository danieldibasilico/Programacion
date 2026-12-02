package bloque5.bloque2;

import java.util.Scanner;

public class tarea3 {
    public static void main(String[] args) {
               Scanner sc = new Scanner(System.in);
        int numero;
        System.out.println("Introduce tu edad");
        numero = sc.nextInt();

        if(numero >= 18){
            System.out.println("es mayo de edad");
        }else{
            System.out.println("es menor de edad");
        }
    }
}

/*Pide la edad y muestra si la persona es mayor o menor de edad. */