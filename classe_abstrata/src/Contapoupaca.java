public class ContaPoupanca extends Conta {
    private double taxaRendimento; // ex: 0.05 = 5%

    public ContaPoupanca(String numeroConta, String titular, double saldoInicial, double taxaRendimento) {
        super(numeroConta, titular, saldoInicial);
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado na Conta Poupança.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    @Override
    public void exibirExtrato() {
        System.out.println("Extrato Conta Poupança");
        System.out.println("Titular: " + titular);
        System.out.println("Número da Conta: " + numeroConta);
        System.out.println("Saldo: R$" + saldo);
    }

    public void aplicarRendimento() {
        double rendimento = saldo * taxaRendimento;
        saldo += rendimento;
        System.out.println("Rendimento de R$" + rendimento + " aplicado na conta poupança.");
    }
}
