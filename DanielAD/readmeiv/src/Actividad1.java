import java.util.Scanner;

public class Actividad1 {
    public static void main(String[] args) {
        // variables
        Scanner scNumeros = new Scanner(System.in);
        double kilomeotrosRecorridos;
        double LitrosCombustibleUtilizado;
        double precioPagadoPorCombustible;
        double precioActualLitroGasolina;
        double consumoMeDIO;
        double costeRuta;
        double costeActual;
        double diferencia;

        // peticiones
        System.out.println("Calculadora del consumo de combustible");
        System.out.println("Introduce los kilometros recorridos.");
        kilomeotrosRecorridos = scNumeros.nextInt();
        System.out.println("Introduce los litros de combustible utilizados.");
        LitrosCombustibleUtilizado = scNumeros.nextInt();
        System.out.println("Introduce el precio pagado por combustible");
        precioPagadoPorCombustible = scNumeros.nextInt();
        System.out.println("Introduce el precio actual de la gasolina");
        precioActualLitroGasolina = scNumeros.nextDouble();
        System.out.println("procesando...");


        //operaciones
        costeRuta = precioPagadoPorCombustible;
        consumoMeDIO = (LitrosCombustibleUtilizado / kilomeotrosRecorridos) * 100;
        costeActual = LitrosCombustibleUtilizado * precioActualLitroGasolina;
        diferencia = precioActualLitroGasolina / costeActual; 
        System.out.println("Consumo medio: " + consumoMeDIO + "Litros");
        System.out.println("el coste de la ruta fue: " + costeRuta + "euros");
        System.out.println("coste de la ruta fue: " + costeActual);
        System.out.println("la diferencia con el precio actual de la gasolina fue: " +diferencia);

    }

}

/*
 * Una aplicación para motociclistas quiere calcular el consumo de combustible
 * realizado durante una ruta.
 * 
 * El usuario debe introducir:
 * 
 * Los kilómetros recorridos. Los litros de combustible utilizados. El precio
 * pagado por el combustible. El precio actual del litro de gasolina.
 * 
 * El programa debe calcular:
 * 
 * El consumo medio en litros cada 100 km. El coste real de la ruta. Cuánto
 * habría costado repostar esos mismos litros al precio actual. La diferencia
 * entre ambos precios.
 * 
 * Además, la aplicación debe determinar mediante una variable boolean si el
 * consumo de la motocicleta es inferior o igual a 5 litros cada 100 km.
 * 
 * Por último, debe mostrar un resumen de la ruta.
 */