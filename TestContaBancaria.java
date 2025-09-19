public class TestContaBancaria {
    public static void main(String[] args) {
        ContaBancaria c1 = new ContaBancaria("12345-6", "Nayara Rocha Souza Ramos", 1000.0);
        ContaBancaria c2 = new ContaBancaria("98765-4", "Matheus dos Anjos Zoe", 250.50);

        System.out.println("Titular 1 formato cartão: " + c1.nomeParaCartao());
        System.out.println("Saldo 1: " + c1.exibirSaldoFormatado());
        c1.depositar(200);
        System.out.println("Saldo 1 após depósito: " + c1.exibirSaldoFormatado());

        System.out.println("Titular 2 formato cartão: " + c2.nomeParaCartao());
    }
}
