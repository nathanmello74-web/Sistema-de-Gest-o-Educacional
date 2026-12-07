public class Curso {
  private String nome;
  private int codigo;
  private double cargaHoraria;

  public Curso(String nome, int codigo, double cargaHoraria) {
      this.nome = nome;
      this.codigo = codigo;
      this.cargaHoraria = cargaHoraria;
  }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public double getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(double cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }



  public void detalharCurso(){
      System.out.println("Curso: " + this.nome);
      System.out.println("codigo: " + this.codigo);
      System.out.println("cargaHoraria: " + this.cargaHoraria);  // método de exibir conectado com as sub classes
  }

    public void gerarRelatorio() {
        detalharCurso();
    }

}

/*Curso (nome, código, cargaHoraria).*/