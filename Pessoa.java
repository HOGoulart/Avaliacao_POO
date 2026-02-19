public class Pessoa {
    private String nome;
    private Convenio convenio;
   
   
   
    public Pessoa(String nome, Convenio convenio) {
        this.nome = nome;
        this.convenio = convenio;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Convenio getConvenio() {
        return convenio;
    }
    public void setConvenio(Convenio convenio) {
        this.convenio = convenio;
    }

    
}
