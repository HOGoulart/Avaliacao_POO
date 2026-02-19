public class Consulta {
    private String data;
    private String queixa;
    private Medico medico;
    private Atendente atendente;
    private Receita receita;
    private PedidoExame pedidoExame;
    private Paciente paciente;
    
    
    public Consulta(
        String data, 
        String queixa, 
        Medico medico, 
        Atendente atendente, 
        Paciente paciente,
        String dosagem, 
        String observacao, 
        Medicamento medicamento, 
        String observacao2, 
        Exame exame) {
        this.receita = new Receita(dosagem, observacao, medicamento);
        this.pedidoExame = new PedidoExame(observacao2, exame);
        this.data = data;
        this.queixa = queixa;
        this.medico = medico;
        this.atendente = atendente;
        this.paciente = paciente;

    }
    public String getData() {
        return data;
    }
    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }
    public Paciente getPaciente() {
        return paciente;
    }
    public PedidoExame getPedidoExame() {
        return pedidoExame;
    }
    public void setData(String data) {
        this.data = data;
    }
    public String getQueixa() {
        return queixa;
    }
    public void setQueixa(String queixa) {
        this.queixa = queixa;
    }
    public Medico getMedico() {
        return medico;
    }
    public void setMedico(Medico medico) {
        this.medico = medico;
    }
    public Atendente getAtendente() {
        return atendente;
    }
    public void setAtendente(Atendente atendente) {
        this.atendente = atendente;
    }
    public Receita getReceita() {
        return receita;
    }

    



}
