package ejercicio3.pkg33;

/**
 *
 * @author Leonardo
 */
public class CCuenta {

    private String nombre;
    private String cuenta;
    private double saldo;

    public CCuenta(String nombre, String cuenta, double saldo) {
        this.nombre = nombre;
        this.cuenta = cuenta;
        this.saldo = saldo;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the cuenta
     */
    public String getCuenta() {
        return cuenta;
    }

    /**
     * @param cuenta the cuenta to set
     */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * @return the saldo
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * @param saldo the saldo to set
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // Consultar saldo
    public double consultarSaldo() {
        return saldo;
    }

    // Depositar con validación
    public void depositar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("ERROR: La cantidad a depositar debe ser mayor que 0.");
            return;
        }
        saldo = saldo + cantidad;
        System.out.println("Deposito exitoso. Nuevo saldo: " + saldo);
    }

    // Retirar con validación
    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("ERROR: La cantidad a retirar debe ser mayor que 0.");
            return;
        }
        if (cantidad > saldo) {
            System.out.println("ERROR: No puedes retirar mas de lo que hay en la cuenta.");
            return;
        }
        saldo = saldo - cantidad;
        System.out.println("Retiro exitoso. Nuevo saldo: " + saldo);
    }

    // Imprimir datos de la cuenta
    @Override
    public String toString() {
        return String.format(
                "%s: %s%n%s: %s%n%s: %.2f",
                "Nombre del propietario", nombre,
                "Numero de cuenta", cuenta,
                "Saldo", saldo);
    }
}
