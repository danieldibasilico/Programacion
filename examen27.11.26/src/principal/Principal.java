package principal;
import java.util.Scanner;
import clases.Ordenador;

public class Principal {
    static Scanner sc = new Scanner(System.in);
    static Scanner scLetra = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        int opciones;
        int contador = 0;
        Ordenador[] ordenadores = new Ordenador[15];

        /*
         * ordenadores[0] = new Ordenador(123, "usus","paco",true);
         * ordenadores[1] = new Ordenador(456, "usus","paco",true);
         * ordenadores[2] = new Ordenador(789, "usus","paco",true);
         * ordenadores[3] = new Ordenador(987, "usus","paco",true);
         */
        do {
            System.out.println("===MENU===");
            System.out.println("1. Registar ordenador");
            System.out.println("2. Listar ordenadores");
            System.out.println("3. Asignar ordenador a alumno");
            System.out.println("4. Liberar ordenador");
            System.out.println("5. Salir");
            opciones = sc.nextInt();

            switch (opciones) {
                case 1:
                    System.out.println("Dime el codigo del ordenador");
                    int codigo = sc.nextInt();
                    System.out.println("Dime la marca del ordenador");
                    String marca = scLetra.nextLine();
                    System.out.println("Dime el modelo del ordenador");
                    String modelo = scLetra.nextLine();
                    if (buscarEnArray(ordenadores, codigo) == true) {
                        ordenadores[contador] = new Ordenador(codigo, marca, modelo, true);
                        contador++;
                    } else {
                        System.out.println("Error");
                    }

                    break;
                case 2:
                    System.out.println("===LISTA DE ORDENADORES===");
                    for (int i = 0; i < ordenadores.length; i++) {
                        if (ordenadores[i] == null) {
                        } else {
                            if (ordenadores[i].isDisponible() == true) {
                                System.out.println(
                                        "Codigo:" + ordenadores[i].getCodigo() + " Marca:" + ordenadores[i].getMarca()
                                                + " Modelo:" + ordenadores[i].getModelo() + " Estado: Disponible");
                            } else {
                                System.out.println(
                                        "Codigo:" + ordenadores[i].getCodigo() + " Marca:" + ordenadores[i].getMarca()
                                                + " Modelo:" + ordenadores[i].getModelo() + " Estado: Ocupado");
                            }
                        }

                    }
                    break;
                case 3:
                    System.out.println("Codigo de ordenador a asignar");
                    int codigoOrdenador = sc.nextInt();
                    int indice;
                    indice = AsignarOrdenador(ordenadores, codigoOrdenador);
                    if (indice != 100) {
                        System.out.println("Ordenador asignado a alumno");
                        ordenadores[indice].setDisponible(false);
                    } else {
                        System.out.println("No se ha podido asignar el ordenador");
                    }

                    break;

                case 4:
                    System.out.println("Codigo de ordenador a liberar");
                    int code = sc.nextInt();
                    int ind;
                    ind = LiberarOrdenador(ordenadores, code);
                    if (ind != 100) {
                        System.out.println("Ordenador liberado");
                        ordenadores[ind].setDisponible(true);
                    } else {
                        System.out.println("Error");
                    }

                    break;
                case 5:
                    System.out.println("HAS SALIDO");

                    break;

                default:
                    System.out.println("ERROR");
                    break;
            }

        } while (opciones != 5);

    }

    public static boolean buscarEnArray(Ordenador[] ordenadores, int codigo) {
        for (int i = 0; i < ordenadores.length; i++) {
            if (ordenadores[i] != null) {
                if (codigo == ordenadores[i].getCodigo()) {
                    return false;
                }
            }
        }
        return true;

    }

    public static int AsignarOrdenador(Ordenador[] ordenadores, int codigo) {
        for (int i = 0; i < ordenadores.length; i++) {
            if (ordenadores[i] != null) {
                if (codigo == ordenadores[i].getCodigo()) {
                    if (ordenadores[i].isDisponible() == true) {
                        return i;
                    } else {
                        System.out.println("ERROR: Ordenador no disponible");
                    }
                }
            }
        }
        System.out.println("Ordenador no existente");
        return 100;
    }

    public static int LiberarOrdenador(Ordenador[] ordenadores, int codigo) {
        for (int i = 0; i < ordenadores.length; i++) {
            if (ordenadores[i] != null) {
                if (codigo == ordenadores[i].getCodigo()) {
                    if (ordenadores[i].isDisponible() == false) {
                        return i;
                    } else {
                        System.out.println("ERROR: Ordenador ya disponible");
                    }
                }
            }
        }
        System.out.println("Ordenador no existente");
        return 100;
    }

}
