
public class CuentaBancaria {

    String titular;
    String numeroCuenta;
    Double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void mostrarInfo() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo actual: $" + saldo);
        System.out.println();
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito de $" + monto + " realizado correctamente.");
        } else {
            System.out.println("El monto a depositar debe ser positivo.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro de $" + monto + " realizado correctamente.");
        } else if (monto > saldo) {
            System.out.println("Fondos insuficientes.");
        } else {
            System.out.println("El monto a retirar debe ser positivo.");
        }
    }

    public void transferir(CuentaBancaria destino, double monto) {
        if (monto > 0 && monto <= saldo) {
            this.saldo -= monto;
            destino.saldo += monto;
            System.out.println("Transferencia de $" + monto + " a la cuenta de " + destino.titular + " realizada correctamente.");
        } else if (monto > saldo) {
            System.out.println("Fondos insuficientes para transferir.");
        } else {
            System.out.println("El monto a transferir debe ser positivo.");
        }
    }

    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria("Juan Perez", "123456789", 1500.00);
        CuentaBancaria cuenta2 = new CuentaBancaria("Maria Lopez", "987654321", 2000.00);

        cuenta1.mostrarInfo();
        cuenta2.mostrarInfo();

        cuenta1.depositar(500);
        cuenta1.retirar(200);
        cuenta1.transferir(cuenta2, 300);

        cuenta1.mostrarInfo();
        cuenta2.mostrarInfo();
    }
}
