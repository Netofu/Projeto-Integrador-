package br.com.arthub.dao;

import br.com.arthub.model.Convite;
import br.com.arthub.model.StatusConvite;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class ConviteDAO extends GenericDAO<Convite, Long> {

    @Override
    protected Class<Convite> getEntityClass() { return Convite.class; }

    public List<Convite> listarPorConvidado(Long convidadoId) {
        return em.createQuery(
                "SELECT c FROM Convite c WHERE c.convidado.id = :id " +
                "ORDER BY c.dataConvite DESC", Convite.class)
                .setParameter("id", convidadoId)
                .getResultList();
    }

    public List<Convite> listarPorComunidade(Long comunidadeId) {
        return em.createQuery(
                "SELECT c FROM Convite c WHERE c.comunidade.id = :id", Convite.class)
                .setParameter("id", comunidadeId)
                .getResultList();
    }

    public List<Convite> listarPendentesDoConvidado(Long convidadoId) {
        return em.createQuery(
                "SELECT c FROM Convite c WHERE c.convidado.id = :id AND c.status = :st",
                Convite.class)
                .setParameter("id", convidadoId)
                .setParameter("st", StatusConvite.PENDENTE)
                .getResultList();
    }

    public boolean jaConvidado(Long comunidadeId, Long convidadoId) {
        Long count = em.createQuery(
                "SELECT COUNT(c) FROM Convite c WHERE c.comunidade.id = :cid " +
                "AND c.convidado.id = :uid AND c.status = :st", Long.class)
                .setParameter("cid", comunidadeId)
                .setParameter("uid", convidadoId)
                .setParameter("st", StatusConvite.PENDENTE)
                .getSingleResult();
        return count > 0;
    }
}