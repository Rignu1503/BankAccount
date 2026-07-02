public class TestBanco {
    public static void main(String[] args) {

        System.out.println(" PASO 1: CREANDO LAS CUENTAS ");
        CuentaAhorro cuentaAna = new CuentaAhorro("AH001", "Ana Perez", 50000, "2024-01-15");
        CuentaCorriente cuentaLuis = new CuentaCorriente("CC001", "Luis Gomez", 20000);
        CuentaEmpresarial cuentaTech = new CuentaEmpresarial("EM001", "Tech Solutions", 200000, "Tech Solutions", "123456789-0");
        CuentaAhorro cuentaMaria = new CuentaAhorro("AH002", "Maria Lopez", 15000, "2024-02-01");

        System.out.println("\n PASO 2: INFORMACIÓN INICIAL ");
        cuentaAna.mostrarInfo();
        cuentaLuis.mostrarInfo();
        cuentaTech.mostrarInfo();
        cuentaMaria.mostrarInfo();

        System.out.println("\n PASO 3: REALIZANDO LAS OPERACIONES ");

        System.out.println("\n-> Operación 1: Ana Perez deposita $10,000");
        cuentaAna.depositar(10000);

        System.out.println("\n-> Operación 2: Luis Gomez retira $25,000 (Genera sobregiro)");
        cuentaLuis.retirar(25000);

        System.out.println("\n-> Operación 3: Tech Solutions retira $10,000");
        cuentaTech.retirar(10000);

        System.out.println("\n-> Operación 4: Maria Lopez intenta retirar $20,000");
        cuentaMaria.retirar(20000);

        System.out.println("\n PASO 4: APLICANDO INTERESES ");
        cuentaAna.aplicarInteres();
        cuentaLuis.aplicarInteres();
        cuentaTech.aplicarInteres();
        cuentaMaria.aplicarInteres();

        System.out.println("\n PASO 5: ESTADO FINAL DE LAS CUENTAS ");
        cuentaAna.mostrarInfo();
        cuentaLuis.mostrarInfo();
        cuentaTech.mostrarInfo();
        cuentaMaria.mostrarInfo();

        System.out.println("\nPASO 6: GENERAR RESUMEN ");
        int totalCuentas = 4;
        double saldoTotal = cuentaAna.getSaldo() + cuentaLuis.getSaldo() + cuentaTech.getSaldo() + cuentaMaria.getSaldo();
        double promedioSaldo = saldoTotal / totalCuentas;


        CuentaBancaria mayor = cuentaAna;
        if (cuentaLuis.getSaldo() > mayor.getSaldo()) mayor = cuentaLuis;
        if (cuentaTech.getSaldo() > mayor.getSaldo()) mayor = cuentaTech;
        if (cuentaMaria.getSaldo() > mayor.getSaldo()) mayor = cuentaMaria;

        System.out.println("Total de cuentas: " + totalCuentas);
        System.out.println(String.format("Saldo total de todas las cuentas: $%.2f", saldoTotal));
        System.out.println(String.format("Promedio de saldo: $%.2f", promedioSaldo));
        System.out.println("\nCuenta con el mayor saldo:");
        System.out.println("Número de Cuenta: " + mayor.getNumeroCuenta());
        System.out.println("Titular: " + mayor.getTitular());
        System.out.println(String.format("Saldo: $%.2f", mayor.getSaldo()));
    }
}