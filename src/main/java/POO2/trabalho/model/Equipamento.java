package POO2.trabalho.model;

import POO2.trabalho.exception.EquipamentosException;

import java.util.List;



public abstract class Equipamento {


    private int id;
    private String patrimonio;
    private String nome;
    private String fabricante;
    private String status;

    public Equipamento(int id, String patrimonio, String nome, String fabricante, String status)
            throws EquipamentosException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new EquipamentosException("Preencha o nome do equipamento.");
        }
        if (patrimonio == null || patrimonio.trim().isEmpty()) {
            throw new EquipamentosException("Preencha o patrimônio.");
        }
        if (fabricante == null || fabricante.trim().isEmpty()) {
            throw new EquipamentosException("Preencha o fabricante.");
        }

        this.id = id;
        this.patrimonio = patrimonio;
        this.nome = nome;
        this.fabricante = fabricante;
        this.status = status;
    }

    public abstract String getTipo();

    public void validarPatrimonio(List<Equipamento> cadastrados)
        throws EquipamentosException {
    for (Equipamento equipamento : cadastrados) {
        if (patrimonio.equalsIgnoreCase(equipamento.getPatrimonio())) {
            throw new EquipamentosException(
                    "Já existe um equipamento com esse patrimônio.");
        }
    }
}
    

public int getId() { 
        return id; }
    
public void setId(int id) { 
        this.id = id; }
    
public String getPatrimonio() {
    return patrimonio;
}

public void setPatrimonio(String patrimonio) {
    this.patrimonio = patrimonio;
}

public String getNome() {
    return nome;
}

public void setNome(String nome) {
    this.nome = nome;
}

public String getFabricante() {
    return fabricante;
}

public void setFabricante(String fabricante) {
    this.fabricante = fabricante;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}

    @Override
    public String toString() {
    return patrimonio + " - " + nome;
}
}
