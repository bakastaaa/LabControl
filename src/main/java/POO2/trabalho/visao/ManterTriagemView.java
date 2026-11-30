
package POO2.trabalho.visao;

import POO2.trabalho.model.Amostra;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import POO2.trabalho.model.Triagem;

public class ManterTriagemView extends javax.swing.JFrame {
         private DefaultTableModel modeloTabela;

    public ManterTriagemView() {
        initComponents();
        configurarTela();
    }

    private void configurarTela() {
        setTitle("Triagem de Amostras");
        // fechar a triagem não deve encerrar o sistema inteiro
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        // "Todos" = não filtra por aquele campo
        cbTipoAmostra.setModel(new DefaultComboBoxModel<>(new String[] { "Todos", "Urina", "Sanguíneo", "Tecido" }));
        cbUrgencia.setModel(new DefaultComboBoxModel<>(new String[] { "Todos", "Alta", "Média", "Baixa" }));

        // colunas da tabela (células não editáveis)
        modeloTabela = new DefaultTableModel(
                new Object[] { "Código", "Paciente", "Tipo", "Urgência", "Data", "Vencimento" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tbAmostras.setModel(modeloTabela);
    }

    public Triagem getTriagem() {
        return new Triagem(
                tfNomePaciente.getText(),
                cbTipoAmostra.getSelectedItem().toString(),
                cbUrgencia.getSelectedItem().toString());
    }

    public void atualizarTabela(List<Amostra> amostras) {
        modeloTabela.setRowCount(0); // limpa a tabela
        for (Amostra a : amostras) {
            modeloTabela.addRow(new Object[] {
                a.getCodigo(),
                a.getNomePaciente(),
                a.getTipoAmostra(),
                a.getUrgencia(),
                a.getData(),
                a.getVencimento()
            });
        }
    }

    public void limparFiltros() {
        tfNomePaciente.setText("");
        cbTipoAmostra.setSelectedIndex(0);
        cbUrgencia.setSelectedIndex(0);
    }

    public void apresentarMensagem(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem);
    }

    public void addAcaoFiltrar(ActionListener acao) {
        btFiltrar.addActionListener(acao);
    }

    public void addAcaoLimparFiltros(ActionListener acao) {
        btLimparFiltros.addActionListener(acao);
    }

    // executa a ação sempre que a janela ganha foco
    public void addAcaoAoAtivar(Runnable acao) {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                acao.run();
            }
        });
    }

    public void ApresentarTela() {
        setVisible(true);
    }

    
   
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tbAmostras = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        tfNomePaciente = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cbTipoAmostra = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cbUrgencia = new javax.swing.JComboBox<>();
        btFiltrar = new javax.swing.JButton();
        btLimparFiltros = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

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
        jScrollPane1.setViewportView(tbAmostras);

        jLabel1.setText("Nome do Paciente:");

        jLabel2.setText("Tipo de Amostra:");

        cbTipoAmostra.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Urina", "Sanguíneo", "Tecido" }));
        cbTipoAmostra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbTipoAmostraActionPerformed(evt);
            }
        });

        jLabel3.setText("Urgência:");

        cbUrgencia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Alta", "Média", "Baixa" }));
        cbUrgencia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbUrgenciaActionPerformed(evt);
            }
        });

        btFiltrar.setText("Filtrar Amostras");

        btLimparFiltros.setText("Limpar Filtros");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 651, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cbTipoAmostra, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbUrgencia, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(tfNomePaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btFiltrar, javax.swing.GroupLayout.DEFAULT_SIZE, 163, Short.MAX_VALUE)
                    .addComponent(btLimparFiltros, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(23, 23, 23))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(tfNomePaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btFiltrar)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(cbTipoAmostra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(cbUrgencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btLimparFiltros)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbUrgenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbUrgenciaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbUrgenciaActionPerformed

    private void cbTipoAmostraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbTipoAmostraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbTipoAmostraActionPerformed

    
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btFiltrar;
    private javax.swing.JButton btLimparFiltros;
    private javax.swing.JComboBox<String> cbTipoAmostra;
    private javax.swing.JComboBox<String> cbUrgencia;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbAmostras;
    private javax.swing.JTextField tfNomePaciente;
    // End of variables declaration//GEN-END:variables
}
