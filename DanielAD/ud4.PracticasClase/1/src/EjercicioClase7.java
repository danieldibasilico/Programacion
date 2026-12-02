public class EjercicioClase7 {
    public static void main(String[] args) {
        double[] temperaturas = { 22.5, 26.0, 24.5, 28.3, 30.1, 19.8, 25.5 };
        double media = 0;
        double mayorTemp = 0;
        double menorTemp = 50;
        int dias =0;
        for (int i = 0; i < temperaturas.length; i++) {
            media = (temperaturas[i] + media);
        }
        media = media / 7;
        System.out.println("la temperatura media de esta semana fue: " + media);
        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] > mayorTemp) {
                mayorTemp = temperaturas[i];
            }
        }
        System.out.println("temperatura mas alta: " + mayorTemp);
        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] < menorTemp ) {
                menorTemp = temperaturas[i];
            }
        }
        System.out.println("temperatura mas baja: " + menorTemp);

         for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] >= media ) {
                dias++;
            }
        }
        System.out.println("dias mayor a 25 grados " + dias);
    }
}
/*
 * Objetivo: recorrer arrays numéricos y calcular valores estadísticos
 * sencillos.
 * Enunciado
 * Se han registrado las temperaturas máximas de siete días consecutivos.
 * Utiliza el siguiente array:
 * double[] temperaturas = {
 * 22.5, 26.0, 24.5, 28.3, 30.1, 19.8, 25.5};
 * Desarrolla un programa que muestre:
 * La temperatura media.
 * La temperatura máxima.
 * La temperatura mínima.
 * El número de días en los que se superaron los 25 grados.
 * No se permite ordenar el array ni utilizar métodos que calculen directamente
 * estos resultados.
 */