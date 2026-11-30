package POO2.trabalho.controlador;

import POO2.trabalho.exception.AmostraException;
import POO2.trabalho.model.Amostra;
import POO2.trabalho.model.AmostraSanguineo;
import POO2.trabalho.model.AmostraTecido;
import POO2.trabalho.model.AmostraUrina;
import POO2.trabalho.repositorio.AmostraRepositorio;
import POO2.trabalho.visao.ManterAmostraView;
import java.util.List;

public class AmostraControlador {

    private ManterAmostraView visao;
    private AmostraRepositorio repositorio;

    public AmostraControlador(ManterAmostraView visao, AmostraRepositorio repositorio) {
        this.visao = visao;
        this.repositorio = repositorio;
    }

    public void addAcaoCadastrar() {
        visao.addAcaoCadastrar(e -> acaoCadastrarAmostra());
    }

    // opcional: chame na inicialização para carregar o que já está no banco
    public void carregarDados() {
        try {
            List<Amostra> todas = repositorio.buscarTodasAmostras();
            visao.atualizarTabela(todas);
            visao.atualizarPacientesNovos(todas);
        } catch (AmostraException ex) {
            visao.apresentarMensagem(ex.getMessage());
        }
    }

    public void acaoCadastrarAmostra() {
        try {
            String nomePaciente = visao.getNomePaciente();
            String data = visao.getData();
            String vencimento = visao.getVencimento();
            String urgencia = visao.getUrgencia();
            String tipoAmostra = visao.getTipoAmostra();

            Amostra a = criarAmostra(tipoAmostra, nomePaciente, data, vencimento, urgencia);

            repositorio.salvar(a); // o DAO já preenche o código em 'a'

            List<Amostra> todas = repositorio.buscarTodasAmostras();
            visao.atualizarTabela(todas);
            visao.atualizarConservacao(a);          // só a amostra nova
            visao.atualizarPacientesNovos(todas);   // HashSet sem repetição

            visao.apresentarMensagem("Amostra Cadastrada!");
            visao.LimparCampos();
        } catch (AmostraException ex) {
            visao.apresentarMensagem(ex.getMessage());
        }
    }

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
                throw new AmostraException("Tipo de amostra inválido!");
        }
    }
}