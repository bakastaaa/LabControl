/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO2.trabalho.model;

import java.time.LocalDateTime;

public class Movimentacao {

    private int codigo;
    private int codigoItem;
    private String nomeItem;
    private String tipo;
    private int quantidade;
    private String responsavel;
    private String motivo;
    private LocalDateTime data;

    public Movimentacao(int codigo, int codigoItem,
            String nomeItem, String tipo, int quantidade,
            String responsavel, String motivo,
            LocalDateTime data) {

        this.codigo = codigo;
        this.codigoItem = codigoItem;
        this.nomeItem = nomeItem;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.responsavel = responsavel;
        this.motivo = motivo;
        this.data = data;
    }

    public int getCodigo() {
        return codigo;
    }

    public int getCodigoItem() {
        return codigoItem;
    }

    public String getNomeItem() {
        return nomeItem;
    }

    public String getTipo() {
        return tipo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public String getMotivo() {
        return motivo;
    }

    public LocalDateTime getData() {
        return data;
    }

}