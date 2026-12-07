public class Main {
    public static void main(String[] args) {

    Aluno aluno = new Aluno("251353565" , "ads", "nathan","1234");
    Professor professor = new Professor("EdmarSenne", "12345","POO","54");
    Curso curso = new Curso("ads",1, 20.00);
    Turma turma = new Turma(99,professor,curso);
    Avaliacao avaliacao = new Avaliacao("prova de ads ");
    CursoPresencial presencial = new CursoPresencial("sala b ","software" , 101, 15);
    CursoEAD ead = new CursoEAD("imersaoProficional", 102 , 20 ,"studio");
    Administrador admin = new Administrador("nathn", "1234", "aluno");
    Administrador admin2 = new Administrador("EdmarSenne", "1234", "professor");

    turma.adicionarAluno(aluno);
    turma.exibirResumo();
    avaliacao.atribuirNota(10);
    presencial.detalharCurso();
    ead.detalharCurso();
    System.out.println("Login certo: " + aluno.autenticar("nathan", "1234"));
    System.out.println("Login errado: " + aluno.autenticar("nathan", "9999"));
   }
}
