package br.com.arthub.dao;

import br.com.arthub.model.Follow;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class FollowDAO extends GenericDAO<Follow, Long> {

    @Override
    protected Class<Follow> getEntityClass() { return Follow.class; }

    public Follow buscarPorPar(Long consumidorId, Long artistaId) {
        List<Follow> resultado = em.createQuery(
                "SELECT f FROM Follow f WHERE f.consumidor.id = :c AND f.artista.id = :a",
                Follow.class)
                .setParameter("c", consumidorId)
                .setParameter("a", artistaId)
                .setMaxResults(1)
                .getResultList();
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public boolean jaSegue(Long consumidorId, Long artistaId) {
        return buscarPorPar(consumidorId, artistaId) != null;
    }

    public List<Follow> listarPorConsumidor(Long consumidorId) {
        return em.createQuery(
                "SELECT f FROM Follow f WHERE f.consumidor.id = :id", Follow.class)
                .setParameter("id", consumidorId)
                .getResultList();
    }

    public List<Follow> listarPorArtista(Long artistaId) {
        return em.createQuery(
                "SELECT f FROM Follow f WHERE f.artista.id = :id", Follow.class)
                .setParameter("id", artistaId)
                .getResultList();
    }

    public long contarSeguidores(Long artistaId) {
        return em.createQuery(
                "SELECT COUNT(f) FROM Follow f WHERE f.artista.id = :id", Long.class)
                .setParameter("id", artistaId)
                .getSingleResult();
    }
}