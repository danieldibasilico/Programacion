public class ViajeEnMoto {
       public static void main(String[] args) throws Exception{

        //inicio de recorrido de la moto
        int kmRecorridos = 125;//km
        int combustible = 8;//lt
        int velocidad = 90;//km/h
        System.out.println("kilometros recorrido = " + kmRecorridos + " combustible = " + combustible + " velocidad = " + velocidad);
        
        //durante el viaje 
        System.out.println("Durante el viaje");
        kmRecorridos = 125+75;//km
         System.out.println("kilometros recorrido: " + kmRecorridos + "km");//km
        combustible = 8-3;//lt
        System.out.println("combustible actual " + combustible + " litros");//lt
        //despues 
        velocidad = 90+20;
        System.out.println("velocidad = " + velocidad + "km/h");
 }
}