public class CuentaCorriente extends CuentaBancaria {
    private double limiteSobregiro;
    private double porcentajeComisionSobregiro;


    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial, double limiteSobregiro, double porcentajeComisionSobregiro) {
        super(numeroCuenta, titular, saldoInicial, 0.0);
        this.limiteSobregiro = limiteSobregiro;
        this.porcentajeComisionSobregiro = porcentajeComisionSobregiro;
    }


    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial) {
        this(numeroCuenta, titular, saldoInicial, 50000.0, 5.0);
    }

    @Override
    public void retirar(double monto) {
        if (monto > (getSaldo() + limiteSobregiro)) {
            System.out.println("Error: El monto excede el límite de sobregiro permitido.");
        } else {
            double nuevoSaldo = getSaldo() - monto;
            double comision = 0;

            if (nuevoSaldo < 0) {
                double montoSobregirado = Math.abs(nuevoSaldo);
                comision = montoSobregirado * (porcentajeComisionSobregiro / 100);
                nuevoSaldo -= comision;
            }

            setSaldo(nuevoSaldo);
            System.out.println("Retiro exitoso.");
            if (comision > 0) {
                System.out.println(String.format("Comisión por sobregiro: $%.2f", comision));
            }
            System.out.println(String.format("Nuevo saldo: $%.2f", getSaldo()));
        }
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println(String.format("Límite de Sobregiro: $%.2f", limiteSobregiro));

    }
}
