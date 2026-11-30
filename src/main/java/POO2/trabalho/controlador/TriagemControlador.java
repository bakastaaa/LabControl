package POO2.trabalho.controlador;

import POO2.trabalho.exception.AmostraException;
import POO2.trabalho.model.Amostra;
import POO2.trabalho.repositorio.TriagemRepositorio;
import POO2.trabalho.visao.ManterTriagemView;
import java.util.List;

public class TriagemControlador {

    private ManterTriagemView visao;
    private TriagemRepositorio repositorio;

    public TriagemControlador(ManterTriagemView visao, TriagemRepositorio repositorio) {
        this.visao = visao;
        this.repositorio = repositorio;
    }

    // liga os botões e carrega a tabela pela primeira vez
    public void iniciar() {
        visao.addAcaoFiltrar(e -> acaoFiltrar());
        visao.addAcaoLimparFiltros(e -> acaoLimparFiltros());
        // quando a tela de triagem ganha foco, atualiza com as amostras recém-cadastradas
        visao.addAcaoAoAtivar(() -> atualizarTabela());
        atualizarTabela();
    }

    public void acaoFiltrar() {
        try {
            List<Amostra> resultado = buscarComFiltros();
            visao.atualizarTabela(resultado);

            if (resultado.isEmpty()) {
                visao.apresentarMensagem("Nenhuma amostra encontrada com esses filtros.");
            }
        } catch (AmostraException ex) {
            visao.apresentarMensagem(ex.getMessage());
        }
    }

    public void acaoLimparFiltros() {
        visao.limparFiltros();
        atualizarTabela(); // com os campos zerados, o filtro devolve todas as amostras
    }

    private void atualizarTabela() {
        try {
            visao.atualizarTabela(buscarComFiltros());
        } catch (AmostraException ex) {
            // Sem JOptionPane aqui de propósito: este método roda quando a janela
            // ganha foco, e fechar o diálogo reativaria a janela, repetindo o erro em loop.
            System.err.println(ex.getMessage());
        }
    }

    private List<Amostra> buscarComFiltros() throws AmostraException {
        return repositorio.filtrar(visao.getTriagem());
    }
}