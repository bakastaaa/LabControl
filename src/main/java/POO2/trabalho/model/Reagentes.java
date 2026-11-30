/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO2.trabalho.model;



import java.time.LocalDate;

public class Reagentes extends ItemEstoque {

    public Reagentes(int codigo, String nome, String fabricante,
            String lote, LocalDate validade, float quantidade,
            String unidade, float estoqueMinimo, String local,
            String categoria) {

        super(codigo, nome, fabricante, lote, validade,
                quantidade, unidade, estoqueMinimo, local, categoria);
    }

    @Override
    public int getNivelAlerta() {

        if (getValidade().isBefore(LocalDate.now())) {
            return 2;
        }

        if (getQuantidade() < getEstoqueMinimo() ||
                !getValidade().isAfter(LocalDate.now().plusDays(DIAS_ALERTA))) {
            return 1;
        }

        return 0;
    }

    @Override
    public String getAlerta() {

        if (getNivelAlerta() == 2) {
            return "Vencido";
        }

        if (getNivelAlerta() == 1) {
            return "Atenção";
        }

        return "Normal";
    }
}


