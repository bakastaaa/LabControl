package POO2.trabalho.model;

import POO2.trabalho.exception.EquipamentosException;

public class Autoclave extends Equipamento {
    public Autoclave(int id, String patrimonio, String nome, String fabricante, String status)
            throws EquipamentosException {
        super(id, patrimonio, nome, fabricante, status);
    }

    @Override
    public String getTipo() {
        return "Autoclave";
    }
}
