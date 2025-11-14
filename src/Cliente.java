import java.util.ArrayList;

public class Cliente extends Persona {

    private ArrayList<Cuenta> cuentas;
    private ArrayList<TarjetaCredito> tarjetasCredito;

    public Cliente(String nombre, String cedula, String direccion, String telefono) {
        super(nombre, cedula, direccion, telefono);
        this.cuentas = new ArrayList<>();
        this.tarjetasCredito = new ArrayList<>();
    }

    public ArrayList<Cuenta> getCuentas() {
        return cuentas;
    }

    public boolean ingresarAlSistema() {
        return true;
    }

    public void registrarCuenta(String tipo) {
        Cuenta nueva = new Cuenta(tipo);
        cuentas.add(nueva);
        System.out.println("Cuenta creada correctamente.");
    }

    public void solicitarPrestamo(double monto) {
        System.out.println(nombre + " solicitó un préstamo de $" + monto);
    }

    public void agregarTarjetaCredito(TarjetaCredito tarjeta) {
        tarjetasCredito.add(tarjeta);
    }

    public void verResumenFinanciero() {
        System.out.println("\n==== RESUMEN FINANCIERO DE " + nombre + " ====");
        for (Cuenta c : cuentas) {
            System.out.println("Cuenta " + c.getNumeroCuenta() +
                    " | Tipo: " + c.getTipo() +
                    " | Saldo: $" + c.getSaldo());
        }
    }

    @Override
    public void mostrarRol() {
        System.out.println("Soy Cliente del banco.");
    }
}
