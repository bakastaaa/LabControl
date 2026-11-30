/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package POO2.trabalho.repositorio;

import POO2.trabalho.model.ItemEstoque;
import java.util.List;
import java.util.Set;
import POO2.trabalho.exception.DAOException;

public interface ItemEstoqueRepositorio {

    boolean salvar(ItemEstoque item) throws DAOException;

    boolean atualizar(ItemEstoque item) throws DAOException;

    boolean excluir(String lote) throws DAOException;

    List<ItemEstoque> buscarTodos() throws DAOException;

    Set<String> buscarLotes() throws DAOException;

}
