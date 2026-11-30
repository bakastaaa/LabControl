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
                + "data VARCHAR(10))";

        try (Connection conexao = Conexao.conectar();
             Statement comando = conexao.createStatement()) {

            comando.execute(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean registrar(ItemEstoque item,
            Movimentacao movimentacao)
            throws DAOException, EstoqueInsuficienteException {

        String sqlBuscar =
                "SELECT quantidade FROM item_estoque WHERE codigo=?";

        String sqlAtualizar =
                "UPDATE item_estoque SET quantidade=? WHERE codigo=?";

        String sqlInserir =
                "INSERT INTO movimentacao "
                + "(codigoItem, nomeItem, tipo, quantidade, "
                + "responsavel, motivo, data) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection conexao = null;

        try {

            conexao = Conexao.conectar();

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco.");
            }

            conexao.setAutoCommit(false);

            float saldo;

            // Buscar saldo atual

            try (PreparedStatement comando =
                    conexao.prepareStatement(sqlBuscar)) {

                comando.setInt(1, item.getCodigo());

                try (ResultSet resultado = comando.executeQuery()) {

                    if (!resultado.next()) {
                        throw new SQLException("Item não encontrado!");
                    }

                    saldo = resultado.getFloat("quantidade");
                }
            }

            float novoSaldo;

            if (movimentacao.getTipo().equals("Entrada")) {

                novoSaldo = saldo + movimentacao.getQuantidade();

            } else {

                if (movimentacao.getQuantidade() > saldo) {

                    throw new EstoqueInsuficienteException(
                            "Estoque insuficiente! Saldo atual: " + saldo);
                }

                novoSaldo = saldo - movimentacao.getQuantidade();
            }

            // Atualizar estoque

            try (PreparedStatement comando =
                    conexao.prepareStatement(sqlAtualizar)) {

                comando.setFloat(1, novoSaldo);
                comando.setInt(2, item.getCodigo());

                comando.executeUpdate();
            }

            // Inserir movimentação

            try (PreparedStatement comando =
                    conexao.prepareStatement(sqlInserir)) {

                comando.setInt(1, item.getCodigo());
                comando.setString(2, item.getNome());
                comando.setString(3, movimentacao.getTipo());
                comando.setInt(4, movimentacao.getQuantidade());
                comando.setString(5, movimentacao.getResponsavel());
                comando.setString(6, movimentacao.getMotivo());
                comando.setString(7,
                        movimentacao.getData().toString());

                comando.executeUpdate();
            }

            conexao.commit();

            return true;

        } catch (EstoqueInsuficienteException e) {

            rollback(conexao);
            throw e;

        } catch (Exception e) {

            rollback(conexao);

            throw new DAOException(
                    "Erro na movimentação: " + e.getMessage());

        } finally {

            try {
                if (conexao != null) {
                    conexao.setAutoCommit(true);
                    conexao.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private void rollback(Connection conexao) {

        try {
            if (conexao != null) {
                conexao.rollback();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Movimentacao> buscarHistorico()
            throws DAOException {

        List<Movimentacao> lista = new ArrayList<>();

        String sql = "SELECT * FROM movimentacao ORDER BY codigo DESC";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                Movimentacao m = new Movimentacao(
                        resultado.getInt("codigo"),
                        resultado.getInt("codigoItem"),
                        resultado.getString("nomeItem"),
                        resultado.getString("tipo"),
                        resultado.getInt("quantidade"),
                        resultado.getString("responsavel"),
                        resultado.getString("motivo"),
                        LocalDateTime.parse(resultado.getString("data"))
                );

                lista.add(m);
            }

            return lista;

        } catch (Exception e) {
            throw new DAOException(
                    "Erro ao buscar histórico: " + e.getMessage());
        }
    }

}
