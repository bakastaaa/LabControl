package POO2.trabalho.controlador;

import POO2.trabalho.exception.DAOException;
import POO2.trabalho.exception.EquipamentosException;
import POO2.trabalho.model.Equipamento;
import POO2.trabalho.model.Centrifuga;
import POO2.trabalho.model.Microscopio;
import POO2.trabalho.model.Autoclave;
import POO2.trabalho.repositorio.EquipamentoRepositorio;
import POO2.trabalho.visao.ManterEquipamentosView;
import java.util.Collections;
import java.util.List;

public class EquipamentoControlador {

    private  ManterEquipamentosView visao;
    private  EquipamentoRepositorio repositorio;
    private Equipamento model;

    public EquipamentoControlador(ManterEquipamentosView visao, EquipamentoRepositorio repositorio) {
        this.visao = visao;
        this.repositorio = repositorio;
    }

    public void adicionarAcoesBotoes() {
        visao.addAcaoSalvar(e -> salvarEquipamento());
    }

    // O tipo escolhido no combo define qual subclasse será criada
    private void salvarEquipamento() {
        try {
            model = criarEquipamento();
	// Verifica se o patrimonio ja está cadastrado
            model.validarPatrimonio(repositorio.listar());

            repositorio.salvar(model);
            visao.apresentarMensagem("Equipamento cadastrado com sucesso!");
            visao.limparCampos();
            atualizarTabela();

        } catch (EquipamentosException | DAOException | IllegalArgumentException e) {
            visao.apresentarMensagem(e.getMessage());
        }
    }

    private Equipamento criarEquipamento() throws EquipamentosException {
    String tipo = visao.getTipo();
    String patrimonio = visao.getPatrimonio();
    String nome = visao.getNomeEquipamento();
    String fabricante = visao.getFabricante();

    if ("Centrífuga".equals(tipo)) {
        return new Centrifuga(0, patrimonio, nome, fabricante);
    } else if ("Microscópio".equals(tipo)) {
        return new Microscopio(0, patrimonio, nome, fabricante);
    } else if ("Autoclave".equals(tipo)) {
        return new Autoclave(0, patrimonio, nome, fabricante);
    } else {
        throw new IllegalArgumentException("Tipo de equipamento inválido.");
    }
}

    public void atualizarTabela() {
        try {
            List<Equipamento> equipamentos = repositorio.listar();

       
            visao.atualizarTabela(equipamentos);

        } catch (DAOException e) {
            visao.apresentarMensagem(e.getMessage());
        }
    }
}
