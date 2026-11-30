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

    private final ManterEquipamentosView visao;
    private final EquipamentoRepositorio repositorio;
    private Equipamento model;

    public EquipamentoControlador(ManterEquipamentosView visao, EquipamentoRepositorio repositorio) {
        this.visao = visao;
        this.repositorio = repositorio;

        adicionarAcoesBotoes();
        atualizarTabela();
    }

    private void adicionarAcoesBotoes() {
        visao.addAcaoSalvar(e -> salvarEquipamento());
    }

    // O tipo escolhido no combo define qual subclasse será criada
    private void salvarEquipamento() {
        try {
            model = criarEquipamento();
	// Verifica se o patrimônio já está cadastrado.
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

        switch (tipo) {
            case "Centrífuga":
                return new Centrifuga(
                        0,
                        visao.getPatrimonio(),
                        visao.getNomeEquipamento(),
                        visao.getFabricante(),
                        visao.getStatusEquipamento()
                );
            case "Microscópio":
                return new Microscopio(
                        0,
                        visao.getPatrimonio(),
                        visao.getNomeEquipamento(),
                        visao.getFabricante(),
                        visao.getStatusEquipamento()
                );
            case "Autoclave":
                return new Autoclave(
                        0,
                        visao.getPatrimonio(),
                        visao.getNomeEquipamento(),
                        visao.getFabricante(),
                        visao.getStatusEquipamento()
                );
            default:
                throw new IllegalArgumentException("Tipo de equipamento inválido.");
        }
    }

    private void atualizarTabela() {
        try {
            List<Equipamento> equipamentos = repositorio.listar();

       

            visao.atualizarTabela(equipamentos);

        } catch (DAOException e) {
            visao.apresentarMensagem(e.getMessage());
        }
    }
}
