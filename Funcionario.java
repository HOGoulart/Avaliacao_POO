public class Funcionario extends Pessoa {
    private float salario;

    public Funcionario(String nome, Convenio convenio, float salario) {
        super(nome, convenio);
        this.salario = salario;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }
    

}
