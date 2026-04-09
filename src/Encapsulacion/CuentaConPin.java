package Encapsulacion;


public class CuentaConPin {

    private String titular;
    private double saldo;
    private int pin;

    public CuentaConPin(String titular, double saldoInicial, int pin) {
        this.titular = titular;
        setSaldo(saldoInicial);
        this.pin = pin;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
            System.out.println("El saldo inicial no puede ser negativo. Se ha establecido en 0.");
        }
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso de: Q" + monto + ". Nuevo saldo: Q" + saldo);
        } else {
            System.out.println("El monto a depositar debe ser mayor a 0.");
        }
    }

    public void retirar(double monto, int pinIngresado) {
        if (pinIngresado == this.pin) {
            if (monto > 0) {
                if (saldo >= monto) {
                    saldo -= monto;
                    System.out.println("Retiro exitoso de: Q" + monto + ". Nuevo saldo: Q" + saldo);
                } else {
                    System.out.println("Fondos insuficientes para retirar Q" + monto + ". Saldo actual: Q" + saldo);
                }
            } else {
                System.out.println("El monto a retirar debe ser mayor a 0.");
            }
        } else {
            System.out.println("Error: PIN incorrecto. Transacción denegada.");
        }
    }

    public void mostrarSaldo() {
        System.out.println("Titular: " + titular + " | Saldo actual: Q" + saldo);
    }
}