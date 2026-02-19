
// Henrique Orlandi Goulart

//import com.apple.laf.resources.aqua;

public class App {
    public static void main(String[] args) {
        Especialidade esp1 = new Especialidade("Cardiologia");
        Medico med1 = new Medico("Dra. Cicrana Fulana", null, 0, 0, esp1);
        Paciente pac1 = new Paciente("Fulano Beltrano", null, null);
        Atendente at1 = new Atendente("Belrano Cicrano", null, 0, null);
        Medicamento madc1 = new Medicamento("Aspirina (AAS)");
        Exame exm1 = new Exame("Eletrocardiograma (ECG)");
        Consulta cons1 = new Consulta(
            "12/11/2025", 
            "Dor no Peito", 
            med1, 
            at1,
            pac1, 
            "Tomar 1 cp a cada 24h", 
            "Retorno em até 5 dias úteis", 
            madc1, 
            "Retorno em até 5 dias", 
            exm1);
            System.out.println("-------------------- CONSULTA --------------------");
            System.out.println("Data consulta: " + cons1.getData());
            System.out.println("Paciente.....: " + cons1.getPaciente().getNome() );
            System.out.println("Medico.......: " + cons1.getMedico().getNome());
            System.out.println("Especialidade: " + cons1.getMedico().getEspecialidade().getNome());
            System.out.println("Queixa.......: " + cons1.getQueixa());
            System.out.println("Atendente....: " + cons1.getAtendente().getNome());
            System.out.println(cons1.getPedidoExame().emitirPrescicao());
            System.out.println(cons1.getReceita().emitirPrescricao());
        }

    
}
