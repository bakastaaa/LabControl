package POO2.trabalho.model;


public class AmostraTecido extends Amostra {

    public AmostraTecido(String nomePaciente, String data, String vencimento, String urgencia) {
        super(nomePaciente, data, vencimento, urgencia);
    }

    @Override
    public String getTipoAmostra() {
        return "Tecido";
    }

    @Override
    public String getCondicaoConservacao() {
        return "Conservar em formol 10% ou congelado";
    }
}