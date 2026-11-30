package POO2.trabalho.model;

import POO2.trabalho.exception.LaudoException;
import java.time.LocalDate;

public class Laudo {
    private int id;
    private int codigoAmostra;
    private String exame;
    private String resultado;
    private String observacoes;
    private LocalDate data;

    public Laudo(int id, int codigoAmostra, String exame, String resultado, String observacoes, LocalDate data) throws LaudoException {
        
        this.id = id;
        this.codigoAmostra = codigoAmostra;
        this.exame = exame;
        this.resultado = resultado;
        this.observacoes = observacoes;
        this.data = data;
        
        if (codigoAmostra <= 0) {
    throw new LaudoException("Selecione uma amostra.");
    }

    if (exame == null || exame.trim().isEmpty()) {
    throw new LaudoException("Informe o tipo de exame.");
    }

    if (resultado == null || resultado.trim().isEmpty()) {
    throw new LaudoException("Informe o resultado.");
        }
    }

    

    public int getId() {
    return id;
    }

    public void setId(int id) {
    this.id = id;
    }

    public int getCodigoAmostra() {
    return codigoAmostra;
    }

    public String getExame() {
    return exame;
    }

    public String getResultado() {
    return resultado;
    }

    public String getObservacoes() {
    return observacoes;
    }

    public LocalDate getData() {
    return data;
    }
}
