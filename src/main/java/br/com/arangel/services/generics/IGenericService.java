package main.java.br.com.arangel.services.generics;


import main.java.br.com.arangel.domain.Persistente;
import main.java.br.com.arangel.exceptions.DAOException;
import main.java.br.com.arangel.exceptions.TipoChaveNaoEncontradaException;

import java.util.Collection;

public interface IGenericService<T extends Persistente, E> {
    Boolean cadastrar(T entity) throws TipoChaveNaoEncontradaException, DAOException;

    T consultar(E valor) throws DAOException;

    void excluir(E valor) throws DAOException;

    void alterar(T entity) throws TipoChaveNaoEncontradaException, DAOException;

    Collection<T> buscarTodos() throws DAOException;

}
