public class SaldoDeUnaCuenta {
    public static void main(String[] args) {
        double saldo = 1000;
        System.out.println("saldo actual " + saldo );
        saldo += 250;
        System.out.println("saldo actual " + saldo );
        saldo -= 100;
        System.out.println("saldo actual " + saldo );
        saldo -= 75.5;
        System.out.println("saldo actual " + saldo );
        saldo += 300;
        System.out.println("saldo actual " + saldo );
        saldo -= 125.25;
        System.out.println("saldo actual " + saldo );

        boolean tieneDinero; 

        tieneDinero = saldo >= 1;
        System.out.println("tiene dinero la cuenta? " + tieneDinero);



    }
}
