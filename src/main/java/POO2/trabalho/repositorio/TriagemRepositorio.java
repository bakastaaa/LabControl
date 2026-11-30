package POO2.trabalho.repositorio;

import POO2.trabalho.exception.AmostraException;
import POO2.trabalho.model.Amostra;
import POO2.trabalho.model.Triagem;
import java.util.List;

public interface TriagemRepositorio {

    List<Amostra> filtrar(Triagem triagem) throws AmostraException;
}