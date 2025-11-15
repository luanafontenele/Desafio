package br.edu.fatecpg.desafio.model;

public class ContaCorrente extends Conta {

    public ContaCorrente(String titular, int conta, int agencia, double saldo, double limiteCheque) {
        super(titular, conta, agencia, saldo, limiteCheque);
    }

    @Override
    public boolean sacar(double valor) {
        double totalDisponivel = getSaldo() + getLimiteDispo(); 

        if (totalDisponivel >= valor) {
            double novoSaldo = getSaldo() - valor;
            setSaldo(novoSaldo);
            
            if (novoSaldo < 0) {
                System.out.println("Saque de R$" + valor + " realizado com uso do cheque especial!");
            } else {
                System.out.println("Saque de R$" + valor + " realizado com sucesso!");
            }
            return true;
        } else {
            System.out.println("Limite insuficiente (saldo + cheque especial).");
            return false;
        }
    }
    
    
    @Override
    public void cobrarTaxa() {
        setSaldo(getSaldo() - 0.99); 
        System.out.println("Taxa de manutenção (R$0,99) cobrada da Conta Corrente.");
    }
}