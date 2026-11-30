package POO2.trabalho.visao;

import POO2.trabalho.DAO.AmostraDAO;
import POO2.trabalho.DAO.EquipamentoDAO;
import POO2.trabalho.DAO.ItemEstoqueDAO;
import POO2.trabalho.DAO.LaudoDAO;
import POO2.trabalho.DAO.MovimentacaoDAO;
import POO2.trabalho.DAO.TriagemDAO;
import POO2.trabalho.controlador.AmostraControlador;
import POO2.trabalho.controlador.EquipamentoControlador;
import POO2.trabalho.controlador.EstoqueControlador;
import POO2.trabalho.controlador.LaudoControlador;
import POO2.trabalho.controlador.MovimentacaoControlador;
import POO2.trabalho.controlador.TriagemControlador;
import POO2.trabalho.exception.DAOException;
import POO2.trabalho.repositorio.ItemEstoqueRepositorio;
import javax.swing.JOptionPane;

public class TelaInicial extends javax.swing.JFrame {

    private final AmostraDAO amostras = new AmostraDAO();

    public TelaInicial() {
        initComponents();
        setLocationRelativeTo(null);
        adicionarAcoesBotoes();
    }

    private void adicionarAcoesBotoes() {
        btnAmostras.addActionListener(e -> abrirAmostras());
        btnTriagem.addActionListener(e -> abrirTriagem());
        btnReagentes.addActionListener(e -> abrirReagentes());
        btnEstoque.addActionListener(e -> abrirEstoque());
        btnEquipamentos.addActionListener(e -> abrirEquipamentos());
        btnLaudos.addActionListener(e -> abrirLaudos());
    }

    private void abrirAmostras() {
        ManterAmostraView tela = new ManterAmostraView();
        AmostraControlador ctl = new AmostraControlador(tela, amostras);
        ctl.addAcaoCadastrar();
        ctl.carregarDados(); // preenche a tabela e os pacientes com o que já está no banco
        tela.setLocationRelativeTo(this);
        tela.ApresentarTela();
    }

    private void abrirTriagem() {
        ManterTriagemView tela = new ManterTriagemView();
        new TriagemControlador(tela, new TriagemDAO(amostras)).iniciar();
        tela.setLocationRelativeTo(this);
        tela.ApresentarTela();
    }

    private void abrirReagentes() {
        CadastrarReagenteVisao tela = new CadastrarReagenteVisao();
        tela.setLocationRelativeTo(this);
        ItemEstoqueRepositorio repositorio = new ItemEstoqueDAO();
        new EstoqueControlador(tela, repositorio);
    }

    private void abrirEstoque() {
        MovimentacaoEstoqueVisao tela = new MovimentacaoEstoqueVisao();
        tela.setLocationRelativeTo(this);
        new MovimentacaoControlador(tela, new ItemEstoqueDAO(), new MovimentacaoDAO());
    }

    private void abrirEquipamentos() {
        try {
            ManterEquipamentosView tela = new ManterEquipamentosView();
            tela.setLocationRelativeTo(this);
            new EquipamentoControlador(tela, new EquipamentoDAO());
            tela.setVisible(true);
        } catch (DAOException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void abrirLaudos() {
        try {
            ManterLaudosView tela = new ManterLaudosView();
            tela.setLocationRelativeTo(this);
            new LaudoControlador(tela, amostras, new LaudoDAO());
            tela.setVisible(true);
        } catch (DAOException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        btnAmostras = new javax.swing.JButton();
        btnTriagem = new javax.swing.JButton();
        btnReagentes = new javax.swing.JButton();
        btnEstoque = new javax.swing.JButton();
        btnEquipamentos = new javax.swing.JButton();
        btnLaudos = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LabControl - Gestão de Laboratório");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("LabControl");

        btnAmostras.setText("1. Cadastro de amostras");

        btnTriagem.setText("2. Gestão / triagem de amostras");

        btnReagentes.setText("3. Reagentes e insumos");

        btnEstoque.setText("4. Movimentação de estoque");

        btnEquipamentos.setText("5. Cadastro de equipamentos");

        btnLaudos.setText("6. Consulta e emissão de laudos");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAmostras, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnReagentes, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEquipamentos, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnTriagem, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnLaudos, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblTitulo)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAmostras, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTriagem, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnReagentes, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEquipamentos, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLaudos, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(54, 54, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAmostras;
    private javax.swing.JButton btnEquipamentos;
    private javax.swing.JButton btnEstoque;
    private javax.swing.JButton btnLaudos;
    private javax.swing.JButton btnReagentes;
    private javax.swing.JButton btnTriagem;
    private javax.swing.JLabel lblTitulo;
    // End of variables declaration//GEN-END:variables
}
