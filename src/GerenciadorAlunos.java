import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class GerenciadorAlunos {
    private Set<Aluno> alunoSet;

    public GerenciadorAlunos() {
        this.alunoSet = new HashSet<>();
    }

    public void adicionarAluno(String nome, Long matricula, double nota){
        alunoSet.add(new Aluno(nome,matricula,nota));
    }

    public void removerAluno(long matricula){
        alunoSet.removeIf(aluno -> aluno.getMatricula() == matricula);
    }

    public Set<Aluno> exibirAlunosPorNome(){
        return new TreeSet<>(alunoSet);
    }

    public Set<Aluno> exibirAlunosPorNota(){
//        Set<Aluno> alunoSetPorNota = new TreeSet<>(new Comparator<Aluno>() {
//            @Override
//            public int compare(Aluno a1, Aluno a2) {
//                return Double.compare(a1.getNota(),a2.getNota());
//            }
//        });

        //Set<Aluno> alunoSetPorNota = new TreeSet<>((a1, a2) -> Double.compare(a1.getNota(),a2.getNota()));

        Set<Aluno> alunoSetPorNota = new TreeSet<>(Comparator.comparingDouble(Aluno::getNota));

        alunoSetPorNota.addAll(alunoSet);

        return alunoSetPorNota;
    }

    public Set<Aluno> exibirAlunos(){
        return alunoSet;
    }
}
