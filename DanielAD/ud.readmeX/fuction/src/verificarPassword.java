import java.util.Scanner;

public class verificarPassword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escribe una password");
        String pass;
        pass = sc.nextLine();
        comprobarFortaleza(pass);

    }

    public static String comprobarFortaleza(String pass) {
        int cumple = 0;
        if (comprobarLongitud(pass)) {
            cumple++;
        }
        if (comprobarSimbolo(pass)) {
            cumple++;
        }
        if (comprobarNumero(pass)) {
            cumple++;
        }
        if (comprobarMayusculas(pass)) {
            cumple++;
        }

        if (cumple <= 2) {
            System.out.println("contraseña debil");
        }
        if (cumple == 3) {
            System.out.println("contraseña media");
        }
        if (cumple == 4) {
            System.out.println("contraseña fuerte");
        }
        return pass;

    }

    public static boolean comprobarLongitud(String pass) {
        return pass.length() >= 8;

    }

    public static boolean comprobarMayusculas(String pass) {
        boolean mayusculaOk = false;
        boolean minusculaOk = false;
        for (int i = 0; i < pass.length(); i++) {
            char letra = pass.charAt(i);

            if (Character.isUpperCase(letra)) {
                mayusculaOk = true;
            }
        }
        for (int i = 0; i < pass.length(); i++) {
            char letra = pass.charAt(i);

            if (Character.isLowerCase(letra)) {
                minusculaOk = true;
            }
        }
        return mayusculaOk && minusculaOk;

    }

    public static boolean comprobarNumero(String pass) {
        for (int i = 0; i < pass.length(); i++) {
            if (pass.charAt(i) >= '0' && pass.charAt(i) <= '9') {
                return true;
            }
        }
        return false;

    }

    public static boolean comprobarSimbolo(String pass) {
        for (int i = 0; i < pass.length(); i++) {
            if (pass.charAt(i) == '!' || pass.charAt(i) == '@' || pass.charAt(i) == '#' ||
                    pass.charAt(i) == '$' || pass.charAt(i) == '%' || pass.charAt(i) == '^') {
                return true;
            }
        }
        return false;

    }

}
/*
 * 
 * Dada una cadena de texto que representa una contraseña, devuelve "weak"
 * (débil), "medium" (media) o "strong" (fuerte) según la fortaleza de la
 * contraseña.
 * Una contraseña se evalúa siguiendo estas reglas:
 * - Tiene al menos 8 caracteres.
 * - Contiene letras mayúsculas y minúsculas.
 * - Contiene al menos un número.
 * - Contiene al menos un carácter especial de este conjunto: !, @, #, $, %, ^,
 * & o *.
 * El resultado se determina de la siguiente manera:
 * - Devuelve "weak" (débil) si la contraseña cumple menos de 2 reglas.
 * - Devuelve "medium" (media) si la contraseña cumple 2 o 3 reglas.
 * - Devuelve "strong" (fuerte) si la contraseña cumple las 4 reglas.
 */