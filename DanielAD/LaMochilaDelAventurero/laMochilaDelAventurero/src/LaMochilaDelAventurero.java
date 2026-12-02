public class LaMochilaDelAventurero {
    public static void main(String[] args) throws Exception {

//definicion de primeros parametros        
int monedas = 10;
int pociones = 3;
int puntosDeVida = 25;

//comienzo de la aventura
System.out.println("¡Ha comenzado tu aventura!");
System.out.println("moneda = " + monedas);
System.out.println("pociones = " + pociones);
System.out.println("puntos de vida = " + puntosDeVida);

//durante la aventura
monedas +=15;
pociones +=1;
puntosDeVida -=8;

System.out.println("¡has encontrado 15 monedas!");
System.out.println("tu monedero actualmente tiene " + monedas);
System.out.println("¡has comprado 1 pocion!");
System.out.println("cantidad de pociones = " + pociones);
System.out.println("durante la aventura te han herido y te han gastado 8 puntos de vida");
System.out.println("actualmente tienes = " + puntosDeVida + " puntos de vida");
pociones += 2;
System.out.println("¡has encontrado una pocion!");
System.out.println("cantidad de pociones = " + pociones);

System.out.println("estadisticas finales:");
System.out.println("monedas = " + monedas);
System.out.println("pociones = " + pociones);
System.out.println("puntosDeVida = " + puntosDeVida);
    }
}
