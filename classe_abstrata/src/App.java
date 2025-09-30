
import br.edu.unicesumar.classes.Funcionario;
import br.edu.unicesumar.classes.Gerente;



public class App {
    public static void main(String[] args) throws Exception {
        Funcionario funcionario = new Gerente();
    }
}

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // Criando funcionários
        Funcionario func = new Funcionario("Carlos");
        Gerente gerente = new Gerente("Ana");
        Diretor diretor = new Diretor("Roberto");

        // Funcionário abre contas
        ContaCorrente cc = (ContaCorrente) func.abrirContaCorrente("001", "João", 1000);
        ContaPoupanca cp = (ContaPoupanca) func.abrirContaPoupanca("002", "Maria", 2000);

        // Operações
        cc.depositar(500);
        cc.sacar(1800); // pode usar cheque especial

        cp.sacar(300);
        cp.aplicarRendimento();

        // Gerente aumenta limite
        gerente.aumentarLimite(cc, 2000);

        // Diretor gera relatório geral
        List<Conta> contas = new ArrayList<>();
        contas.add(cc);
        contas.add(cp);

        diretor.gerarRelatorio(contas);
    }
}
