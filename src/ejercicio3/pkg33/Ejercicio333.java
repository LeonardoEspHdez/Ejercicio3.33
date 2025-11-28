package ejercicio3.pkg33;

/**
 *
 * @author Leonardo
 */
public class Ejercicio333 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CCuentaAhorro ahorro = new CCuentaAhorro("Leo", "111-222", 5000, 5);
        ahorro.depositar(2000);
        ahorro.retirar(1000);
        System.out.println(ahorro.toString());

        System.out.println("---------------------");

        // Cuenta corriente
        CCuentaCorriente corriente = new CCuentaCorriente("Leo", "333-444", 15000, 3);
        corriente.depositar(15000); // genera abono extra
        corriente.retirar(5000);
        System.out.println(corriente.toString());
    }
    
}
