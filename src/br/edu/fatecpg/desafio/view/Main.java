package br.edu.fatecpg.desafio.view;
import br.edu.fatecpg.desafio.model.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        
        System.out.println("Contas Bancárias");
        
        ContaCorrente cc = new ContaCorrente("João", 1001, 1, 500.00, 200.00); 
        ContaPoupanca cp = new ContaPoupanca("Maria", 2002, 1, 1000.00, 0.5); 
        
        System.out.println("Contas Iniciais:");
        System.out.println(cc);
        System.out.println(cp);
        
        System.out.println("Conta Corrente");
        
        cc.sacar(100.00); 
        System.out.println("Saldo Conta Corrente após saque de 100: R$" + String.format("%.2f", cc.getSaldo()));

        cc.sacar(650.00); 
        System.out.println("Saldo Conta Corrente após saque de 650: R$" + String.format("%.2f", cc.getSaldo()));
        
        cc.transferir(50.00, cp);
        System.out.println("Saldo Conta Corrente após transferência: R$" + String.format("%.2f", cc.getSaldo()));
        System.out.println("Saldo Conta Poupança após transferência: R$" + String.format("%.2f", cp.getSaldo()));
        
        cc.cobrarTaxa(); 
        System.out.println("Saldo Conta Corrente após taxa: R$" + String.format("%.2f", cc.getSaldo()));
        
        System.out.println("Conta Poupança");

        cp.sacar(50.00); 
        System.out.println("Saldo Conta Poupança após tentativa de saque: R$" + String.format("%.2f", cp.getSaldo()));
        
        cp.depositar(200.00);
        System.out.println("Saldo Conta Poupança após depósito de 200: R$" + String.format("%.2f", cp.getSaldo()));
        
        cp.cobrarTaxa(); 
        System.out.println("Saldo Conta Poupança após rendimento: R$" + String.format("%.2f", cp.getSaldo()));


        System.out.println("Fim");
        ler.close();
    }
}