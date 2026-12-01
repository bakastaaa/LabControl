package POO2.trabalho.visao;

import POO2.trabalho.model.Amostra;
import POO2.trabalho.model.Laudo;
import java.awt.Component;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class ManterLaudosView extends javax.swing.JFrame {

 private List<Laudo> laudosExibidos = new ArrayList<>();

    public ManterLaudosView() {
        initComponents();
      
     
    }

    public void apresentarTela() {
        setVisible(true);
    }

  

    public Amostra getAmostraSelecionada() {
        return (Amostra) cbAmostra.getSelectedItem();
    }

    public String getExame() {
        return txtExame.getText().trim();
    }

    public String getResultado() {
        return txtResultado.getText().trim();
    }

    public String getObservacoes() {
        return txtObservacoes.getText().trim();
    }

    public Laudo getLaudoSelecionado() {
        int linha = tabelaLaudos.getSelectedRow();
        if (linha < 0) {
            return null;
        }
        return laudosExibidos.get(tabelaLaudos.convertRowIndexToModel(linha));
    }

    public void carregarAmostras(List<Amostra> amostras) {
        cbAmostra.removeAllItems();
        for (Amostra a : amostras) {
            cbAmostra.addItem(a);
        }
    }

   public void atualizarTabela(List<Laudo> laudos) {
       // Guarda os laudos completos na mesma ordem das linhas da tabela.
    laudosExibidos = new ArrayList<>(laudos);

    DefaultTableModel modelo = (DefaultTableModel) tabelaLaudos.getModel();
    modelo.setRowCount(0);

    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    for (Laudo laudo : laudosExibidos) {
        modelo.addRow(new Object[]{
            laudo.getId(),
            laudo.getCodigoAmostra(),
            laudo.getExame(),
            laudo.getResultado(),
            laudo.getData().format(formato)
        });
    }
}

    public void limparCampos() {
        txtExame.setText("");
        txtResultado.setText("");
        txtObservacoes.setText("");
        cbAmostra.setSelectedIndex(-1);
    }

    public void apresentarMensagem(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem);
    }

    public void apresentarLaudo(Laudo laudo, Amostra amostra) {
    String paciente = amostra == null ? "Não localizado" : amostra.getNomePaciente();
    String tipoAmostra = amostra == null ? "Não localizado" : amostra.getTipoAmostra();
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    String texto = "LABCONTROL - LAUDO\n\n"
            + "Código: " + laudo.getId() + "\n"
            + "Amostra: " + laudo.getCodigoAmostra() + "\n"
            + "Paciente: " + paciente + "\n"
            + "Tipo da amostra: " + tipoAmostra + "\n"
            + "Exame: " + laudo.getExame() + "\n"
            + "Resultado: " + laudo.getResultado() + "\n"
            + "Data: " + laudo.getData().format(formato) + "\n\n"
            + "Observações:\n" + laudo.getObservacoes();

    JOptionPane.showMessageDialog(
            this,
            texto,
            "Visualizar Laudo",
            JOptionPane.INFORMATION_MESSAGE
    );
}

    public void adicionarAcaoBtnGerarLaudo(ActionListener acao) {
    btnSalvar.addActionListener(acao);
}

public void adicionarAcaoBtnVisualizarLaudo(ActionListener acao) {
    btnVisualizar.addActionListener(acao);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        cbAmostra = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtExame = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtResultado = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtObservacoes = new javax.swing.JTextField();
        btnSalvar = new javax.swing.JButton();
        btnVisualizar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelaLaudos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("LabControl - Consulta e Emissão de Laudos");

        jLabel1.setText("Amostra:");

        jLabel2.setText("Tipo de exame:");

        jLabel3.setText("Resultado:");

        jLabel4.setText("Observações:");

        btnSalvar.setText("Gerar Laudo");

        btnVisualizar.setText("Visualizar Laudo");

        tabelaLaudos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Amostra", "Exame", "Resultado", "Data"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tabelaLaudos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cbAmostra, 0, 250, Short.MAX_VALUE)
                            .addComponent(txtExame)
                            .addComponent(txtResultado)
                            .addComponent(txtObservacoes)))
                    .addComponent(btnSalvar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
                    .addComponent(btnVisualizar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(cbAmostra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtExame, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtResultado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtObservacoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(btnSalvar))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, 0)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnVisualizar)))
                .addGap(20, 20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnVisualizar;
    private javax.swing.JComboBox<Amostra> cbAmostra;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tabelaLaudos;
    private javax.swing.JTextField txtExame;
    private javax.swing.JTextField txtObservacoes;
    private javax.swing.JTextField txtResultado;
    // End of variables declaration//GEN-END:variables
}
