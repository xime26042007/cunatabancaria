public class CuentaBancaria {
    String titular;
    String numeroCuenta;
    double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void mostrarDatos() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
    }

    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Depósito de $" + monto + " realizado. Nuevo saldo: $" + saldo);
    }

    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro de $" + monto + " realizado. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }

    public void transferir(CuentaBancaria destino, double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            destino.saldo += monto;
            System.out.println("Transferencia de $" + monto + " realizada a " + destino.titular);
        } else {
            System.out.println("Fondos insuficientes para transferir.");
        }
    }

    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria("Juan Perez", "123456789", 1500.75);
        CuentaBancaria cuenta2 = new CuentaBancaria("Maria Lopez", "987654321", 2500.00);

        // Mostrar información
        cuenta1.mostrarDatos();
        System.out.println();
        cuenta2.mostrarDatos();

        System.out.println("\n--- Operaciones ---");
        cuenta1.depositar(200);
        cuenta1.retirar(100);
        cuenta1.transferir(cuenta2, 300);

        System.out.println("\n--- Datos finales ---");
        cuenta1.mostrarDatos();
        System.out.println();
        cuenta2.mostrarDatos();
    }
}
