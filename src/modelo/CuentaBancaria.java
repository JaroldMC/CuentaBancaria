package modelo;

import java.util.ArrayList;

public class CuentaBancaria {
    private String nombreCliente;
    private String numeroCuenta;
    private double saldo;
    private ArrayList<String> historial;

    public CuentaBancaria(String nombreCliente, String numeroCuenta, double saldoInicial) {
        this.nombreCliente = nombreCliente;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
        this.historial = new ArrayList<>();

        historial.add("Cuenta creada con saldo: " + saldoInicial);
    }

    public void depositar(double monto){
        if (monto > 0) {
            saldo += monto;
            historial.add("Depósito: +" + monto);
            System.out.println("Depósito realizado.");
        } else {
            System.out.println("Monto inválido.");
        }
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Monto inválido.");
        } else if (monto > saldo) {
            System.out.println("Saldo insuficiente.");
        } else {
            saldo -= monto;
            historial.add("Retiro: -" + monto);
            System.out.println("Retiro realizado.");
        }
    }

    public void transferir(CuentaBancaria destino, double monto) {
        if (monto <= 0 || monto > saldo) {
            System.out.println("Transferencia inválida.");
        } else {
            saldo -= monto;
            destino.saldo += monto;

            historial.add("Transferencia enviada: -" + monto + " a " + destino.numeroCuenta);
            destino.historial.add("Transferencia recibida: +" + monto + " de " + this.numeroCuenta);

            System.out.println("Transferencia realizada.");
        }
    }

    public void mostrarHistorial() {
        System.out.println("Historial de la cuenta " + numeroCuenta);
        for (String mov : historial) {
            System.out.println(mov);
        }
    }

    public double consultarSaldo(){
        return saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }
}