package br.com.arthub.dao;

import br.com.arthub.model.Portfolio;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class PortfolioDAO extends GenericDAO<Portfolio, Long> {

    @Override
    protected Class<Portfolio> getEntityClass() { return Portfolio.class; }

    public List<Portfolio> listarPorArtista(Long artistaId) {
        return em.createQuery(
                "SELECT p FROM Portfolio p WHERE p.artista.id = :artistaId ORDER BY p.titulo", Portfolio.class)
                .setParameter("artistaId", artistaId)
                .getResultList();
    }
}