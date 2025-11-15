package br.edu.fatecpg.desafio.model;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(String titular, int conta, int agencia, double saldo, double taxaRendimento) {
        super(titular, conta, agencia, saldo, taxaRendimento);
    }

    @Override
    public boolean sacar(double valor) {
        System.out.println("Saques diretos não são permitidos na Conta Poupança.");
        return false;
    }
    
    @Override
    public void cobrarTaxa() {
        double rendimento = getSaldo() * (getLimiteDispo() / 100.0);
        depositar(rendimento);
        System.out.println("Rendimento de R$" + String.format("%.2f", rendimento) + " aplicado à Conta Poupança.");
    }
    
}