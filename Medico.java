public class Medico extends Funcionario {
    private int crm;
    private Especialidade especialidade;
   
    public Medico(String nome, Convenio convenio, float salario, int crm, Especialidade especialidade) {
        super(nome, convenio, salario);
        this.crm = crm;
        this.especialidade = especialidade;
    }
    public int getCrm() {
        return crm;
    }
    public void setCrm(int crm) {
        this.crm = crm;
    }
    public Especialidade getEspecialidade() {
        return especialidade;
    }
    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    
}
