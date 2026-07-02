public abstract class CuentaBancaria {
    private String numeroCuenta;
    private String titular;
    private double saldo;
    private double tasaInteres;

    // Constructor
    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial, double tasaInteres) {
        if (saldoInicial < 0) {
            System.out.println("Error: El saldo inicial no puede ser negativo.");
            this.saldo = 0;
        } else {
            this.saldo = saldoInicial;
        }

        if (tasaInteres < 0) {
            System.out.println("Error: La tasa de interés no puede ser negativa.");
            this.tasaInteres = 0;
        } else {
            this.tasaInteres = tasaInteres;
        }

        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
    }

    // Getters
    public String getNumeroCuenta() { return numeroCuenta; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
    public double getTasaInteres() { return tasaInteres; }


    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }


    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println(String.format("Depósito exitoso de $%.2f. Nuevo saldo: $%.2f", monto, this.saldo));
        } else {
            System.out.println("Error: El monto a depositar debe ser positivo.");
        }
    }

    public abstract void retirar(double monto);

    public void aplicarInteres() {
        double interesGenerado = this.saldo * (this.tasaInteres / 100);
        this.saldo += interesGenerado;
        System.out.println(String.format("Interés aplicado a la cuenta %s: $%.2f", this.numeroCuenta, interesGenerado));
    }

    public void mostrarInfo() {

        System.out.println("Número de Cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println(String.format("Saldo Actual: $%.2f", saldo));
        System.out.println("Tasa de Interés Anual: " + tasaInteres + "%");
    }
}