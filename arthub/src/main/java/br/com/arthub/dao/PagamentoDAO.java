package br.com.arthub.dao;

import br.com.arthub.model.Pagamento;
import br.com.arthub.model.StatusPagamento;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class PagamentoDAO extends GenericDAO<Pagamento, Long> {

    @Override
    protected Class<Pagamento> getEntityClass() { return Pagamento.class; }

    public Pagamento buscarPorComissao(Long comissaoId) {
        List<Pagamento> resultado = em.createQuery(
                "SELECT p FROM Pagamento p WHERE p.comissao.id = :id", Pagamento.class)
                .setParameter("id", comissaoId)
                .setMaxResults(1)
                .getResultList();
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public List<Pagamento> listarPorStatus(StatusPagamento status) {
        return em.createQuery(
                "SELECT p FROM Pagamento p WHERE p.status = :status", Pagamento.class)
                .setParameter("status", status)
                .getResultList();
    }

    public List<Pagamento> listarPorConsumidor(Long consumidorId) {
        return em.createQuery(
                "SELECT p FROM Pagamento p WHERE p.comissao.consumidor.id = :id " +
                "ORDER BY p.dataPagamento DESC", Pagamento.class)
                .setParameter("id", consumidorId)
                .getResultList();
    }
}