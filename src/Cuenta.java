public class Cuenta {

    private static int contador = 1;
    private String numeroCuenta;
    private String tipo;
    private double saldo;

    public Cuenta(String tipo) {
        this.numeroCuenta = "CTA" + contador++;
        this.tipo = tipo;
        this.saldo = 0.0;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTipo() {
        return tipo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        saldo += monto;
    }

    public boolean retirar(double monto) {
        if (monto > saldo) {
            System.out.println("Saldo insuficiente.");
            return false;
        }
        saldo -= monto;
        return true;
    }

    public double consultarSaldo() {
        return saldo;
    }
}
