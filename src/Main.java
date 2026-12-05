public class Main {
    public static void main(String[] args) {

    Aluno aluno = new Aluno("nathan", "01","ads");
    Professor professor = new Professor("gui", "filosofia","001");
    Curso curso = new Curso("ads",1, 20.00);
    Turma turma = new Turma(99,professor,curso);
    Avaliacao avaliacao = new Avaliacao("prova de ads ");
    turma.adicionarAluno(aluno);
    turma.exibirResumo();
    avaliacao.atribuirNota(10);
   }
}
