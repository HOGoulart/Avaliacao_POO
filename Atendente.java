public class Atendente extends Funcionario {
    private String turno;

    public Atendente(String nome, Convenio convenio, float salario, String turno) {
        super(nome, convenio, salario);
        this.turno = turno;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }
    
    
}
