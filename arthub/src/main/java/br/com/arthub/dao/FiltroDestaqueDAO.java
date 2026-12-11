package br.com.arthub.dao;

import br.com.arthub.model.FiltroDestaque;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class FiltroDestaqueDAO extends GenericDAO<FiltroDestaque, Long> {

    @Override
    protected Class<FiltroDestaque> getEntityClass() { return FiltroDestaque.class; }

    public List<FiltroDestaque> listarPorTipo(String tipoFiltro) {
        return em.createQuery(
                "SELECT f FROM FiltroDestaque f WHERE f.tipoFiltro = :tipo " +
                "ORDER BY f.peso DESC", FiltroDestaque.class)
                .setParameter("tipo", tipoFiltro)
                .getResultList();
    }

    public List<FiltroDestaque> listarOrdenadosPorPeso() {
        return em.createQuery(
                "SELECT f FROM FiltroDestaque f ORDER BY f.peso DESC", FiltroDestaque.class)
                .getResultList();
    }
}