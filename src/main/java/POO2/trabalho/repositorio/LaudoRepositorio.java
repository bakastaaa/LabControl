package POO2.trabalho.repositorio;

import POO2.trabalho.exception.DAOException;
import POO2.trabalho.model.Laudo;
import java.util.List;

public interface LaudoRepositorio {
    boolean salvar(Laudo laudo) throws DAOException;
    List<Laudo> listar() throws DAOException;
}
