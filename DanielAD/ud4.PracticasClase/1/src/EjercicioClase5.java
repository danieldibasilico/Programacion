import java.util.Arrays;

public class EjercicioClase5 {
    public static void main(String[] args) {
        /*
         * Requisitos:  Escribe una función ocultarTelefono(String telefono) que oculte todos los
         * caracteres de un número de teléfono excepto sus tres últimos caracteres.
         * La función devolverá una cadena formada por tantos asteriscos como caracteres
         * se oculten, seguidos de los tres últimos caracteres del teléfono.
         * Condiciones:
         * Si el teléfono tiene más de tres caracteres, se ocultarán todos menos los
         * tres últimos.
         * Si tiene tres caracteres o menos, se devolverá tal como está.
         * Ejemplos
         * Teléfono Resultado
         * 612345678 ******678
         * 987654321 ******321
         * 123 123
         * 45 45 */

        System.out.println(OcultarTelefono("612345678"));
    }
    public static String OcultarTelefono(String telefono){
        char[] telefonoEnNumeros = telefono.toCharArray();
        for(int i =0; i<telefonoEnNumeros.length -3;i++){
            telefonoEnNumeros[i] = '*';
        }
        String resultado = String.valueOf(telefonoEnNumeros);
        resultado = Arrays.toString(telefonoEnNumeros);
        return resultado;
        }
       

    }
