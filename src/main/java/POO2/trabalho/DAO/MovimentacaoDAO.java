/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO2.trabalho.DAO;

import POO2.trabalho.conexao.Conexao;
import POO2.trabalho.model.ItemEstoque;
import POO2.trabalho.model.Movimentacao;
import POO2.trabalho.exception.DAOException;
import POO2.trabalho.exception.EstoqueInsuficienteException;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MovimentacaoDAO {

    public MovimentacaoDAO() {
        criarTabela();
    }

    private void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS movimentacao ("
                + "codigo INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "codigoItem INTEGER,"
                + "nomeItem VARCHAR(100),"
                + "tipo VARCHAR(50),"
                + "quantidade INTEGER,"
                + "responsavel VARCHAR(50),"
                + "motivo VARCHAR(100),"
                + "data VARCHAR(30))";

        try (Connection conexao = Conexao.conectar();
             Statement comando = conexao.createStatement()) {

            comando.execute(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean registrar(ItemEstoque item, Movimentacao movimentacao)
            throws DAOException, EstoqueInsuficienteException {

        try (Connection conexao = Conexao.conectar()) {

            float saldo = buscarSaldo(conexao, item.getCodigo());
            float quantidade = movimentacao.getQuantidade();

            if (movimentacao.getTipo().equals("Entrada")) {
                saldo = saldo + quantidade;
            } else {
                if (quantidade > saldo) {
                    throw new EstoqueInsuficienteException(
                            "Estoque insuficiente! Saldo atual: " + saldo);
                }
                saldo = saldo - quantidade;
            }

            atualizarSaldo(conexao, item.getCodigo(), saldo);
            inserir(conexao, item, movimentacao);
            return true;

        } catch (EstoqueInsuficienteException e) {
            throw e;
        } catch (Exception e) {
            throw new DAOException("Erro na movimentação: " + e.getMessage());
        }
    }

    private float buscarSaldo(Connection conexao, int codigoItem)
            throws SQLException {

        String sql = "SELECT quantidade FROM item_estoque WHERE codigo=?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, codigoItem);
            ResultSet resultado = comando.executeQuery();

            if (!resultado.next()) {
                throw new SQLException("Item não encontrado!");
            }
            return resultado.getFloat("quantidade");
        }
    }

    private void atualizarSaldo(Connection conexao, int codigoItem, float saldo)
            throws SQLException {

        String sql = "UPDATE item_estoque SET quantidade=? WHERE codigo=?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setFloat(1, saldo);
            comando.setInt(2, codigoItem);
            comando.executeUpdate();
        }
    }

    private void inserir(Connection conexao, ItemEstoque item,
            Movimentacao movimentacao) throws SQLException {

        String sql = "INSERT INTO movimentacao "
                + "(codigoItem, nomeItem, tipo, quantidade, "
                + "responsavel, motivo, data) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, item.getCodigo());
            comando.setString(2, item.getNome());
            comando.setString(3, movimentacao.getTipo());
            comando.setInt(4, movimentacao.getQuantidade());
            comando.setString(5, movimentacao.getResponsavel());
            comando.setString(6, movimentacao.getMotivo());
            comando.setString(7, movimentacao.getData().toString());
            comando.executeUpdate();
        }
    }

    public List<Movimentacao> buscarHistorico() throws DAOException {

        List<Movimentacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM movimentacao ORDER BY codigo DESC";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                lista.add(new Movimentacao(
                        resultado.getInt("codigo"),
                        resultado.getInt("codigoItem"),
                        resultado.getString("nomeItem"),
                        resultado.getString("tipo"),
                        resultado.getInt("quantidade"),
                        resultado.getString("responsavel"),
                        resultado.getString("motivo"),
                        LocalDateTime.parse(resultado.getString("data"))
                ));
            }
            return lista;

        } catch (Exception e) {
            throw new DAOException("Erro ao buscar histórico: " + e.getMessage());
        }
    }
}