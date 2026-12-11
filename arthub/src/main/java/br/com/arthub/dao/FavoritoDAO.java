package br.com.arthub.dao;

import br.com.arthub.model.Favorito;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class FavoritoDAO extends GenericDAO<Favorito, Long> {

    @Override
    protected Class<Favorito> getEntityClass() { return Favorito.class; }

    public Favorito buscarPorPar(Long consumidorId, Long artistaId) {
        List<Favorito> resultado = em.createQuery(
                "SELECT f FROM Favorito f WHERE f.consumidor.id = :c AND f.artista.id = :a",
                Favorito.class)
                .setParameter("c", consumidorId)
                .setParameter("a", artistaId)
                .setMaxResults(1)
                .getResultList();
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public List<Favorito> listarPorConsumidor(Long consumidorId) {
        return em.createQuery(
                "SELECT f FROM Favorito f WHERE f.consumidor.id = :id", Favorito.class)
                .setParameter("id", consumidorId)
                .getResultList();
    }
}