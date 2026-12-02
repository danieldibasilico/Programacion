import java.util.Scanner;

public class PruebasDeClase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String binario = "";

        System.out.println("dime un numero binario");
        binario = sc.nextLine();
        boolean correcto = esBinario(binario);
        if (correcto== true) {
            convierteBinario(binario);
        }

    }

    public static boolean esBinario(String binario) {
        int validacion = binario.length();
        if (validacion <= 8) {
            System.out.println("numero valido");
            return true;
        }
        System.out.println("numero invalido");
        return false;
    }

    public static int convierteBinario(String binario) {
        for (int i = 0; i < binario.length(); i++) {
          char digito = binario.charAt(i);
            
        }

        return 0;
    }

}
