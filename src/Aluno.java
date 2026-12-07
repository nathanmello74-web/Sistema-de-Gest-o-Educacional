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

    public void gerarRelatorio() {
        System.out.println("=== RELATÓRIO DO ALUNO ===");
        System.out.println("Nome: " + getNome() + " | Matrícula: " + matricula + " | Curso: " + curso);
        if (avaliacoes.isEmpty()) {
            System.out.println("Nenhuma avaliação registrada.");
        } else {
            double soma = 0;
            for (Avaliacao a : avaliacoes) {
                System.out.println(" - " + a.getDescricao() + ": " + a.getNota());
                soma += a.getNota();
            }
            System.out.printf("Média Geral: %.2f%n", (soma / avaliacoes.size()));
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