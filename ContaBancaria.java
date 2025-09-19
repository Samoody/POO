import java.text.NumberFormat;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;

public class ContaBancaria {
    private String numero;
    private String titular;
    private double saldo;

    public ContaBancaria(String numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("Valor do depósito deve ser positivo.");
        this.saldo += valor;
    }

    public boolean sacar(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("Valor do saque deve ser positivo.");
        if (valor > saldo) return false;
        saldo -= valor;
        return true;
    }

    public String exibirSaldoFormatado() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return nf.format(saldo);
    }

    public String nomeParaCartao() {
        if (titular == null || titular.trim().isEmpty()) return "";

        String[] preposicoes = {"de", "da", "das", "do", "dos", "e"};
        List<String> partes = new ArrayList<>();
        for (String p : titular.trim().split("\s+")) {
            if (!p.isEmpty()) partes.add(p);
        }

        List<String> filtrada = new ArrayList<>();
        for (String p : partes) {
            String lower = p.toLowerCase();
            boolean isPrepo = false;
            for (String pre : preposicoes) {
                if (lower.equals(pre)) { isPrepo = true; break; }
            }
            if (!isPrepo) filtrada.add(p);
        }

        if (filtrada.isEmpty()) return titular.toUpperCase();
        if (filtrada.size() == 1) return filtrada.get(0).toUpperCase();

        String primeiro = filtrada.get(0).toUpperCase();
        String ultimo = filtrada.get(filtrada.size() - 1).toUpperCase();

        StringBuilder sb = new StringBuilder();
        sb.append(primeiro).append(" ");

        for (int i = 1; i < filtrada.size() - 1; i++) {
            String nomeMeio = filtrada.get(i);
            if (!nomeMeio.isEmpty()) {
                sb.append(Character.toUpperCase(nomeMeio.charAt(0))).append(". ");
            }
        }

        sb.append(ultimo);
        return sb.toString().trim();
    }
}
