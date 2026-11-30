package POO2.trabalho.model;

import POO2.trabalho.exception.EquipamentosException;

public class Microscopio extends Equipamento {
    public Microscopio(int id, String patrimonio, String nome, String fabricante)
            throws EquipamentosException {
        super(id, patrimonio, nome, fabricante);
    }

    @Override
    public String getTipo() {
        return "Microscópio";
    }
}
