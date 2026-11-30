package POO2.trabalho.DAO;

import POO2.trabalho.conexao.Conexao;
import POO2.trabalho.exception.AmostraException;
import POO2.trabalho.model.Amostra;
import POO2.trabalho.model.AmostraSanguineo;
import POO2.trabalho.model.AmostraTecido;
import POO2.trabalho.model.AmostraUrina;
import POO2.trabalho.repositorio.AmostraRepositorio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AmostraDAO implements AmostraRepositorio {

    public AmostraDAO() {
        criarTabela();
    }

    private void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS amostra ("
                + "codigo INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nomePaciente TEXT NOT NULL,"
                + "tipo TEXT NOT NULL,"
                + "data TEXT NOT NULL,"
                + "vencimento TEXT NOT NULL,"
                + "urgencia TEXT)";

        try (Connection conexao = Conexao.conectar();
             Statement comando = conexao.createStatement()) {

            comando.execute(sql);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean salvar(Amostra a) throws AmostraException {

        String sql = "INSERT INTO amostra "
                + "(nomePaciente, tipo, data, vencimento, urgencia) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            comando.setString(1, a.getNomePaciente());
            comando.setString(2, a.getTipoAmostra()); // "Urina", "Sanguíneo" ou "Tecido"
            comando.setString(3, a.getData());
            comando.setString(4, a.getVencimento());
            comando.setString(5, a.getUrgencia());

            comando.executeUpdate();

            // pega o código gerado pelo banco e coloca no objeto
            try (ResultSet chavesGeradas = comando.getGeneratedKeys()) {
                if (chavesGeradas.next()) {
                    a.setCodigo(chavesGeradas.getInt(1));
                }
            }

            return true;

        } catch (SQLException e) {
            throw new AmostraException("Erro ao salvar amostra: " + e.getMessage());
        }
    }

    @Override
    public List<Amostra> buscarTodasAmostras() throws AmostraException {

        List<Amostra> lista = new ArrayList<>();

        String sql = "SELECT * FROM amostra ORDER BY codigo";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                int codigo = resultado.getInt("codigo");
                String nomePaciente = resultado.getString("nomePaciente");
                String tipo = resultado.getString("tipo");
                String data = resultado.getString("data");
                String vencimento = resultado.getString("vencimento");
                String urgencia = resultado.getString("urgencia");

                Amostra a = criarAmostra(tipo, nomePaciente, data, vencimento, urgencia);
                a.setCodigo(codigo);

                lista.add(a);
            }

            return lista;

        } catch (SQLException e) {
            throw new AmostraException("Erro ao buscar amostras: " + e.getMessage());
        }
    }

    // escolhe a subclasse certa conforme o tipo gravado no banco
    private Amostra criarAmostra(String tipo, String nomePaciente, String data,
                                 String vencimento, String urgencia) throws AmostraException {
        switch (tipo) {
            case "Urina":
                return new AmostraUrina(nomePaciente, data, vencimento, urgencia);
            case "Sanguíneo":
                return new AmostraSanguineo(nomePaciente, data, vencimento, urgencia);
            case "Tecido":
                return new AmostraTecido(nomePaciente, data, vencimento, urgencia);
            default:
                throw new AmostraException("Tipo de amostra inválido no banco: " + tipo);
        }
    }
}