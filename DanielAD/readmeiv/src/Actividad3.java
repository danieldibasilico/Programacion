import java.util.Scanner;

public class Actividad3 {
    public static void main(String[] args) {
        // variables
        Scanner scNumeros = new Scanner(System.in);
        Scanner scLetras = new Scanner(System.in);
        String nombrePasajero;
        double precioBaseBillete;
        double precioEquipajeAdicional;
        double numeroMaletas;
        double tasasAeroportuarias;
        boolean seguroViaje;
        boolean grupoFidealizacion;
        boolean tieneEquipaje;
        //variables para calcular
        double billeteSINTasas;
        double precioTotal;
        double precioMedioMaleta;
        boolean cumpleRequisitos;

        // operaciones
        System.out.println("Introduce nombre del pasajero");
        nombrePasajero = scLetras.nextLine();
        System.out.println("Introduce precio del billete");
        precioBaseBillete = scNumeros.nextDouble();
        System.out.println("Introduce precio del equipaje adicional");
        precioEquipajeAdicional = scNumeros.nextDouble();
        System.out.println("Introduce numero de maletas");
        numeroMaletas = scNumeros.nextDouble();
        System.out.println("Introduce monto de tasas aeroportuarias");
        tasasAeroportuarias = scNumeros.nextDouble();
        System.out.println("¿ha contratado seguro de viaje?");
        seguroViaje = scLetras.nextBoolean();
        System.out.println("¿pertenece al grupo de fidealización?");
        grupoFidealizacion = scLetras.nextBoolean();
        System.out.println("procesando...");

        billeteSINTasas = precioBaseBillete - tasasAeroportuarias;
        precioTotal = precioBaseBillete + precioEquipajeAdicional;
        precioMedioMaleta = precioEquipajeAdicional/numeroMaletas;
        cumpleRequisitos = grupoFidealizacion && seguroViaje;

        System.out.println("el precio del billete antes de las tasas es de: " + billeteSINTasas);
        System.out.println("el precio total es de: " + precioTotal);
        System.out.println("el precio medio por maleta es de: " + precioMedioMaleta);
        System.out.println("¿tiene seguro y grupo de fidelizacion?" + cumpleRequisitos);
        



        /*
         * Una compañía aérea necesita calcular el precio final de un billete.
         * 
         * El usuario introduce:
         * 
         * Nombre del pasajero. Precio base del billete. Precio del equipaje adicional.
         * Número de maletas. Tasas aeroportuarias. Si ha contratado seguro de viaje. Si
         * pertenece al programa de fidelización.
         * 
         * El programa debe calcular:
         * 
         * Precio del billete antes de tasas. Precio total. Precio medio por maleta.
         * Precio total expresado también en céntimos.
         * 
         * Además, debe crear las siguientes variables booleanas:
         * 
         * tieneEquipaje tieneSeguro esClienteFidelizacion
         * 
         * y una cuarta variable que indique si el pasajero cumple simultáneamente estas
         * condiciones:
         * 
         * pertenece al programa de fidelización y ha contratado seguro.
         */
    }
}