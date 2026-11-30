package POO2.trabalho.repositorio;

import POO2.trabalho.exception.AmostraException;
import POO2.trabalho.model.Amostra;
import java.util.List;

public interface AmostraRepositorio {

    boolean salvar(Amostra a) throws AmostraException;

    List<Amostra> buscarTodasAmostras() throws AmostraException;
}