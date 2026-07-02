public class CuentaAhorro extends CuentaBancaria {
    private String fechaApertura;

    public CuentaAhorro(String numeroCuenta, String titular, double saldoInicial, String fechaApertura) {
        // Pasa 2.5 como tasa de interés fija a la superclase
        super(numeroCuenta, titular, saldoInicial, 2.5);

        if (saldoInicial < 10000) {
            System.out.println("ERROR: El saldo mínimo para abrir una Cuenta de Ahorro es $10,000.");
        }
        this.fechaApertura = fechaApertura;
    }

    @Override
    public void retirar(double monto) {
        if (monto > getSaldo()) {
            System.out.println("Error: Saldo insuficiente en Cuenta de Ahorro " + getNumeroCuenta());
        } else {
            setSaldo(getSaldo() - monto);
            System.out.println(String.format("Retiro exitoso de $%.2f. Nuevo saldo: $%.2f", monto, getSaldo()));
        }
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Fecha de Apertura: " + fechaApertura);

    }
}
