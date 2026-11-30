/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package POO2.trabalho.visao;

import POO2.trabalho.model.ItemEstoque;
import POO2.trabalho.model.Movimentacao;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;
import javax.swing.event.ChangeListener;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;


public class MovimentacaoEstoqueVisao extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MovimentacaoEstoqueVisao.class.getName());

    
    public MovimentacaoEstoqueVisao() {
    initComponents();

    configurarTabelaAlertas();
    configurarTabelaHistorico();
    configurarComponentes();

    setLocationRelativeTo(null);
}
    
     public String getTipo() {
        return CbTipo.getSelectedItem().toString();
    }

    public int getQuantidade() {
        return (int) SpnQuantidade.getValue();
    }

    public String getResponsavel() {
        return TxtResponsavel.getText();
    }

    public String getMotivo() {
        return TxtMotivo.getText();
    }
    

    private void configurarComponentes() {

        CbTipo.setModel(new DefaultComboBoxModel<>(new String[]{
    "Entrada",
    "Saída",
    "Descarte"
}));
        
        CbTipo.setModel(new DefaultComboBoxModel<>(
                new String[]{"Entrada", "Saída", "Descarte"}
        ));

        

        SpnQuantidade.setModel(
                new SpinnerNumberModel(1, 1, 100000, 1)
        );


        configurarTabelaAlertas();
        configurarTabelaHistorico();
    }

    private void configurarTabelaAlertas() {

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "Item", "Lote", "Validade",
                    "Quantidade", "Alerta"
                }
        ) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };

        TabelaAlertas.setModel(modelo);

        TabelaAlertas.setDefaultRenderer(
                Object.class,
                new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable tabela, Object valor,
                    boolean selecionado, boolean foco,
                    int linha, int coluna) {

                Component c = super.getTableCellRendererComponent(
                        tabela, valor, selecionado, foco,
                        linha, coluna
                );

                if (!selecionado) {

                    String alerta = tabela.getValueAt(
                            linha, 4).toString();

                    if (alerta.equals("Vencido")) {
                        c.setBackground(Color.RED);
                        c.setForeground(Color.WHITE);

                    } else if (alerta.equals("Atenção")) {
                        c.setBackground(Color.YELLOW);
                        c.setForeground(Color.BLACK);

                    } else {
                        c.setBackground(Color.WHITE);
                        c.setForeground(Color.BLACK);
                    }
                }

                return c;
            }
        });
    }

    private void configurarTabelaHistorico() {

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "Item", "Tipo", "Quantidade",
                    "Responsável", "Motivo", "Data"
                }
        ) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };

        TabelaHistorico.setModel(modelo);
    }

    // Recuperar dados

    public ItemEstoque getItemSelecionado() {
        return (ItemEstoque) CbItem.getSelectedItem();
    }

   

    // Carregar itens no combo

    public void carregarItens(List<ItemEstoque> itens) {

        CbItem.removeAllItems();

        for (ItemEstoque item : itens) {
            CbItem.addItem(item);
        }
    }

    // Atualizar alertas

    public void atualizarAlertas(List<ItemEstoque> itens) {

        DefaultTableModel modelo =
                (DefaultTableModel) TabelaAlertas.getModel();

        modelo.setRowCount(0);

        for (ItemEstoque item : itens) {

            if (item.getNivelAlerta() > 0) {

                modelo.addRow(new Object[]{
                    item.getNome(),
                    item.getLote(),
                    item.getValidade(),
                    item.getQuantidade(),
                    item.getAlerta()
                });
            }
        }
    }

    // Atualizar histórico

    public void atualizarHistorico(List<Movimentacao> lista) {

        DefaultTableModel modelo =
                (DefaultTableModel) TabelaHistorico.getModel();

        modelo.setRowCount(0);

        lista.forEach(m -> modelo.addRow(new Object[]{
            m.getNomeItem(),
            m.getTipo(),
            m.getQuantidade(),
            m.getResponsavel(),
            m.getMotivo(),
            m.getData()
        }));
    }

    
    // Atualizar barra de estoque

   

    // Recuperar lote selecionado

    public String getLoteAlertaSelecionado() {

        int linha = TabelaAlertas.getSelectedRow();

        if (linha == -1) {
            return null;
        }

        return TabelaAlertas.getValueAt(linha, 1).toString();
    }

    // Selecionar item

    public void selecionarItem(ItemEstoque item) {
        CbItem.setSelectedItem(item);
    }

    // Listeners

    public void addAcaoRegistrar(ActionListener acao) {
        BtnRegistrar.addActionListener(acao);
    }

    public void addAcaoAtualizar(ActionListener acao) {
        BtnAtualizar.addActionListener(acao);
    }

    public void addAcaoItem(ActionListener acao) {
        CbItem.addActionListener(acao);
    }


    public void addChangeQuantidade(ChangeListener acao) {
        SpnQuantidade.addChangeListener(acao);
    }

    public void addSelecaoAlerta(ListSelectionListener acao) {
        TabelaAlertas.getSelectionModel()
                .addListSelectionListener(acao);
    }

    // Limpar campos

    public void limparCampos() {

        SpnQuantidade.setValue(1);
        TxtResponsavel.setText("");
        TxtMotivo.setText("");
    }

    public void apresentarMensagem(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem);
    }
    
    public void apresentarTela(){
        setVisible(true);
    }


    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        CbItem = new javax.swing.JComboBox<>();
        CbTipo = new javax.swing.JComboBox<>();
        SpnQuantidade = new javax.swing.JSpinner();
        TxtResponsavel = new javax.swing.JTextField();
        TxtMotivo = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        TabelaAlertas = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        TabelaHistorico = new javax.swing.JTable();
        BtnRegistrar = new javax.swing.JButton();
        BtnAtualizar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        CbTipo.addActionListener(this::CbTipoActionPerformed);

        TabelaAlertas.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(TabelaAlertas);

        TabelaHistorico.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(TabelaHistorico);

        BtnRegistrar.setText("Registrar");

        BtnAtualizar.setText("Atualizar");

        jLabel1.setText("Item");

        jLabel2.setText("Alertas");

        jLabel4.setText("Tipo do Item");

        jLabel5.setText("Quantidade");

        jLabel7.setText("Motivo");

        jLabel8.setText("Responsável");

        jLabel3.setText("Histórico");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TxtResponsavel, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(SpnQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel5))
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel4)
                                            .addComponent(CbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(TxtMotivo, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addComponent(jLabel8)
                                    .addComponent(CbItem, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(88, 88, 88)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(BtnRegistrar, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                            .addComponent(BtnAtualizar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))))
                .addGap(50, 50, 50))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(CbItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel7)
                            .addComponent(jLabel4))
                        .addGap(1, 1, 1)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(SpnQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtMotivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CbTipo))
                        .addGap(32, 32, 32)
                        .addComponent(jLabel8)
                        .addGap(18, 18, 18)
                        .addComponent(TxtResponsavel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BtnRegistrar)
                        .addGap(29, 29, 29)
                        .addComponent(BtnAtualizar))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CbTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CbTipoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CbTipoActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnAtualizar;
    private javax.swing.JButton BtnRegistrar;
    private javax.swing.JComboBox<ItemEstoque> CbItem;
    private javax.swing.JComboBox<String> CbTipo;
    private javax.swing.JSpinner SpnQuantidade;
    private javax.swing.JTable TabelaAlertas;
    private javax.swing.JTable TabelaHistorico;
    private javax.swing.JTextField TxtMotivo;
    private javax.swing.JTextField TxtResponsavel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}
