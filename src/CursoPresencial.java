public class CursoPresencial extends Curso{
    private String salaAula;
    public CursoPresencial(String salaAula, String nome , int codigo , double cargaHoraria) {
        super(nome,codigo,cargaHoraria);
        this.salaAula = salaAula;
    }
    public String getSalaAula() {
        return salaAula;
    }
    public void setSalaAula(String salaAula) {
        this.salaAula = salaAula;
    }
    @Override
    public void detalharCurso(){
        super.detalharCurso();
        System.out.println(salaAula); //sobreescrevendo método para salaAula
    }

}
