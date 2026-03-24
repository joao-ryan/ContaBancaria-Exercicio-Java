package model;

public class Conta {
    private int numero;
    private double saldo;
    private double limite;
    private String nome;

    public Conta(int numero, String nome, double saldo, double limite) {
        this.numero = numero;
        this.nome = nome;
        this.saldo = saldo;
        this.limite = limite;
    }

    public boolean saca(double valor) {
        if (valor <= 0) return false;

        if (saldo + limite >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void deposita(double valor) {
        if (valor > 0) saldo += valor;
    }

    public boolean transfere(Conta destino, double valor) {
        if (this.saca(valor)) {
            destino.deposita(valor);
            return true;
        }
        return false;
    }

    public double getSaldo() {
        return saldo;
    }
}