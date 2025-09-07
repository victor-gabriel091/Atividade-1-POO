public class ProjetoCliente {
    public static void main(String[] args) {
        Cliente c1 = new Cliente();
        c1.nome = "Victor";
        c1.cpf = "123.456.789-00";
        c1.email = "victor@email.com";

        Cliente c2 = new Cliente();
        c2.nome = "Ana";
        c2.cpf = "987.654.321-00";
        c2.email = "ana@email.com";

        c1.comprarLivro();
        c2.devolverLivro();
    }
}