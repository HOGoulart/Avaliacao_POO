public class Receita extends Prescricao {
    private String dosagem;
    private Medicamento medicamento;
    public Receita(String dosagem, String observacao, Medicamento medicamento){
        super(observacao);
        this.dosagem = dosagem;
        this.medicamento = medicamento;
    }
    public String emitirPrescricao(){
        return  "---------------- RECEITA ----------------" + 
                "\nMedicamento: " + this.medicamento.getNome() +
                "\nDosagem...: " + this.dosagem +
                super.emitirPrescricao();
    }
    public String getDosagem() {
        return dosagem;
    }

    public void setDosagem(String dosagem) {
        this.dosagem = dosagem;
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }
    
}
