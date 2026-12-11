package br.com.arthub.dao;

import br.com.arthub.model.Trade;
import br.com.arthub.model.StatusTrade;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class TradeDAO extends GenericDAO<Trade, Long> {

    @Override
    protected Class<Trade> getEntityClass() { return Trade.class; }

    public List<Trade> listarPorSolicitante(Long artistaId) {
        return em.createQuery(
                "SELECT t FROM Trade t WHERE t.artistaSolicitante.id = :id " +
                "ORDER BY t.dataSolicitacao DESC", Trade.class)
                .setParameter("id", artistaId)
                .getResultList();
    }

    public List<Trade> listarPorDestino(Long artistaId) {
        return em.createQuery(
                "SELECT t FROM Trade t WHERE t.artistaDestino.id = :id " +
                "ORDER BY t.dataSolicitacao DESC", Trade.class)
                .setParameter("id", artistaId)
                .getResultList();
    }

    public List<Trade> listarPorStatus(StatusTrade status) {
        return em.createQuery(
                "SELECT t FROM Trade t WHERE t.status = :st", Trade.class)
                .setParameter("st", status)
                .getResultList();
    }

    public List<Trade> listarPendentesDoArtista(Long artistaId) {
        return em.createQuery(
                "SELECT t FROM Trade t WHERE t.artistaDestino.id = :id AND t.status = :st",
                Trade.class)
                .setParameter("id", artistaId)
                .setParameter("st", StatusTrade.PENDENTE)
                .getResultList();
    }
}