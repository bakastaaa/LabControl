package POO2.trabalho.model;

import POO2.trabalho.exception.EquipamentosException;

public class Centrifuga extends Equipamento {
    
    public Centrifuga(int id, String patrimonio, String nome, String fabricante, String status) throws EquipamentosException {
        super(id, patrimonio, nome, fabricante, status);
    }

    @Override
    public String getTipo() {
        return "Centrífuga";
    }
}
