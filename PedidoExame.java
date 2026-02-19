public class PedidoExame extends Prescricao{
    private Exame exame;


    public String emitirPrescicao(){
        return "\n---------------- EXAMES ----------------" + 
                "\n Exame.....: " + this.exame.getNome() +
                super.emitirPrescricao();

    }
    public PedidoExame(String observacao, Exame exame) {
        super(observacao);
        this.exame = exame;
    }

    public Exame getExame() {
        return exame;
    }

    public void setExame(Exame exame) {
        this.exame = exame;
    }
    
}
