package POO2.trabalho.model;


public class AmostraUrina extends Amostra {

    public AmostraUrina(String nomePaciente, String data, String vencimento, String urgencia) {
        super(nomePaciente, data, vencimento, urgencia);
    }

    @Override
    public String getTipoAmostra() {
        return "Urina";
    }

    @Override
    public String getCondicaoConservacao() {
        return "Refrigerar entre 2°C e 8°C";
    }
}