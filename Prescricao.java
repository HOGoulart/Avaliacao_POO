public class Prescricao {
    private String observacao;

    public Prescricao(String observacao){
        this.observacao = observacao;

    }
    public String emitirPrescricao(){
        return "\nObservação.:" +  this.observacao;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }


}
