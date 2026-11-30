/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO2.trabalho.DAO;



import POO2.trabalho.conexao.Conexao;
import POO2.trabalho.exception.DAOException;
import POO2.trabalho.model.*;
import POO2.trabalho.repositorio.ItemEstoqueRepositorio;

import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class ItemEstoqueDAO implements ItemEstoqueRepositorio {

    public ItemEstoqueDAO() {
        criarTabela();
    }

    private void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS item_estoque ("
                + "codigo INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome VARCHAR(100), fabricante VARCHAR(100), lote VARCHAR(100) UNIQUE,"
                + "validade VARCHAR(10), quantidade INTEGER, unidade VARCHAR(10),"
                + "estoqueMinimo INTEGER, local VARCHAR(100), categoria VARCHAR(50),"
                + "tipo VARCHAR(100))";

        try (Connection conexao = Conexao.conectar();
             Statement comando = conexao.createStatement()) {

            comando.execute(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean salvar(ItemEstoque item) throws DAOException {

        String sql = "INSERT INTO item_estoque "
                + "(nome, fabricante, lote, validade, quantidade, "
                + "unidade, estoqueMinimo, local, categoria, tipo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, item.getNome());
            comando.setString(2, item.getFabricante());
            comando.setString(3, item.getLote());
            comando.setString(4, item.getValidade().toString());
            comando.setFloat(5, item.getQuantidade());
            comando.setString(6, item.getUnidade());
            comando.setFloat(7, item.getEstoqueMinimo());
            comando.setString(8, item.getLocal());
            comando.setString(9, item.getCategoria());

            if (item instanceof Reagentes) {
                comando.setString(10, "Reagente");
            } else {
                comando.setString(10, "Insumo");
            }

            comando.executeUpdate();
            return true;

        } catch (Exception e) {
            throw new DAOException("Erro ao salvar: " + e.getMessage());
        }
    }

    @Override
    public boolean atualizar(ItemEstoque item) throws DAOException {

        String sql = "UPDATE item_estoque SET nome=?, fabricante=?, "
                + "validade=?, quantidade=?, unidade=?, estoqueMinimo=?, "
                + "local=?, categoria=? WHERE lote=?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, item.getNome());
            comando.setString(2, item.getFabricante());
            comando.setString(3, item.getValidade().toString());
            comando.setFloat(4, item.getQuantidade());
            comando.setString(5, item.getUnidade());
            comando.setFloat(6, item.getEstoqueMinimo());
            comando.setString(7, item.getLocal());
            comando.setString(8, item.getCategoria());
            comando.setString(9, item.getLote());

            return comando.executeUpdate() > 0;

        } catch (Exception e) {
            throw new DAOException("Erro ao atualizar: " + e.getMessage());
        }
    }

    @Override
    public boolean excluir(String lote) throws DAOException {

        String sql = "DELETE FROM item_estoque WHERE lote=?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, lote);
            return comando.executeUpdate() > 0;

        } catch (Exception e) {
            throw new DAOException("Erro ao excluir: " + e.getMessage());
        }
    }

    @Override
    public List<ItemEstoque> buscarTodos() throws DAOException {

        List<ItemEstoque> lista = new ArrayList<>();

        String sql = "SELECT * FROM item_estoque";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                int codigo = resultado.getInt("codigo");
                String nome = resultado.getString("nome");
                String fabricante = resultado.getString("fabricante");
                String lote = resultado.getString("lote");
                LocalDate validade =
                        LocalDate.parse(resultado.getString("validade"));
                float quantidade = resultado.getFloat("quantidade");
                String unidade = resultado.getString("unidade");
                float minimo = resultado.getFloat("estoqueMinimo");
                String local = resultado.getString("local");
                String categoria = resultado.getString("categoria");
                String tipo = resultado.getString("tipo");

                ItemEstoque item;

                if (tipo.equals("Reagente")) {
                    item = new Reagentes(codigo, nome, fabricante,
                            lote, validade, quantidade, unidade,
                            minimo, local, categoria);
                } else {
                    item = new Insumo(codigo, nome, fabricante,
                            lote, validade, quantidade, unidade,
                            minimo, local, categoria);
                }

                lista.add(item);
            }

            Collections.sort(lista);
            return lista;

        } catch (Exception e) {
            throw new DAOException("Erro ao buscar produtos: " + e.getMessage());
        }
    }

    @Override
    public Set<String> buscarLotes() throws DAOException {

        Set<String> lotes = new HashSet<>();

        String sql = "SELECT lote FROM item_estoque";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                lotes.add(resultado.getString("lote"));
            }

            return lotes;

        } catch (Exception e) {
            throw new DAOException("Erro ao buscar lotes: " + e.getMessage());
        }
    }

}
