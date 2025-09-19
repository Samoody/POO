public class Aluno {
    private int registroAcademico;
    private String cpf;
    private String nome;
    private double[] notas;
    private int[] faltas;

    public Aluno(int registroAcademico, String cpf, String nome, double[] notas, int[] faltas) {
        if (notas == null || notas.length != 4) throw new IllegalArgumentException("Notas devem ter tamanho 4.");
        if (faltas == null || faltas.length != 4) throw new IllegalArgumentException("Faltas devem ter tamanho 4.");
        this.registroAcademico = registroAcademico;
        this.cpf = cpf;
        this.nome = nome;
        this.notas = notas.clone();
        this.faltas = faltas.clone();
    }

    public double calcularMedia() {
        double soma = 0.0;
        for (double n : notas) soma += n;
        return soma / notas.length;
    }

    public boolean estaAprovado() {
        for (double n : notas) {
            if (n <= 60.0) return false;
        }
        for (int f : faltas) {
            if (f >= 5) return false;
        }
        return true;
    }

    public int getRegistroAcademico() { return registroAcademico; }
    public String getCpf() { return cpf; }
    public String getNome() { return nome; }
    public double[] getNotas() { return notas.clone(); }
    public int[] getFaltas() { return faltas.clone(); }

    public void setNome(String nome) { this.nome = nome; }
    public void setNotas(double[] notas) {
        if (notas == null || notas.length != 4) throw new IllegalArgumentException("Notas devem ter 4 valores.");
        this.notas = notas.clone();
    }
    public void setFaltas(int[] faltas) {
        if (faltas == null || faltas.length != 4) throw new IllegalArgumentException("Faltas devem ter 4 valores.");
        this.faltas = faltas.clone();
    }

    public void imprimirFicha() {
        System.out.println("Registro: " + registroAcademico);
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.printf("Notas: %.2f, %.2f, %.2f, %.2f%n", notas[0], notas[1], notas[2], notas[3]);
        System.out.printf("Faltas: %d, %d, %d, %d%n", faltas[0], faltas[1], faltas[2], faltas[3]);
        System.out.printf("Média: %.2f%n", calcularMedia());
        System.out.println("Situação: " + (estaAprovado() ? "APROVADO" : "REPROVADO"));
    }
}
