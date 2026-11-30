
package POO2.trabalho.visao;

import POO2.trabalho.exception.AmostraException;
import POO2.trabalho.model.Amostra;
import java.awt.event.ActionListener;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ManterAmostraView extends javax.swing.JFrame {
   
    private DefaultTableModel modeloTabela;

    
    public ManterAmostraView() {
        initComponents();
        configurarTabela();
    }
    
private void configurarTabela() {
        // tabela não editável
        modeloTabela = new DefaultTableModel(
                new Object[]{"Código", "Paciente", "Tipo", "Data", "Vencimento", "Urgência"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tbAmostras.setModel(modeloTabela);
        taConservacao.setEditable(false);
        taPacientesNovos.setEditable(false);
    }

    public String getNomePaciente() throws AmostraException {
        if (tfNomePaciente.getText().isBlank()) {
            throw new AmostraException("Preencha o nome do paciente!");
        }
        return tfNomePaciente.getText();
    }

    public String getData() throws AmostraException {
        if (tfDataAmostra.getText().isBlank()) {
            throw new AmostraException("Preencha a data da amostra!");
        }
        return tfDataAmostra.getText();
    }

    public String getVencimento() throws AmostraException {
        if (tfVencimento.getText().isBlank()) {
            throw new AmostraException("Preencha o vencimento da amostra!");
        }
        return tfVencimento.getText();
    }

    public String getTipoAmostra() {
        return cbTipoAmostra.getSelectedItem().toString();
    }

    public String getUrgencia() {
        return cbUrgencia.getSelectedItem().toString();
    }

    public void apresentarMensagem(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem);
    }

    // preenche a JTable com todas as amostras
    public void atualizarTabela(List<Amostra> amostras) {
        modeloTabela.setRowCount(0);
        for (Amostra a : amostras) {
            modeloTabela.addRow(new Object[]{
                a.getCodigo(),
                a.getNomePaciente(),
                a.getTipoAmostra(),
                a.getData(),
                a.getVencimento(),
                a.getUrgencia()
            });
        }
    }

    // mostra a conservação SOMENTE da amostra recém-cadastrada (polimorfismo)
    public void atualizarConservacao(Amostra nova) {
        taConservacao.setText("Amostra " + nova.getCodigo()
                + " (" + nova.getTipoAmostra() + "):\n"
                + nova.getCondicaoConservacao());
    }

    // HashSet para não repetir pacientes
    public void atualizarPacientesNovos(List<Amostra> amostras) {
        Set<String> pacientes = new LinkedHashSet<>();
        for (Amostra a : amostras) {
            pacientes.add(a.getNomePaciente());
        }
        taPacientesNovos.setText("");
        for (String p : pacientes) {
            taPacientesNovos.append(p + "\n");
        }
    }

    public void addAcaoCadastrar(ActionListener acao) {
        btCadastrarAmostra.addActionListener(acao);
    }

    public void ApresentarTela() {
        setVisible(true);
    }

    public void LimparCampos() {
        tfNomePaciente.setText("");
        tfDataAmostra.setText("");
        tfVencimento.setText("");
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        tfNomePaciente = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cbTipoAmostra = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        tfDataAmostra = new javax.swing.JTextField();
        btCadastrarAmostra = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        tfVencimento = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        taConservacao = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        cbUrgencia = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbAmostras = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane();
        taPacientesNovos = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastrar Amostra");

        jLabel1.setText("Nome do Paciente:");

        jLabel2.setText("Tipo de Amostra:");

        cbTipoAmostra.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Urina", "Sanguíneo", "Tecido" }));

        jLabel3.setText("Data da Amostra:");

        tfDataAmostra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfDataAmostraActionPerformed(evt);
            }
        });

        btCadastrarAmostra.setText("Cadastrar Amostra");
        btCadastrarAmostra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btCadastrarAmostraActionPerformed(evt);
            }
        });

        jLabel4.setText("Vencimento:");

        tfVencimento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfVencimentoActionPerformed(evt);
            }
        });

        taConservacao.setColumns(20);
        taConservacao.setRows(5);
        jScrollPane3.setViewportView(taConservacao);

        jLabel5.setText("Urgência:");

        cbUrgencia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Alta", "Média", "Baixa", " " }));

        tbAmostras.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tbAmostras);

        taPacientesNovos.setColumns(20);
        taPacientesNovos.setRows(5);
        jScrollPane1.setViewportView(taPacientesNovos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(tfNomePaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfDataAmostra, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)
                            .addComponent(cbTipoAmostra, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbUrgencia, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(btCadastrarAmostra, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 565, Short.MAX_VALUE)
                    .addComponent(jScrollPane2)
                    .addComponent(jScrollPane1))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(23, Short.MAX_VALUE)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel1)
                        .addGap(8, 8, 8)
                        .addComponent(tfNomePaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(cbTipoAmostra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel5)
                        .addGap(12, 12, 12)
                        .addComponent(cbUrgencia, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(tfDataAmostra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(tfVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(btCadastrarAmostra)))
                .addGap(42, 42, 42))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tfDataAmostraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfDataAmostraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfDataAmostraActionPerformed

    private void btCadastrarAmostraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCadastrarAmostraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btCadastrarAmostraActionPerformed

    private void tfVencimentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfVencimentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfVencimentoActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btCadastrarAmostra;
    private javax.swing.JComboBox<String> cbTipoAmostra;
    private javax.swing.JComboBox<String> cbUrgencia;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextArea taConservacao;
    private javax.swing.JTextArea taPacientesNovos;
    private javax.swing.JTable tbAmostras;
    private javax.swing.JTextField tfDataAmostra;
    private javax.swing.JTextField tfNomePaciente;
    private javax.swing.JTextField tfVencimento;
    // End of variables declaration//GEN-END:variables
}
