import java.util.ArrayList;
import java.util.List;

public class Aluno {
  private String nome;
  private String matricula;
  private String curso;
  private List<Avaliacao>  avaliacoes = new ArrayList<Avaliacao>();
    public Aluno(String nome, String matricula, String curso) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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
       if (avaliacoes == null) {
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