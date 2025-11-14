public class JefeAgencia extends Empleado {

    public JefeAgencia(String nombre, String cedula, String direccion, String telefono,
                       String usuario, String clave) {
        super(nombre, cedula, direccion, telefono, usuario, clave, "JefeAgencia");
    }

    public boolean aprobarPrestamo(Cliente cliente, double monto) {
        return monto <= 5000;
    }

    public void generarReporteOperaciones() {
        System.out.println("Reporte de operaciones generado correctamente.");
    }

    public void evaluarEmpleado(Empleado emp) {
        System.out.println("Empleado evaluado: " + emp.nombre);
    }
}
