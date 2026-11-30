package POO2.trabalho.model;


public class AmostraSanguineo extends Amostra {

    public AmostraSanguineo(String nomePaciente, String data, String vencimento, String urgencia) {
        super(nomePaciente, data, vencimento, urgencia);
    }

    @Override
    public String getTipoAmostra() {
        return "Sanguíneo";
    }

    @Override
    public String getCondicaoConservacao() {
        return "Manter entre 2°C e 8°C, protegido da luz";
    }
}