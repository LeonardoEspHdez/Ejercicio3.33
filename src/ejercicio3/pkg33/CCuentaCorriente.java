package ejercicio3.pkg33;

/**
 *
 * @author Leonardo
 */
public class CCuentaCorriente extends CCuenta {

    private final double abono;

    public CCuentaCorriente(String nombre, String cuenta, double saldo, double abono) {
        super(nombre, cuenta, saldo);
        this.abono = abono;
    }

    public double getAbono() {
        return abono;
    }

    //Metodo para depositar dinero
    @Override
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            super.depositar(cantidad);
            if (cantidad > 10000) {
                double bono = cantidad * abono / 100;
                super.depositar(bono);
                System.out.println("Abono especial aplicado: $" + bono);
            }
        } else {
            System.out.println(" La cantidad a depositar debe ser mayor que 0.");
        }
    }

    @Override
    public String toString() {
        return String.format(
                "%s%n%s%n%s: %.2f%%",
                "=== Cuenta Corriente ===",
                super.toString(),
                "Abono por depositos mayores a 10000", abono
        );
    }

}
