public class UnaCalculadoraSencilla {
public static void main(String[] args) {
            double numero1 = 25.5;
            double numero2 = 4.0;

            Double suma = numero1 + numero2;
            double resta = numero1 - numero2;
            double multiplicacion = numero1*numero2;
            double division = numero1/numero2;
            double restoDivision = numero1%numero2;

            System.out.println("el resultado de tu suma  es: " + suma);
            System.out.println("el resultado de tu resta  es: " + resta);
            System.out.println("el resultado de tu multiplicacion  es: " + multiplicacion);
            System.out.println("el resultado de tu division  es: " + division);
            System.out.println("el resultado de tu resto de la division  es: " + restoDivision);


    }
}