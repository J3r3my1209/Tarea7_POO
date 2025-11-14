public class BalconServicios extends Empleado {

    public BalconServicios(String nombre, String cedula, String direccion, String telefono,
                           String usuario, String clave) {
        super(nombre, cedula, direccion, telefono, usuario, clave, "BalconServicios");
    }

    public Cliente registrarNuevoCliente() {
        return new Cliente("Nuevo Cliente", "000000", "Dirección X", "099999999");
    }

    public void actualizarDatosCliente(Cliente cliente) {
        cliente.actualizarDatos("Nueva dirección balcón", "098888888");
        System.out.println("Datos actualizados desde balcón.");
    }
}
