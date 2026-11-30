package POO2.trabalho.DAO;

import POO2.trabalho.exception.AmostraException;
import POO2.trabalho.model.Amostra;
import POO2.trabalho.model.Triagem;
import POO2.trabalho.repositorio.AmostraRepositorio;
import POO2.trabalho.repositorio.TriagemRepositorio;
import java.util.ArrayList;
import java.util.List;

public class TriagemDAO implements TriagemRepositorio {

    // não guarda dados: consulta as amostras do repositório de cadastro (SQLite)
    private AmostraRepositorio fonteAmostras;

    public TriagemDAO(AmostraRepositorio fonteAmostras) {
        this.fonteAmostras = fonteAmostras;
    }

    @Override
    public List<Amostra> filtrar(Triagem triagem) throws AmostraException {
        List<Amostra> resultado = new ArrayList<>();

        for (Amostra a : fonteAmostras.buscarTodasAmostras()) {
            if (triagem.aceita(a)) { // a regra continua no model
                resultado.add(a);
            }
        }
        return resultado;
    }
}