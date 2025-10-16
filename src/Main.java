public class Main {
    public static void main(String[] args) {
        GerenciadorAlunos gerenciadorAlunos = new GerenciadorAlunos();

        gerenciadorAlunos.adicionarAluno("Aluno 1", 12345L, 10);
        gerenciadorAlunos.adicionarAluno("Aluno 2", 12345L, 5);
        gerenciadorAlunos.adicionarAluno("Aluno 3", 12346L, 7);
        gerenciadorAlunos.adicionarAluno("Aluno 6", 12347L, 9);
        gerenciadorAlunos.adicionarAluno("Aluno 4", 12348L, 3);
        gerenciadorAlunos.adicionarAluno("Aluno 5", 12349L, 2);

        gerenciadorAlunos.exibirAlunos().forEach(System.out::println);

        gerenciadorAlunos.removerAluno(12346L);
        gerenciadorAlunos.removerAluno(12345L);
        System.out.println();
        gerenciadorAlunos.exibirAlunos().forEach(System.out::println);
        System.out.println();
        gerenciadorAlunos.exibirAlunosPorNome().forEach(System.out::println);
        System.out.println();
        gerenciadorAlunos.exibirAlunosPorNota().forEach(System.out::println);
    }
}
