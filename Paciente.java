public class Paciente extends Pessoa {
    private String telefone;

    public Paciente(String nome, Convenio convenio, String telefone) {
        super(nome, convenio);
        this.telefone = telefone;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    
}
