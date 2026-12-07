public class Professor extends Usuario{
    private String especialidade;
    private String registro;

    public Professor( String nome ,String senha , String especialidade, String registro) {
        super(nome , senha );
        this.especialidade = especialidade;
        this.registro = registro;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getRegistro() {
        return registro;
    }

    public void setRegistro(String registro) {
        this.registro = registro;
    }

    public void gerarRelatorio() {
        System.out.println("=== RELATÓRIO DO PROFESSOR ===");
        System.out.println("Nome: " + getNome() + " | Especialidade: " + especialidade + " | Registro: " + registro);
    }

}
/*Professor (nome, especialidade, registro).*/