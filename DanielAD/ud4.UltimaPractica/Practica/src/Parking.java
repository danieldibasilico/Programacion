import java.util.Scanner;

public class Parking {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        // Inicio de variables
        final String[] plazas = { null, null, null, null, null, null, null, null };
        final double tarifaBase = 2.50;
        final int limiteEstancia = 24;
        String[] InicioPlazas = Inicializar(plazas);
        boolean salir = true;

        do {
            int opciones = menuOpciones();
            switch (opciones) {

                case 1:
                    // vacio el buffer
                    sc.nextLine();
                    String vehiculo = entradaVehiculo();
                    for (int i = 0; i < plazas.length; i++) {
                        if (plazas[i].equalsIgnoreCase("LIBRE")) {
                            plazas[i] = vehiculo;
                            System.out.println("vehiculo asignado a la plaza: " + (i + 1));
                            break;
                        }
                    }
                    break;

                case 2:
                    sc.nextLine();
                    salidaVehiculo(plazas, tarifaBase, limiteEstancia);

                    break;

                case 3:
                    MostrarEstadoParking(plazas);

                    break;

                case 4:
                    sc.nextLine();
                    buscarVehiculo(plazas);
                    break;

                case 5:

                    break;

                case 6:
                    salir = false;
                    System.out.println("has salido");
                    break;

                default:
                    System.out.println("opcion no encontrada");
                    break;

            }
        } while (salir);

    }

    // funcion que se realiza al inicio del programa para dejar las plazas en
    // "LIBRE"
    public static String[] Inicializar(String[] plazas) {
        for (int i = 0; i < plazas.length; i++) {
            String libre = "LIBRE";
            plazas[i] = libre;
        }
        return plazas;
    }

    // funcion de comprobacion de numero para el menu
    public static int menuOpciones() {
        int opciones;
        do {
            System.out.println("=== MENÚ PRINCIPAL ===\r\n" + //
                    "1. Registrar entrada de vehículo\r\n" + //
                    "2. Registrar salida de vehículo\r\n" + //
                    "3. Mostrar estado del parking\r\n" + //
                    "4. Buscar vehículo por matrícula\r\n" + //
                    "5. Estadísticas de ocupación y recaudación media\r\n" + //
                    "6. Salir\r\n" + //
                    "seleccione una opcion: ");
            if (sc.hasNextInt()) {
                opciones = sc.nextInt();
                if (opciones >= 1 && opciones <= 6) {
                    return opciones;
                } else {
                    System.out.println("Opcion no valida (1-6)");
                }
            } else {
                sc.next();
                System.out.println("No es un numero");
            }

        } while (true);
    }

    public static boolean comprobarMatricula(String matricula) {
        if (matricula.length() != 8) {
            System.out.println("Matricula no valida...");
            return false;
        }
        for (int i = 0; i <= 3; i++) {
            if (!Character.isDigit(matricula.charAt(i))) {
                System.out.println("Matricula no valida..." + matricula + " los 4 primeros elementos no son numero");
                return false;
            }
        }
        if (!(matricula.charAt(4) == '-')) {
            System.out.println("Matricula no valida..." + matricula + " falta el guion '-' ");
            return false;
        }
        for (int i = 5; i < 8; i++) {
            if (!Character.isLetter(matricula.charAt(i))) {
                System.out.println("Matricula no valida..." + matricula + " los 3 ultimos elementos no son letras");
                return false;
            }
        }
        return true;
    }

    public static String entradaVehiculo() {
        boolean comprobarMatricula = true;
        String matricula;
        do {
            System.out.println("Introduce la matricula (modelo ejemplo: 5124-HRB)");
            matricula = sc.nextLine();
            matricula = matricula.trim().toUpperCase();
            comprobarMatricula = comprobarMatricula(matricula);
        } while (!comprobarMatricula);

        return matricula;

    }

    public static void salidaVehiculo(String[] plazas, double tarifaBase, int limiteEstancia) {
        int horas = 0;
        System.out.println(" - - -SALIDA DE VEHICULO Y COBRO - - -");
        String matricula = entradaVehiculo();
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i].equals(matricula)) {
                System.out.println("vehiculo con matricula: " + plazas[i] + " encontrado");
            }
        }
        System.out.println("Introduzca horas de estancia: ");
        if (sc.hasNextInt() && (horas = sc.nextInt()) < limiteEstancia) {
            horas = sc.nextInt();
        }
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i].equals(matricula)) {
                System.out.println("Plaza: " + (i + 1) + " liberada");
                plazas[i] = "LIBRE";
            }
        }
        System.out.println(
                "Calculo de tarifa (" + horas + "h x " + tarifaBase + "E/h): Total a pagar = " + tarifaBase * horas);

    }

    public static void MostrarEstadoParking(String[] plazas) {
        int contador = 0;
        System.out.println(" - - -Estado actual del parking (8PLAZAS) - - - ");
        for (int i = 0; i < plazas.length; i++) {
            if (!plazas[i].toString().equalsIgnoreCase("LIBRE")) {
                System.out.println("Plaza " + (i + 1) + ": " + plazas[i] + " (OCUPADA)");
                contador++;
            } else {
                System.out.println("Plaza " + (i + 1) + ": " + plazas[i]);
            }
        }
        System.out.println("Plazas ocupadas: " + contador + "/" + plazas.length);
    }

    public static void buscarVehiculo(String[] plazas) {
        String matricula = entradaVehiculo();
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i].equals(matricula)) {
                System.out.println("matricula " + plazas[i] + " encontrada en plaza numero " + (i + 1));
            }
        }
        System.out.println("Matricula no encontrada en la base de datos");
    }

}
