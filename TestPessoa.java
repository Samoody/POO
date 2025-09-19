public class TestPessoa {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("Ana Silva", "(11) 99999-0001", "ana@example.com");
        Pessoa p2 = new Pessoa("João Souza", "(11) 98888-0002", "joao@example.com");

        p1.imprimir();
        System.out.println("----");
        p2.imprimir();

        p1.setTelefone("(11) 95555-1111");
        p1.setEmail("ana.silva@novo.com");
        System.out.println("---- Depois da alteração ----");
        p1.imprimir();
    }
}
