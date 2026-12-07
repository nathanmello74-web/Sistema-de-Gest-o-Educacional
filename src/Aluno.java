import java.util.ArrayList;
import java.util.List;

public class Aluno extends Usuario {
  private String matricula;
  private String curso;
  private List<Avaliacao>  avaliacoes = new ArrayList<Avaliacao>();
    public Aluno( String matricula, String curso, String nome, String senha) {
        super(nome,senha);
        this.matricula = matricula;
        this.curso = curso;
    }
    
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public void adicionarAvaliacao(Avaliacao avaliacao){
       if (avaliacao == null) {
           avaliacoes.add(avaliacao);
       }
  }

}


/*Desafio:
Criar as classes:
Aluno (nome, matrícula, curso).
Professor (nome, especialidade, registro).
Curso (nome, código, cargaHoraria).
Instanciar objetos e validar atributos básicos.
*/