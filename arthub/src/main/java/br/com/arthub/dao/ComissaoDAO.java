package br.com.arthub.dao;

import br.com.arthub.model.Comissao;
import br.com.arthub.model.StatusComissao;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class ComissaoDAO extends GenericDAO<Comissao, Long> {

    @Override
    protected Class<Comissao> getEntityClass() { return Comissao.class; }

    public List<Comissao> listarPorConsumidor(Long consumidorId) {
        return em.createQuery(
                "SELECT c FROM Comissao c WHERE c.consumidor.id = :id ORDER BY c.dataSolicitacao DESC",
                Comissao.class)
                .setParameter("id", consumidorId)
                .getResultList();
    }

    public List<Comissao> listarPorArtista(Long artistaId) {
        return em.createQuery(
                "SELECT c FROM Comissao c WHERE c.servico.artista.id = :id " +
                "ORDER BY c.dataSolicitacao DESC", Comissao.class)
                .setParameter("id", artistaId)
                .getResultList();
    }

    public List<Comissao> listarPorStatus(StatusComissao status) {
        return em.createQuery(
                "SELECT c FROM Comissao c WHERE c.status = :status", Comissao.class)
                .setParameter("status", status)
                .getResultList();
    }

    public List<Comissao> listarPendentesDoArtista(Long artistaId) {
        return em.createQuery(
                "SELECT c FROM Comissao c WHERE c.servico.artista.id = :id " +
                "AND c.status IN ('PENDENTE','EM_ANDAMENTO')", Comissao.class)
                .setParameter("id", artistaId)
                .getResultList();
    }
}