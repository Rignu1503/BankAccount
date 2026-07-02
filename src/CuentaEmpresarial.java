public class CuentaEmpresarial extends CuentaBancaria {
    private String nombreEmpresa;
    private String RUT;
    private double comisionRetiro;

    public CuentaEmpresarial(String numeroCuenta, String titular, double saldoInicial, String nombreEmpresa, String RUT) {
        super(numeroCuenta, titular, saldoInicial, 1.5);

        if (saldoInicial < 100000) {
            System.out.println("ERROR: El saldo mínimo para abrir una Cuenta Empresarial es $100,000.");
        }

        this.nombreEmpresa = nombreEmpresa;
        this.RUT = RUT;
        this.comisionRetiro = 2000.0;
    }

    @Override
    public void retirar(double monto) {
        double totalRequerido = monto + comisionRetiro;
        if (totalRequerido > getSaldo()) {
            System.out.println("Error: Saldo insuficiente para cubrir el retiro y la comisión.");
        } else {
            setSaldo(getSaldo() - totalRequerido);
            System.out.println("Retiro exitoso.");
            System.out.println(String.format("Comisión por retiro: $%.2f", comisionRetiro));
            System.out.println(String.format("Nuevo saldo: $%.2f", getSaldo()));
        }
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Empresa: " + nombreEmpresa);
        System.out.println("RUT: " + RUT);

    }
}
