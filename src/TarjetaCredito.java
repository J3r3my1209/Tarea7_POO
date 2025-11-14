public class TarjetaCredito {
    private String numero;
    private double limite;
    private double saldoActual;

    public TarjetaCredito(String numero, double limite) {
        this.numero = numero;
        this.limite = limite;
        this.saldoActual = 0;
    }

    public boolean comprar(double monto) {
        if (saldoActual + monto <= limite) {
            saldoActual += monto;
            return true;
        }
        return false;
    }

    public void pagar(double monto) {
        saldoActual -= monto;
        if (saldoActual < 0) {
            saldoActual = 0;
        }
    }
}
