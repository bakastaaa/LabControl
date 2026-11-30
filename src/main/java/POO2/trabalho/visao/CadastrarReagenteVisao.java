
package POO2.trabalho.visao;


import POO2.trabalho.exception.ValidacaoException;
import POO2.trabalho.model.ItemEstoque;
import POO2.trabalho.model.Reagentes;
import java.awt.Color;
import java.awt.Container;
import java.awt.event.ActionListener;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.text.ParseException;
import java.util.List;
import javax.swing.*;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.table.TableModel;
   


public class CadastrarReagenteVisao extends javax.swing.JFrame {

    
    public CadastrarReagenteVisao() {
        initComponents();
        configurarComboBoxes();
    configurarTabela();
    }
    
    public String getNome() {
        return TxtNome.getText();
    }

    public String getFabricante() {
        return TxtFabricante.getText();
    }

    public String getLote() {
        return TxtLote.getText();
    }

    public String getValidade() {
        return TxtValidade.getText();
    }

    public float getQuantidade() throws ValidacaoException{
        try{
        return Float.parseFloat(TxtQuantidade.getText());
        }
        catch(NumberFormatException ex){
            throw new ValidacaoException("Quantidade invalida");
        }
    }

    public String getUnidade() {
        return TxtUnidade.getText();
    }

    public float getEstoqueMinimo() throws ValidacaoException {
         try{
            return Float.parseFloat(TxtEstoqueMinimo.getText());        }
        catch(NumberFormatException ex){
            throw new ValidacaoException("Quantidade invalida");
        }
    }
    

    public String getLocal() {
        return TxtLocal.getText();
    }

    public String getCategoria() {
        return CbCategoria.getSelectedItem().toString();
    }

    public String getTipoCategoria() {
        return CbTipoCategoria.getSelectedItem().toString();
    }

    public String getBusca() {
        return TxtBusca.getText();
    }
    
  
    private void configurarComboBoxes() {
    CbCategoria.setModel(new DefaultComboBoxModel<>(new String[]{  "Químico","Biológico","Laboratorial","Limpeza","Outros"}));
    CbTipoCategoria.setModel(new DefaultComboBoxModel<>(new String[]{"Reagente","Insumo"}));
}

    private void configurarTabela() {
        TabelaEstoque.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {
                "Código", "Nome", "Fabricante", "Lote",
                "Validade", "Quantidade", "Unidade",
                "Estoque Mínimo", "Local", "Categoria", "Alerta"
            }
        ) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        });

        TabelaEstoque.setDefaultRenderer(Object.class,
            new DefaultTableCellRenderer() {
                @Override
                public java.awt.Component getTableCellRendererComponent(
                    JTable tabela, Object valor, boolean selecionado,
                    boolean foco, int linha, int coluna) {

                    java.awt.Component c =
                        super.getTableCellRendererComponent(
                            tabela, valor, selecionado, foco, linha, coluna);

                    if (!selecionado) {
                        String alerta = tabela.getValueAt(linha, 10).toString();

                        if (alerta.equals("Vencido")) {
                            c.setBackground(Color.PINK);
                        } else if (alerta.equals("Atenção")) {
                            c.setBackground(Color.YELLOW);
                        } else {
                            c.setBackground(Color.WHITE);
                        }
                    }

                    return c;
                }
            });
    }
    
    
    
    
    
      public void atualizarTabela(List<ItemEstoque> lista) {
        DefaultTableModel modelo =
            (DefaultTableModel) TabelaEstoque.getModel();

        modelo.setRowCount(0);

        for (ItemEstoque item : lista) {
            modelo.addRow(new Object[] {
                item.getCodigo(),
                item.getNome(),
                item.getFabricante(),
                item.getLote(),
                item.getValidade(),
                item.getQuantidade(),
                item.getUnidade(),
                item.getEstoqueMinimo(),
                item.getLocal(),
                item.getCategoria(),
                item.getAlerta()
            });
        }
    }

        public int getLinhaSelecionada() {
        return TabelaEstoque.getSelectedRow();
    }

    public String getLoteSelecionado() {
        int linha = TabelaEstoque.getSelectedRow();

        if (linha == -1) {
            return null;
        }

        return TabelaEstoque.getValueAt(linha, 3).toString();
    }

     public void addAcaoCadastrar(ActionListener acao) {
        BtnCadastrar.addActionListener(acao);
    }

    public void addAcaoAtualizar(ActionListener acao) {
        BtnAtualizar.addActionListener(acao);
    }

    public void addAcaoExcluir(ActionListener acao) {
        BtnExcluir.addActionListener(acao);
    }

    public void addAcaoLimpar(ActionListener acao) {
        BtnLimpar.addActionListener(acao);
    }

    public void addBusca(DocumentListener acao) {
        TxtBusca.getDocument().addDocumentListener(acao);
    }
    
     public void addSelecaoTabela(ListSelectionListener acao) {
        TabelaEstoque.getSelectionModel()
            .addListSelectionListener(acao);
    }

    public void addFocusValidade(FocusListener acao) {
        TxtValidade.addFocusListener(acao);
    }

    public void apresentarMensagem(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem);
    }

    public void limparCampos() {
        TxtNome.setText("");
        TxtFabricante.setText("");
        TxtLote.setText("");
        TxtValidade.setText("");
        TxtQuantidade.setText("");
        TxtUnidade.setText("");
        TxtEstoqueMinimo.setText("");
        TxtLocal.setText("");
        TxtNome.requestFocus();
    }
    
    

   public void apresentarTela(){
       setVisible(true);
   }
   
   

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        TxtNome = new javax.swing.JTextField();
        TxtFabricante = new javax.swing.JTextField();
        TxtLote = new javax.swing.JTextField();
        TxtValidade = new javax.swing.JFormattedTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        CbCategoria = new javax.swing.JComboBox<>();
        CbTipoCategoria = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TabelaEstoque = new javax.swing.JTable();
        TxtQuantidade = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        TxtUnidade = new javax.swing.JTextField();
        TxtEstoqueMinimo = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        TxtLocal = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        TxtBusca = new javax.swing.JTextField();
        BtnCadastrar = new javax.swing.JButton();
        BtnAtualizar = new javax.swing.JButton();
        BtnExcluir = new javax.swing.JButton();
        BtnLimpar = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Nome");

        jLabel2.setText("Fabricante");

        jLabel3.setText("Lote");

        TxtValidade.setText("__/__/____");

        jLabel4.setText("Validade");

        jLabel5.setText("Quantidade");

        jLabel6.setText("Categoria");

        jLabel7.setText("Tipo da Categoria");

        TabelaEstoque.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(TabelaEstoque);

        jLabel8.setText("Unidade");

        jLabel9.setText("Estoque Minimo");

        TxtEstoqueMinimo.addActionListener(this::TxtEstoqueMinimoActionPerformed);

        jLabel10.setText("Local de armazenamento");

        jLabel11.setText("Busca");

        BtnCadastrar.setText("Cadastrar");

        BtnAtualizar.setText("Atualizar");

        BtnExcluir.setText("Excluir");

        BtnLimpar.setText("Limpar");

        jLabel12.setText("Tabela Estoque");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BtnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(BtnAtualizar, javax.swing.GroupLayout.DEFAULT_SIZE, 137, Short.MAX_VALUE))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxtNome)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(CbCategoria, 0, 135, Short.MAX_VALUE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel2)
                                            .addComponent(jLabel6))
                                        .addGap(0, 0, Short.MAX_VALUE)))
                                .addGap(18, 18, 18))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(TxtValidade)
                                .addGap(18, 18, 18))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CbTipoCategoria, 0, 135, Short.MAX_VALUE)
                            .addComponent(TxtLote)
                            .addComponent(TxtQuantidade)
                            .addComponent(jLabel5)
                            .addComponent(TxtEstoqueMinimo)
                            .addComponent(jLabel9)
                            .addComponent(jLabel7)))
                    .addComponent(TxtFabricante, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(TxtLocal)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxtBusca)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 288, Short.MAX_VALUE)
                    .addComponent(TxtUnidade)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BtnExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(BtnLimpar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 134, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 606, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(TxtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(CbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CbTipoCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TxtFabricante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtLote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TxtValidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TxtUnidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtEstoqueMinimo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(TxtLocal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(TxtBusca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BtnCadastrar)
                            .addComponent(BtnAtualizar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BtnExcluir)
                            .addComponent(BtnLimpar)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TxtEstoqueMinimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtEstoqueMinimoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtEstoqueMinimoActionPerformed


     

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnAtualizar;
    private javax.swing.JButton BtnCadastrar;
    private javax.swing.JButton BtnExcluir;
    private javax.swing.JButton BtnLimpar;
    private javax.swing.JComboBox<String> CbCategoria;
    private javax.swing.JComboBox<String> CbTipoCategoria;
    private javax.swing.JTable TabelaEstoque;
    private javax.swing.JTextField TxtBusca;
    private javax.swing.JTextField TxtEstoqueMinimo;
    private javax.swing.JTextField TxtFabricante;
    private javax.swing.JTextField TxtLocal;
    private javax.swing.JTextField TxtLote;
    private javax.swing.JTextField TxtNome;
    private javax.swing.JTextField TxtQuantidade;
    private javax.swing.JTextField TxtUnidade;
    private javax.swing.JFormattedTextField TxtValidade;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
