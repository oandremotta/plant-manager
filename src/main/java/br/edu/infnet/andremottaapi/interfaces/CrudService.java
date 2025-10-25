package br.edu.infnet.andremottaapi.interfaces;

import java.util.List;

public interface CrudService <T, ID>{

    public T create(T entity);
    public T update(T entity);
    public void delete(ID id);
    public T findById(ID id);
    public List<T> findAll();
}
