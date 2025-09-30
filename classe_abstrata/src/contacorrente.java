public class ContaCorrente extends Conta {
    private double limiteChequeEspecial;

    public ContaCorrente(String numeroConta, String titular, double saldoInicial, double limiteChequeEspecial) {
        super(numeroConta, titular, saldoInicial);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= saldo + limiteChequeEspecial) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado na Conta Corrente.");
        } else {
            System.out.println("Saldo insuficiente para saque.");
        }
    }

    @Override
    public void exibirExtrato() {
        System.out.println("Extrato Conta Corrente");
        System.out.println("Titular: " + titular);
        System.out.println("Número da Conta: " + numeroConta);
        System.out.println("Saldo: R$" + saldo);
        System.out.println("Limite Cheque Especial: R$" + limiteChequeEspecial);
    }

    public void setLimiteChequeEspecial(double novoLimite) {
        this.limiteChequeEspecial = novoLimite;
        System.out.println("Novo limite de cheque especial definido: R$" + novoLimite);
    }
}
