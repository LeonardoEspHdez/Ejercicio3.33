package ejercicio3.pkg33;

/**
 *
 * @author Leonardo
 */
public class CCuentaAhorro extends CCuenta {

    private double cuotaMantenimiento;

    public CCuentaAhorro(String nombre, String cuenta, double saldo, double cuotaMantenimiento) {
        super(nombre, cuenta, saldo);
        this.cuotaMantenimiento = cuotaMantenimiento;
        cuotaInicial();
    }

    //Metodo para aplicar la cuota de mantenimiento inicial
    private void cuotaInicial() {
        double descuento = consultarSaldo() * (cuotaMantenimiento / 100);
        retirar(descuento);
        System.out.println("Se aplico cuota de mantenimiento inicial: " + descuento);
    }

    @Override
    public String toString() {
        return String.format(
                "%s%n%s%nCuota de mantenimiento: %.2f%%",
                "=== Cuenta de Ahorro ===",
                super.toString(),
                cuotaMantenimiento
        );
    }
}
