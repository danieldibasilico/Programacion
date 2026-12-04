import java.util.Scanner;

import Clases.Informatica;

public class App {
   static Scanner scNumeros = new Scanner(System.in);
   static Scanner scLetras = new Scanner(System.in);

   public static void main(String[] args) throws Exception {
      // Instancias principales
      String nombreAula = "";
      int numeroOrdenadores = 0;
      int codigo = 0;
      String marca = "";
      String modelo = "";
      int opcion = 0;
      Informatica informatica;
      // Inicio de la aplicacion
      System.out.println("dime el nombre del aula de informatica");
      nombreAula = scNumeros.nextLine();
      System.out.println("Dime la cantidad de ordenadores");
      numeroOrdenadores = scNumeros.nextInt();
      if (numeroOrdenadores < 0 && numeroOrdenadores > 15) {
         informatica = new Informatica(nombreAula);
      } else {
         informatica = new Informatica(nombreAula, numeroOrdenadores);
      }

      do {

         System.out.println("Bienvenido");
         System.out.println("1. Registar ordenador");
         System.out.println("2. Listar ordenadores");
         System.out.println("3. Asignar ordenador");
         System.out.println("4. Liberar ordenador");
         System.out.println("5. Salir");
         opcion = scNumeros.nextInt();

         switch (opcion) {
            case 1:
               System.out.println("Codigo de ordenador");
               codigo = scNumeros.nextInt();
               System.out.println("Dime marca del ordenador");
               marca = scLetras.nextLine();
               System.out.println("Dime modelo de ordenador");
               modelo = scLetras.nextLine();
               if (informatica.registrarOrdenador(codigo, marca, modelo)) {
                  System.out.println("Ordenador registrado con exito");
               } else {
                  System.out.println("No se ha podido registrar el ordenador");
               }
               break;
            case 2:
               System.out.println(informatica.toString());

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
      } while (opcion != 5);

   }

}
