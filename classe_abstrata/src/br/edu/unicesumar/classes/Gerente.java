package br.edu.unicesumar.classes;

public class Gerente extends Funcionario {

    @Override
    public double bonificacao()
    {
        return this.salario + 2000;
    }
    
}
public class Gerente extends Funcionario {

    public Gerente(String nome) {
        super(nome);
    }

    public void aumentarLimite(ContaCorrente conta, double novoLimite) {
        System.out.println("Gerente " + nome + " aprovou aumento de limite.");
        conta.setLimiteChequeEspecial(novoLimite);
    }
}
