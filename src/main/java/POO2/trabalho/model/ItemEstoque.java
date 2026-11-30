/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO2.trabalho.model;



import java.time.LocalDate;

public abstract class ItemEstoque implements Alertavel,
        Comparable<ItemEstoque> {

    public static final int DIAS_ALERTA = 30;

    private int codigo;
    private String nome;
    private String fabricante;
    private final String lote;
    private LocalDate validade;
    private float quantidade;
    private String unidade;
    private float estoqueMinimo;
    private String local;
    private String categoria;

    public ItemEstoque(int codigo, String nome, String fabricante,
            String lote, LocalDate validade, float quantidade,
            String unidade, float estoqueMinimo, String local,
            String categoria) {

        this.codigo = codigo;
        this.nome = nome;
        this.fabricante = fabricante;
        this.lote = lote;
        this.validade = validade;
        this.quantidade = quantidade;
        this.unidade = unidade;
        this.estoqueMinimo = estoqueMinimo;
        this.local = local;
        this.categoria = categoria;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getFabricante() {
        return fabricante;
    }

    public String getLote() {
        return lote;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public float getQuantidade() {
        return quantidade;
    }

    public String getUnidade() {
        return unidade;
    }

    public float getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public String getLocal() {
        return local;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setQuantidade(float quantidade) {
        this.quantidade = quantidade;
    }

    public abstract int getNivelAlerta();

    @Override
    public int compareTo(ItemEstoque outro) {
        return this.validade.compareTo(outro.validade);
    }

    @Override
    public String toString() {
        return nome + " - Lote: " + lote;
    }
}
