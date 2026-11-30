package POO2.trabalho.model;


public abstract class Amostra {

    private String nomePaciente;
    private static int geradorCodigo = 1;
    private int codigo;
    private String data;
    private String vencimento;
    private String urgencia;

    public Amostra(String nomePaciente, String data, String vencimento, String urgencia) {
        this.nomePaciente = nomePaciente;
        this.codigo = geradorCodigo++;
        this.data = data;
        this.vencimento = vencimento;
        this.urgencia = urgencia;
    }

    // cada subclasse define o seu
    public abstract String getTipoAmostra();

    public abstract String getCondicaoConservacao();

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getVencimento() {
        return vencimento;
    }

    public void setVencimento(String vencimento) {
        this.vencimento = vencimento;
    }

    public String getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(String urgencia) {
        this.urgencia = urgencia;
    }

    @Override
    public String toString() {
        return "Amostra: " + codigo + " - " + nomePaciente + " - " + getTipoAmostra()
                + " - data: " + data + "-" + vencimento  + " - urgência: " + urgencia;
    }
}