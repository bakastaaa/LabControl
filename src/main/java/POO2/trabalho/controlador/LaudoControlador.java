package POO2.trabalho.controlador;

import POO2.trabalho.exception.AmostraException;
import POO2.trabalho.exception.DAOException;
import POO2.trabalho.exception.EquipamentosException;
import POO2.trabalho.exception.LaudoException;
import POO2.trabalho.model.Amostra;
import POO2.trabalho.model.Laudo;
import POO2.trabalho.repositorio.AmostraRepositorio;
import POO2.trabalho.repositorio.LaudoRepositorio;
import POO2.trabalho.visao.ManterLaudosView;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LaudoControlador {

    private final ManterLaudosView visao;
    private final AmostraRepositorio amostraRepositorio;
    private final LaudoRepositorio laudoRepositorio;
    private Laudo model;

    public LaudoControlador(ManterLaudosView visao, AmostraRepositorio amostraRepositorio,
                            LaudoRepositorio laudoRepositorio) {
        this.visao = visao;
        this.amostraRepositorio = amostraRepositorio;
        this.laudoRepositorio = laudoRepositorio;

        adicionarAcoesBotoes();
        carregarDados();
    }

    private void adicionarAcoesBotoes() {
      visao.adicionarAcaoBtnGerarLaudo(e -> emitirLaudo());
 visao.adicionarAcaoBtnVisualizarLaudo(e -> visualizarLaudo());
    }

    private void carregarDados() {
    try {
        List<Amostra> amostras = amostraRepositorio.buscarTodasAmostras();
        visao.carregarAmostras(amostras);

        List<Laudo> laudos = laudoRepositorio.listar();

        // Mostra os laudos mais recentes primeirs e se a data for igual vem o maior ID
        Comparator<Laudo> ordemDosLaudos = (laudo1, laudo2) -> {
            int comparacaoDasDatas = laudo2.getData().compareTo(laudo1.getData());

            if (comparacaoDasDatas != 0) {
                return comparacaoDasDatas;
            }

            return Integer.compare(laudo2.getId(), laudo1.getId());
        };

        Collections.sort(laudos, ordemDosLaudos);
        visao.atualizarTabela(laudos);

    } catch (AmostraException | DAOException e) {
        visao.apresentarMensagem(e.getMessage());
    }
}

   private void emitirLaudo() {
    try {
        Amostra amostraSelecionada = visao.getAmostraSelecionada();
        int codigoAmostra = amostraSelecionada == null
                ? 0
                : amostraSelecionada.getCodigo();
        // O ID do laudo começa em 0. O SQLite gera o ID definitivo ao salvar.
        model = new Laudo(
                0,
                codigoAmostra,
                visao.getExame(),
                visao.getResultado(),
                visao.getObservacoes(),
                LocalDate.now()
        );

        laudoRepositorio.salvar(model);

        visao.apresentarMensagem("Laudo emitido com sucesso!");
        visao.limparCampos();
        carregarDados();

    } catch (LaudoException | DAOException e) {
        visao.apresentarMensagem(e.getMessage());
    }
}

    private void visualizarLaudo() {
    Laudo laudoSelecionado = visao.getLaudoSelecionado();

    if (laudoSelecionado == null) {
        visao.apresentarMensagem("Selecione um laudo na tabela.");
        return;
    }

    try {
        List<Amostra> amostras = amostraRepositorio.buscarTodasAmostras();
        // guarda cada amostra pelo seu código para encontrar a amostra do laudo.
        Map<Integer, Amostra> amostrasPorCodigo = new HashMap<>();

        for (Amostra amostra : amostras) {
            amostrasPorCodigo.put(amostra.getCodigo(), amostra);
        }

        int codigoAmostra = laudoSelecionado.getCodigoAmostra();
        Amostra amostraDoLaudo = amostrasPorCodigo.get(codigoAmostra);

        visao.apresentarLaudo(laudoSelecionado, amostraDoLaudo);

    } catch (AmostraException e) {
        visao.apresentarMensagem(e.getMessage());
    }
}
}
