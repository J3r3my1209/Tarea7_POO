public class Cajero extends Empleado {

    public Cajero(String nombre, String cedula, String direccion, String telefono,
                  String usuario, String clave) {
        super(nombre, cedula, direccion, telefono, usuario, clave, "Cajero");
    }

    public void procesarRetiro(Cliente cliente, double monto) {
        try {
            cliente.getCuentas().get(0).retirar(monto);
        } catch (Exception e) {
            System.out.println("Error: El cliente no tiene cuentas.");
        }
    }

    public void consultarSaldo(Cliente cliente) {
        try {
            System.out.println("Saldo actual: $" + cliente.getCuentas().get(0).consultarSaldo());
        } catch (Exception e) {
            System.out.println("No hay cuentas registradas.");
        }
    }

    public void procesarDeposito(Cliente cliente, double monto) {
        try {
            cliente.getCuentas().get(0).depositar(monto);
            System.out.println("Depósito realizado correctamente.");
        } catch (Exception e) {
            System.out.println("El cliente no tiene cuentas.");
        }
    }
}
