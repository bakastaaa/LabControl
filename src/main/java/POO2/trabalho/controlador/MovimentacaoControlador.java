/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO2.trabalho.controlador;


import POO2.trabalho.visao.MovimentacaoEstoqueVisao;
import POO2.trabalho.model.*;
import POO2.trabalho.DAO.*;
import POO2.trabalho.exception.*;

import java.awt.event.ActionEvent;
import java.time.LocalDateTime;
import java.util.*;
import javax.swing.Timer;

public class MovimentacaoControlador {

    private MovimentacaoEstoqueVisao visao;

    private ItemEstoqueDAO itemDAO;
    private MovimentacaoDAO movimentacaoDAO;

    private List<ItemEstoque> itens;

    private List<Movimentacao> historico;

    // Histórico separado por item
    private Map<String, List<Movimentacao>> historicoPorItem =
            new HashMap<>();

    // Consumo total de cada item
    private Map<ItemEstoque, Integer> consumoTotal =
            new HashMap<>();

    // Constantes
    public static final int NIVEL_NORMAL = 0;
    public static final int NIVEL_ATENCAO = 1;
    public static final int NIVEL_VENCIDO = 2;

    public static final java.awt.Color COR_NORMAL =
            java.awt.Color.WHITE;

    public static final java.awt.Color COR_ATENCAO =
            java.awt.Color.YELLOW;

    public static final java.awt.Color COR_VENCIDO =
            java.awt.Color.RED;

    private Timer timer;
    

    public MovimentacaoControlador(MovimentacaoEstoqueVisao visao,
            ItemEstoqueDAO itemDAO,
            MovimentacaoDAO movimentacaoDAO) {

        this.visao = visao;
        this.itemDAO = itemDAO;
        this.movimentacaoDAO = movimentacaoDAO;

        adicionarListeners();

        carregarItens();
        carregarHistorico();

        // Timer atualiza os alertas a cada 30 segundos

        timer = new Timer(30000, e -> atualizarAlertas());

        timer.start();

        atualizarAlertas();

        visao.apresentarTela();
    }

    private void adicionarListeners() {
        
        visao.addAcaoRegistrar(e -> registrarMovimentacao());

        visao.addAcaoAtualizar(e -> atualizarTela());

    }

    private void carregarItens() {

        try {

            itens = itemDAO.buscarTodos();

            Collections.sort(itens);

            visao.carregarItens(itens);

        } catch (Exception e) {
            visao.apresentarMensagem(e.getMessage());
        }
    }

    private void carregarHistorico() {

        try {

            historico = movimentacaoDAO.buscarHistorico();

            historicoPorItem.clear();
            consumoTotal.clear();

            // Separar histórico por item

            historico.forEach(m -> {

                String nome = m.getNomeItem();

                historicoPorItem.putIfAbsent(
                        nome, new ArrayList<>());

                historicoPorItem.get(nome).add(m);

                // Somar somente saídas e descartes

                if (!m.getTipo().equals("Entrada")) {

                    ItemEstoque item = buscarItem(m.getCodigoItem());

                    if (item != null) {

                        int total = consumoTotal.getOrDefault(item, 0);

                        consumoTotal.put(
                                item, total + m.getQuantidade());
                    }
                }
            });

            visao.atualizarHistorico(historico);

        } catch (Exception e) {
            visao.apresentarMensagem(e.getMessage());
        }
    }

    private ItemEstoque buscarItem(int codigo) {

        for (ItemEstoque item : itens) {

            if (item.getCodigo() == codigo) {
                return item;
            }
        }

        return null;
    }

    private void registrarMovimentacao() {

        try {

            ItemEstoque item = visao.getItemSelecionado();

            if (item == null) {
                throw new ValidacaoException(
                        "Selecione um item!");
            }

            int quantidade = visao.getQuantidade();

            String tipo = visao.getTipo();

            String responsavel = visao.getResponsavel();

            String motivo = visao.getMotivo();

            if (quantidade <= 0) {
                throw new ValidacaoException(
                        "Quantidade inválida!");
            }

            if (responsavel.trim().isEmpty()) {
                throw new ValidacaoException(
                        "Informe o responsável!");
            }

            if (motivo.trim().isEmpty()) {
                throw new ValidacaoException(
                        "Informe o motivo!");
            }

            Movimentacao movimentacao = new Movimentacao(
                    0,
                    item.getCodigo(),
                    item.getNome(),
                    tipo,
                    quantidade,
                    responsavel,
                    motivo,
                    LocalDateTime.now()
            );

            movimentacaoDAO.registrar(item, movimentacao);

            visao.apresentarMensagem(
                    "Movimentação realizada com sucesso!");

            visao.limparCampos();

            atualizarTela();

        } catch (EstoqueInsuficienteException e) {

            visao.apresentarMensagem(e.getMessage());

        } catch (ValidacaoException | DAOException e) {

            visao.apresentarMensagem(e.getMessage());

        } finally {

            // Atualiza as informações após a operação

            carregarItens();
            carregarHistorico();
            atualizarAlertas();
        }
    }

    private void atualizarTela() {

        carregarItens();
        carregarHistorico();
        atualizarAlertas();
    }

    private void atualizarAlertas() {

        if (itens == null) {
            return;
        }

        try {

            itens = itemDAO.buscarTodos();

            Collections.sort(itens);

            visao.atualizarAlertas(itens);

        } catch (Exception e) {
            visao.apresentarMensagem(e.getMessage());
        }
    }



    

}


