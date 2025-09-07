public class ProjetoAluno {
    public static void main(String[] args) {
        Aluno a1 = new Aluno();
        a1.nome = "Victor";
        a1.matricula = 123;
        a1.notaAv1 = 8.0;
        a1.notaAv2 = 7.5;

        Aluno a2 = new Aluno();
        a2.nome = "Ana";
        a2.matricula = 456;
        a2.notaAv1 = 5.0;
        a2.notaAv2 = 6.0;

        a1.mostrarDados();
        a1.verificarAprovacao();

        a2.mostrarDados();
        a2.notaAv2 = 7.0; 
        a2.verificarAprovacao();
    }
}
