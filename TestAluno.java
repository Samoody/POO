public class TestAluno {
    public static void main(String[] args) {
        double[] notas1 = {70.0, 80.0, 75.0, 90.0};
        int[] faltas1 = {0, 2, 1, 3};
        Aluno a1 = new Aluno(1001, "123.456.789-00", "Lucas Pereira", notas1, faltas1);

        double[] notas2 = {61.0, 59.0, 70.0, 65.0};
        int[] faltas2 = {2, 6, 1, 0};
        Aluno a2 = new Aluno(1002, "987.654.321-00", "Mariana Costa", notas2, faltas2);

        a1.imprimirFicha();
        System.out.println("----");
        a2.imprimirFicha();
    }
}
