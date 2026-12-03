import java.util.Scanner;

import Clases.Informatica;

public class App {
   static Scanner scNumeros = new Scanner(System.in);
   static Scanner scLetras = new Scanner(System.in);
public static void main(String[] args) throws Exception {
   Informatica claseInfo = new Informatica();
   

    int opcion = 0;
    System.out.println("Bienvenido");
    System.out.println("1. Registar ordenador");
    System.out.println("2. Listar ordenadores");
    System.out.println("3. Asignar ordenador");
    System.out.println("4. Liberar ordenador");
    System.out.println("5. Salir");
   opcion = scNumeros.nextInt();
    do{

        switch (opcion) {
            case 1:
               registrarOrdenador();
                    
            break;
               case 2:
                    
            break;
               case 3:
                    
            break;
               case 4:
                    
            break;
               case 5:
               System.out.println("Has salido");
            break;
                default:
                    System.out.println("ERROR: ESTAS EN EL SWITCH");
                    break;
            }
        }while(opcion != 5);




    }


   public static void registrarOrdenador(){


   }



}
