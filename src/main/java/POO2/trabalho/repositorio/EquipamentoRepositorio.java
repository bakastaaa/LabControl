package POO2.trabalho.repositorio;

import POO2.trabalho.exception.DAOException;
import POO2.trabalho.model.Equipamento;
import java.util.List;

public interface EquipamentoRepositorio {
    
    boolean salvar(Equipamento equipamento) throws DAOException;
    List<Equipamento> listar() throws DAOException;
}
