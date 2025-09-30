package br.edu.unicesumar.classes;

public class Diretor extends Funcionario {
    
    @Override
    public double bonificacao()
    {
        return this.salario + 2500;
    }
}
import java.util.List;

public class Diretor extends Funcionario {

    public Diretor(String nome) {
        super(nome);
    }

    public void gerarRelatorio(List<Conta> contas) {
        System.out.println("Relatório Geral de Contas - Diretor " + nome);
        for (Conta conta : contas) {
            conta.exibirExtrato();
            System.out.println("-----------------");
        }
    }
}
