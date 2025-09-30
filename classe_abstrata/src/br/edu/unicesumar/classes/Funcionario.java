package br.edu.unicesumar.classes;

public abstract class Funcionario {

    protected double salario;

    public Funcionario(){}

    public Funcionario (double salario) {
        this.salario = salario;
    }

    public double getSalario()
    {
        return this.salario;
    }

    public void setSalario(double salario)
    {
        this.salario = salario;
    }

    public abstract double bonificacao();
}

public class Funcionario {
    protected String nome;

    public Funcionario(String nome) {
        this.nome = nome;
    }

    public Conta abrirContaCorrente(String numero, String titular, double saldoInicial) {
        System.out.println(nome + " abriu uma Conta Corrente para " + titular);
        return new ContaCorrente(numero, titular, saldoInicial, 500); // limite padrão
    }

    public Conta abrirContaPoupanca(String numero, String titular, double saldoInicial) {
        System.out.println(nome + " abriu uma Conta Poupança para " + titular);
        return new ContaPoupanca(numero, titular, saldoInicial, 0.03);
    }
}
