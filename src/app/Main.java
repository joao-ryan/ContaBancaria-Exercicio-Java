package app;

import model.Conta;

public class Main {
    public static void main(String[] args) {

        Conta conta1 = new Conta(1, "João", 1000.0, 500.0);
        Conta conta2 = new Conta(2, "Maria", 500.0, 300.0);

        conta1.saca(200);
        conta2.deposita(100);
        conta1.transfere(conta2, 300);

        System.out.println("Saldo conta1: " + conta1.getSaldo());
        System.out.println("Saldo conta2: " + conta2.getSaldo());
    }
}