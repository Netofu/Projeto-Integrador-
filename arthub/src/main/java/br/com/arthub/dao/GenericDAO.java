package br.com.arthub.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

public abstract class GenericDAO<T, ID> {

    @PersistenceContext
    protected EntityManager em;

    protected abstract Class<T> getEntityClass();

    public T salvar(T entidade) {
        em.persist(entidade);
        return entidade;
    }

    public T atualizar(T entidade) {
        return em.merge(entidade);
    }

    public void remover(T entidade) {
        em.remove(em.contains(entidade) ? entidade : em.merge(entidade));
    }

    public void removerPorId(ID id) {
        T entidade = buscarPorId(id);
        if (entidade != null) em.remove(entidade);
    }

    public T buscarPorId(ID id) {
        return em.find(getEntityClass(), id);
    }

    public List<T> listarTodos() {
        String jpql = "SELECT e FROM " + getEntityClass().getSimpleName() + " e";
        return em.createQuery(jpql, getEntityClass()).getResultList();
    }

    protected TypedQuery<T> criarQuery(String jpql) {
        return em.createQuery(jpql, getEntityClass());
    }
}