package br.com.arthub.dao;

import br.com.arthub.model.Consumidor;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class ConsumidorDAO extends GenericDAO<Consumidor, Long> {

    @Override
    protected Class<Consumidor> getEntityClass() { return Consumidor.class; }

    public List<Consumidor> listarPorComunidade(Long comunidadeId) {
        return em.createQuery(
                "SELECT c FROM Consumidor c JOIN c.comunidades com WHERE com.id = :id", Consumidor.class)
                .setParameter("id", comunidadeId)
                .getResultList();
    }

    public List<Consumidor> listarSeguidoresDe(Long artistaId) {
        return em.createQuery(
                "SELECT DISTINCT c FROM Consumidor c JOIN c.seguindo f " +
                "WHERE f.artista.id = :artistaId", Consumidor.class)
                .setParameter("artistaId", artistaId)
                .getResultList();
    }
}