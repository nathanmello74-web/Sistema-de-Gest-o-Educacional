import java.util.ArrayList;
import java.util.List;

public class Turma {
   private int codigo;
   private Professor professor;
   private Curso curso;
   private List<Aluno> listaAlunos = new ArrayList<>();

   public Turma(int codigo, Professor professor, Curso curso) {
       this.codigo = codigo;
       this.professor = professor;
       this.curso = curso;
   }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
    public List<Aluno> getListaAlunos() {
       return listaAlunos;
    }

    public void adicionarAluno(Aluno aluno) {
      if (aluno != null) {
          listaAlunos.add(aluno);
      }
    }
    public void removerAluno(Aluno aluno) {
       listaAlunos.remove(aluno);
    }


   public void exibirResumo(){
       System.out.println("LISTA : " + listaAlunos.size());
       System.out.println("PROFESSOR : "+ professor.getNome());
       System.out.println("GRADUAÇÃO : " + curso.getNome());

   }

  public void registrarAvaliacao(Aluno aluno, Avaliacao avaliacao) {
       if (listaAlunos.contains(aluno)) {
           aluno.adicionarAvaliacao(avaliacao);
       }else{
           System.out.println("não encontrado!");
       }
  }
}
/*Criar a classe Turma com atributos codigo, professor, curso, listaAlunos.
Implementar métodos para adicionar/remover alunos.
Mostrar resumo da turma com professor, curso e quantidade de alunos matriculados.*/