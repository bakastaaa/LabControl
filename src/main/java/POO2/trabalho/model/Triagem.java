package POO2.trabalho.model;

public class Triagem {

    public static final String TODOS = "Todos";

    private String nomePaciente;
    private String tipoAmostra;
    private String urgencia;

    public Triagem(String nomePaciente, String tipoAmostra, String urgencia) {
        this.nomePaciente = nomePaciente;
        this.tipoAmostra = tipoAmostra;
        this.urgencia = urgencia;
    }

    // regra de negócio: a amostra atende a todos os critérios da triagem?
    public boolean aceita(Amostra a) {
        // filtro por nome (campo vazio = não filtra)
        String nome = nomePaciente.trim().toLowerCase();
        if (!nome.isEmpty() && !a.getNomePaciente().toLowerCase().contains(nome)) {
            return false;
        }

        // filtro por tipo de amostra
        if (!tipoAmostra.equals(TODOS) && !a.getTipoAmostra().equals(tipoAmostra)) {
            return false;
        }

        // filtro por urgência
        if (!urgencia.equals(TODOS) && !a.getUrgencia().equals(urgencia)) {
            return false;
        }

        // passou por todos os filtros
        return true;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public String getTipoAmostra() {
        return tipoAmostra;
    }

    public void setTipoAmostra(String tipoAmostra) {
        this.tipoAmostra = tipoAmostra;
    }

    public String getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(String urgencia) {
        this.urgencia = urgencia;
    }
}