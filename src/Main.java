import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Cliente> clientes = new ArrayList<>();
    static ArrayList<Empleado> empleados = new ArrayList<>();

    public static void main(String[] args) {

        // Empleados de ejemplo
        empleados.add(new Cajero("Juan Pérez", "111", "Quito", "099111111", "cajero1", "1234"));
        empleados.add(new BalconServicios("María López", "222", "Quito", "099222222", "balcon1", "abcd"));
        empleados.add(new JefeAgencia("Carlos Torres", "333", "Quito", "099333333", "jefe1", "9999"));

        int opcion = 0;

        do {
            System.out.println("\n===== SISTEMA BANCARIO =====");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Ingresar como Cliente");
            System.out.println("3. Ingresar como Empleado");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Debe ingresar un número.");
                continue;
            }

            switch (opcion) {
                case 1 -> registrarCliente();
                case 2 -> ingresarComoCliente();
                case 3 -> ingresarComoEmpleado();
                case 4 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }

        } while (opcion != 4);
    }


    // 1. REGISTRO DE CLIENTE

    static void registrarCliente() {
        System.out.println("\n=== REGISTRO DE CLIENTE ===");

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Cédula: ");
        String cedula = sc.nextLine();

        System.out.print("Dirección: ");
        String direccion = sc.nextLine();

        System.out.print("Teléfono: ");
        String telefono = sc.nextLine();

        Cliente c = new Cliente(nombre, cedula, direccion, telefono);
        clientes.add(c);

        System.out.println("Cliente registrado correctamente.");
    }


    // 2. INGRESAR COMO CLIENTE

    static void ingresarComoCliente() {
        System.out.print("\nIngrese su cédula: ");
        String cedula = sc.nextLine();

        Cliente cliente = buscarCliente(cedula);

        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        int opcion;

        do {
            System.out.println("\n=== MENU CLIENTE ===");
            System.out.println("1. Registrar cuenta");
            System.out.println("2. Ver resumen financiero");
            System.out.println("3. Solicitar préstamo");
            System.out.println("4. Salir");
            System.out.print("Opción: ");

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> {
                    System.out.print("Tipo de cuenta (Ahorros / Corriente): ");
                    String tipo = sc.nextLine();
                    cliente.registrarCuenta(tipo);
                }
                case 2 -> cliente.verResumenFinanciero();
                case 3 -> {
                    System.out.print("Monto del préstamo: ");
                    double monto = Double.parseDouble(sc.nextLine());
                    cliente.solicitarPrestamo(monto);
                }
                case 4 -> System.out.println("Regresando...");
            }

        } while (opcion != 4);
    }


    // 3. INGRESAR COMO EMPLEADO

    static void ingresarComoEmpleado() {
        System.out.print("\nUsuario: ");
        String usuario = sc.nextLine();
        System.out.print("Clave: ");
        String clave = sc.nextLine();

        Empleado emp = autenticar(usuario, clave);

        if (emp == null) {
            System.out.println("Credenciales inválidas.");
            return;
        }

        System.out.println("Bienvenido, " + emp.nombre + " - Rol: " + emp.tipoEmpleado);

        switch (emp.tipoEmpleado) {
            case "Cajero" -> menuCajero((Cajero) emp);
            case "BalconServicios" -> menuBalcon((BalconServicios) emp);
            case "JefeAgencia" -> menuJefe((JefeAgencia) emp);
        }
    }


    // MENÚ CAJERO

    static void menuCajero(Cajero cajero) {
        int op;
        do {
            System.out.println("\n=== MENU CAJERO ===");
            System.out.println("1. Depósito");
            System.out.println("2. Retiro");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> {
                    Cliente c = pedirCliente();
                    if (c != null) {
                        System.out.print("Monto: ");
                        double monto = Double.parseDouble(sc.nextLine());
                        cajero.procesarDeposito(c, monto);
                    }
                }
                case 2 -> {
                    Cliente c = pedirCliente();
                    if (c != null) {
                        System.out.print("Monto: ");
                        double monto = Double.parseDouble(sc.nextLine());
                        cajero.procesarRetiro(c, monto);
                    }
                }
                case 3 -> {
                    Cliente c = pedirCliente();
                    if (c != null) cajero.consultarSaldo(c);
                }
                case 4 -> System.out.println("Regresando...");
            }

        } while (op != 4);
    }


    // MENÚ BALCÓN

    static void menuBalcon(BalconServicios b) {
        int op;
        do {
            System.out.println("\n=== MENU BALCÓN ===");
            System.out.println("1. Registrar nuevo cliente");
            System.out.println("2. Actualizar datos cliente");
            System.out.println("3. Salir");
            System.out.print("Opción: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> {
                    Cliente nuevo = b.registrarNuevoCliente();
                    clientes.add(nuevo);
                    System.out.println("Cliente registrado exitosamente.");
                }
                case 2 -> {
                    Cliente c = pedirCliente();
                    if (c != null) b.actualizarDatosCliente(c);
                }
                case 3 -> System.out.println("Regresando...");
            }
        } while (op != 3);
    }


    // MENÚ JEFE DE AGENCIA

    static void menuJefe(JefeAgencia j) {
        int op;
        do {
            System.out.println("\n=== MENU JEFE DE AGENCIA ===");
            System.out.println("1. Aprobar préstamo");
            System.out.println("2. Generar reporte");
            System.out.println("3. Evaluar empleado");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> {
                    Cliente c = pedirCliente();
                    if (c != null) {
                        System.out.print("Monto: ");
                        double monto = Double.parseDouble(sc.nextLine());
                        boolean r = j.aprobarPrestamo(c, monto);
                        System.out.println(r ? "Préstamo aprobado" : "Préstamo rechazado");
                    }
                }
                case 2 -> j.generarReporteOperaciones();
                case 3 -> {
                    Empleado e = pedirEmpleado();
                    if (e != null) j.evaluarEmpleado(e);
                }
                case 4 -> System.out.println("Regresando...");
            }
        } while (op != 4);
    }


    // MÉTODOS AUXILIARES

    static Cliente pedirCliente() {
        System.out.print("Cédula del cliente: ");
        String cedula = sc.nextLine();
        return buscarCliente(cedula);
    }

    static Cliente buscarCliente(String cedula) {
        for (Cliente c : clientes) {
            if (c.cedula.equals(cedula)) return c;
        }
        return null;
    }

    static Empleado pedirEmpleado() {
        System.out.print("Usuario del empleado: ");
        String user = sc.nextLine();

        for (Empleado e : empleados) {
            if (e.usuario.equals(user)) return e;
        }
        return null;
    }

    static Empleado autenticar(String usuario, String clave) {
        for (Empleado e : empleados) {
            if (e.autenticarEmpleado(usuario, clave)) return e;
        }
        return null;
    }
}
