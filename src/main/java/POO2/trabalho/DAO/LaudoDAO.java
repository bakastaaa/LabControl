package POO2.trabalho.DAO;

import POO2.trabalho.conexao.Conexao;
import POO2.trabalho.exception.DAOException;
import POO2.trabalho.exception.LaudoException;
import POO2.trabalho.model.Laudo;
import POO2.trabalho.repositorio.LaudoRepositorio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LaudoDAO implements LaudoRepositorio {

    public LaudoDAO() throws DAOException {
        criarTabela();
    }

    private void criarTabela() throws DAOException {
        String sql = "CREATE TABLE IF NOT EXISTS laudo ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "amostra_codigo INTEGER NOT NULL,"
                + "exame TEXT NOT NULL,"
                + "resultado TEXT NOT NULL,"
                + "observacoes TEXT,"
                + "data TEXT NOT NULL,"
                + "FOREIGN KEY(amostra_codigo) REFERENCES amostra(codigo))";

        try (Connection conexao = Conexao.conectar();
             Statement comando = conexao.createStatement()) {
            comando.execute(sql);
        } catch (SQLException e) {
            throw new DAOException("Erro ao criar tabela de laudos: " + e.getMessage());
        }
    }

    @Override
    public boolean salvar(Laudo laudo) throws DAOException {
        String sql = "INSERT INTO laudo (amostra_codigo, exame, resultado, observacoes, data) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            comando.setInt(1, laudo.getCodigoAmostra());
            comando.setString(2, laudo.getExame());
            comando.setString(3, laudo.getResultado());
            comando.setString(4, laudo.getObservacoes());
            comando.setString(5, laudo.getData().toString());
            comando.executeUpdate();

            try (ResultSet chavesGeradas = comando.getGeneratedKeys()) {
                if (chavesGeradas.next()) {
                    laudo.setId(chavesGeradas.getInt(1));
                }
            }

            return true;

        } catch (SQLException e) {
            throw new DAOException("Erro ao salvar laudo: " + e.getMessage());
        }
    }

    @Override
    public List<Laudo> listar() throws DAOException {
        List<Laudo> laudos = new ArrayList<>();
        String sql = "SELECT * FROM laudo";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                Laudo laudo = new Laudo(
                        resultado.getInt("id"),
                        resultado.getInt("amostra_codigo"),
                        resultado.getString("exame"),
                        resultado.getString("resultado"),
                        resultado.getString("observacoes"),
                        LocalDate.parse(resultado.getString("data"))
                );

                laudos.add(laudo);
            }

            return laudos;

        } catch (SQLException | LaudoException e) {
            throw new DAOException("Erro ao listar laudos: " + e.getMessage());
        }
    }
}