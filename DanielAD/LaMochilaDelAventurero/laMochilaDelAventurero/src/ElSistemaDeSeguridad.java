public class ElSistemaDeSeguridad {
    public static void main(String[] args) throws Exception {
        //datos
        boolean puertaCerrada = true;
        boolean alarmaActivada = true;
        boolean codigoCorrecto = false;
        boolean sistemaSeguro;   

       //prueba 1 
       sistemaSeguro = puertaCerrada && alarmaActivada && codigoCorrecto;
       System.out.println("sistema seguro = " + sistemaSeguro);
       //prueba 2
       codigoCorrecto = true;
       sistemaSeguro = puertaCerrada && alarmaActivada && codigoCorrecto;
       System.out.println("sistema seguro = " + sistemaSeguro);
    }
}
