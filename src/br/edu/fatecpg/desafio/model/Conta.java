package br.edu.fatecpg.desafio.model;

public class Conta {
    private String titular;
    private double saldo;
    private int conta;
    private int agencia;
    private double limiteDispo; 

    public Conta(String titular, int conta, int agencia, double saldo, double limiteDispo) {
        this.titular = titular;
        this.saldo = saldo;
        this.conta = conta;
        this.agencia = agencia;
        this.limiteDispo = limiteDispo; 
    }

    public boolean sacar(double valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso.");
            return true;
        } else {
            System.out.println("Saldo insuficiente para saque na Conta Base.");
            return false;
        }
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso!");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public boolean transferir(double valor, Conta destino) {
        if (this.sacar(valor)) { 
            destino.depositar(valor);
            System.out.println("Transferência de R$" + valor + " realizada com sucesso!");
            return true;
        } else {
            System.out.println("Saldo insuficiente para transferência.");
            return false;
        }
    }

    
    public void cobrarTaxa() {
    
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
    protected void setSaldo(double saldo) { 
    	this.saldo = saldo; 
    	} 
    public int getConta() { 
    	return conta; 
    	}
    public void setConta(int conta) { 
    	this.conta = conta; 
    	}
    public int getAgencia() { 
    	return agencia; 
    	}
    public void setAgencia(int agencia) { 
    	this.agencia = agencia; 
    	}
    public double getLimiteDispo() { 
    	return limiteDispo; 
    	}
    public void setLimiteDispo(double limiteDispo) { 
    	this.limiteDispo = limiteDispo;
    	}

    @Override
    public String toString() {
        return "Conta [Titular=" + titular + ", Saldo=R$" + String.format("%.2f", saldo) + ", Conta=" + conta + "]";
    }
}