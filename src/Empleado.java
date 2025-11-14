public class Empleado extends Persona {

    protected String usuario;
    protected String clave;
    protected String tipoEmpleado;

    public Empleado(String nombre, String cedula, String direccion, String telefono,
                    String usuario, String clave, String tipoEmpleado) {

        super(nombre, cedula, direccion, telefono);
        this.usuario = usuario;
        this.clave = clave;
        this.tipoEmpleado = tipoEmpleado;
    }

    public boolean autenticarEmpleado(String usuario, String clave) {
        return this.usuario.equals(usuario) && this.clave.equals(clave);
    }

    public void crearCuentaParaCliente(Cliente cliente, String tipo) {
        cliente.registrarCuenta(tipo);
    }

    public void modificarDatosCliente(Cliente cliente) {
        cliente.actualizarDatos("Nueva dirección", "Nuevo teléfono");
        System.out.println("Datos actualizados para " + cliente.nombre);
    }

    public void registrarPrestamo(Cliente c, double monto) {
        c.solicitarPrestamo(monto);
    }

    public void cerrarCuenta(Cliente cliente, Cuenta cuenta) {
        System.out.println("Cuenta cerrada para " + cliente.nombre);
    }

    @Override
    public void mostrarRol() {
        System.out.println("Empleado de tipo: " + tipoEmpleado);
    }
}
