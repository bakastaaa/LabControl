/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO2.trabalho.controlador;


import POO2.trabalho.visao.CadastrarReagenteVisao;
import POO2.trabalho.model.*;
import POO2.trabalho.exception.*;
import POO2.trabalho.repositorio.ItemEstoqueRepositorio;

import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.stream.Collectors;

import javax.swing.event.*;

public class EstoqueControlador {

    private CadastrarReagenteVisao visao;
    private ItemEstoqueRepositorio repositorio;
    private List<ItemEstoque> lista;
    private Set<String> lotes;

    public EstoqueControlador(CadastrarReagenteVisao visao,
            ItemEstoqueRepositorio repositorio) {

        this.visao = visao;
        this.repositorio = repositorio;

        adicionarAcoes();
        atualizarTabela();

        visao.apresentarTela();
    }

    private void adicionarAcoes() {

        visao.addAcaoCadastrar(e -> cadastrar());
        visao.addAcaoAtualizar(e -> atualizar());
        visao.addAcaoExcluir(e -> excluir());
        visao.addAcaoLimpar(e -> visao.limparCampos());

        // Busca usando DocumentListener
        visao.addBusca(new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                buscar();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                buscar();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                buscar();
            }
        });

        // Seleção da tabela
        visao.addSelecaoTabela(e -> {
            if (!e.getValueIsAdjusting()) {
                visao.getLoteSelecionado();
            }
        });

        // Validação ao sair do campo de validade
        visao.addFocusValidade(new FocusAdapter() {

            @Override
            public void focusLost(FocusEvent e) {
                try {
                    converterData(visao.getValidade());
                } catch (Exception ex) {
                    visao.apresentarMensagem("Data inválida!");
                }
            }
        });
    }

    private LocalDate converterData(String data)
            throws ParseException {

        SimpleDateFormat formato =
                new SimpleDateFormat("dd/MM/yyyy");

        formato.setLenient(false);

        Date dataConvertida = formato.parse(data);

        return dataConvertida.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
    }

    private ItemEstoque criarItem() throws ValidacaoException, ParseException {

        try {

            String nome = visao.getNome();
            String fabricante = visao.getFabricante();
            String lote = visao.getLote();

            LocalDate validade = converterData(visao.getValidade());

            float quantidade = visao.getQuantidade();
            String unidade = visao.getUnidade();
            float minimo = visao.getEstoqueMinimo();
            String local = visao.getLocal();
            String categoria = visao.getTipoCategoria();

            if (nome.isEmpty() || fabricante.isEmpty()
                    || lote.isEmpty() || unidade.isEmpty()
                    || local.isEmpty()) {

                throw new ValidacaoException(
                        "Preencha todos os campos!");
            }

            if (validade.isBefore(LocalDate.now())) {
                throw new ValidacaoException(
                        "A validade não pode estar vencida!");
            }

            if (quantidade < 0 || minimo < 0) {
                throw new ValidacaoException(
                        "Quantidade não pode ser negativa!");
            }

            if (visao.getCategoria().equals("Reagente")) {

                return new Reagentes(0, nome, fabricante, lote,
                        validade, quantidade, unidade, minimo,
                        local, categoria);

            } else {

                return new Insumo(0, nome, fabricante, lote,
                        validade, quantidade, unidade, minimo,
                        local, categoria);
            }

        } catch (NumberFormatException e) {
            throw new ValidacaoException(
                    "Quantidade ou estoque mínimo inválido!");
        }
    }

    private void cadastrar() {

        try {

            ItemEstoque item = criarItem();

            lotes = repositorio.buscarLotes();

            if (lotes.contains(item.getLote())) {
                throw new ValidacaoException(
                        "Este lote já está cadastrado!");
            }

            repositorio.salvar(item);

            atualizarTabela();

            visao.apresentarMensagem(
                    "Cadastro realizado com sucesso!");

            visao.limparCampos();

        } catch (ValidacaoException | ParseException | DAOException e) {
            visao.apresentarMensagem(e.getMessage());
        }
    }

    private void atualizar() {

        try {

            String lote = visao.getLoteSelecionado();

            if (lote == null) {
                throw new ValidacaoException(
                        "Selecione um item na tabela!");
            }

            ItemEstoque item = criarItem();

            // O lote é imutável e não pode ser alterado.
            if (!lote.equals(item.getLote())) {
                throw new ValidacaoException(
                        "O lote não pode ser alterado!");
            }

            repositorio.atualizar(item);

            atualizarTabela();

            visao.apresentarMensagem(
                    "Atualização realizada!");

            visao.limparCampos();

        } catch (ValidacaoException | ParseException | DAOException e) {
            visao.apresentarMensagem(e.getMessage());
        }
    }

    private void excluir() {

        try {

            String lote = visao.getLoteSelecionado();

            if (lote == null) {
                throw new ValidacaoException(
                        "Selecione um item para excluir!");
            }

            repositorio.excluir(lote);

            atualizarTabela();

            visao.apresentarMensagem(
                    "Item excluído com sucesso!");

            visao.limparCampos();

        } catch (ValidacaoException | DAOException e) {
            visao.apresentarMensagem(e.getMessage());
        }
    }

    private void atualizarTabela() {

        try {

            lista = repositorio.buscarTodos();

            Collections.sort(lista);

            visao.atualizarTabela(lista);

        } catch (DAOException e) {
            visao.apresentarMensagem(e.getMessage());
        }
    }

    private void buscar() {

        try {

            String txt = visao.getBusca().toLowerCase();

            lista = repositorio.buscarTodos();

            List<ItemEstoque> filtrados = lista.stream()
                    .filter(i -> i.getNome()
                    .toLowerCase().contains(txt))
                    .collect(Collectors.toList());

            Collections.sort(filtrados);

            visao.atualizarTabela(filtrados);

        } catch (DAOException e) {
            visao.apresentarMensagem(e.getMessage());
        }
    }

}

