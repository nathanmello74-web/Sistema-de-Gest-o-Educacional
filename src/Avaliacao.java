public class Avaliacao {
    private double nota;
    private String descricao;

    public Avaliacao(String descricao) {
        this.descricao = descricao;
    }
    public double getNota() {
        return nota;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void atribuirNota(double valor) {
        if (valor >= 0 && valor <= 10) {
          this.nota = valor;
        }else{
            System.out.println("ERRO: valor invalido");
        }
    }
}
/*Criar a classe Avaliacao com atributos privados nota, descricao.
Permitir atualização da nota apenas via método atribuirNota(valor), validando se está entre 0 e 10.
Associar avaliações a alunos em turmas.*/