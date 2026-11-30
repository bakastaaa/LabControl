package POO2.trabalho.DAO;

import POO2.trabalho.conexao.Conexao;
import POO2.trabalho.exception.DAOException;
import POO2.trabalho.exception.EquipamentosException;
import POO2.trabalho.model.Equipamento;
import POO2.trabalho.model.Autoclave;
import POO2.trabalho.model.Centrifuga;
import POO2.trabalho.model.Microscopio;
import POO2.trabalho.repositorio.EquipamentoRepositorio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EquipamentoDAO implements EquipamentoRepositorio {

    public EquipamentoDAO() throws DAOException {
        criarTabela();
    }

    private void criarTabela() throws DAOException {
        String sql = "CREATE TABLE IF NOT EXISTS equipamento ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "patrimonio TEXT NOT NULL UNIQUE,"
                + "nome TEXT NOT NULL,"
                + "fabricante TEXT NOT NULL,"
                + "tipo TEXT NOT NULL,"
                + "status TEXT NOT NULL)";

        try (Connection conexao = Conexao.conectar();
             Statement comando = conexao.createStatement()) {
            comando.execute(sql);
        } catch (SQLException e) {
            throw new DAOException("Erro ao criar tabela de equipamentos: " + e.getMessage());
        }
    }

    @Override
    public boolean salvar(Equipamento equipamento) throws DAOException {
        String sql = "INSERT INTO equipamento (patrimonio, nome, fabricante, tipo, status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            comando.setString(1, equipamento.getPatrimonio());
            comando.setString(2, equipamento.getNome());
            comando.setString(3, equipamento.getFabricante());
            comando.setString(4, equipamento.getTipo());
            comando.setString(5, equipamento.getStatus());
            comando.executeUpdate();

            try (ResultSet chavesGeradas = comando.getGeneratedKeys()) {
                if (chavesGeradas.next()) equipamento.setId(chavesGeradas.getInt(1));
            }
            return true;

        } catch (SQLException e) {
            throw new DAOException("Erro ao salvar equipamento: " + e.getMessage());
        }
    }

    @Override
public List<Equipamento> listar() throws DAOException {
    List<Equipamento> equipamentos = new ArrayList<>();
    String sql = "SELECT * FROM equipamento";

    try (Connection conexao = Conexao.conectar();
         PreparedStatement comando = conexao.prepareStatement(sql);
         ResultSet resultado = comando.executeQuery()) {

        while (resultado.next()) {
            int id = resultado.getInt("id");
            String tipo = resultado.getString("tipo");
            String patrimonio = resultado.getString("patrimonio");
            String nome = resultado.getString("nome");
            String fabricante = resultado.getString("fabricante");
            String status = resultado.getString("status");

            // O tipo gravado no banco indica qual subclasse recriar
            Equipamento equipamento = criarEquipamento(
                    id, tipo, patrimonio, nome, fabricante, status);

            equipamentos.add(equipamento);
        }

        return equipamentos;
    } catch (SQLException | EquipamentosException e) {
        throw new DAOException("Erro ao listar equipamentos: " + e.getMessage());
    }
}

private Equipamento criarEquipamento(int id, String tipo, String patrimonio,
                                     String nome, String fabricante, String status)
        throws EquipamentosException {
    switch (tipo) {
        case "Centrífuga":
            return new Centrifuga(id, patrimonio, nome, fabricante, status);
        case "Microscópio":
            return new Microscopio(id, patrimonio, nome, fabricante, status);
        case "Autoclave":
            return new Autoclave(id, patrimonio, nome, fabricante, status);
        default:
            throw new EquipamentosException("Tipo de equipamento inválido no banco: " + tipo);
    }
}
}
