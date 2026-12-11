package br.com.arthub.dao;

import br.com.arthub.model.Recomendacao;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class RecomendacaoDAO extends GenericDAO<Recomendacao, Long> {

    @Override
    protected Class<Recomendacao> getEntityClass() { return Recomendacao.class; }

    public List<Recomendacao> listarPorComunidade(Long comunidadeId) {
        return em.createQuery(
                "SELECT r FROM Recomendacao r WHERE r.comunidade.id = :id " +
                "ORDER BY r.quantidadeComissoes DESC", Recomendacao.class)
                .setParameter("id", comunidadeId)
                .getResultList();
    }

    public List<Recomendacao> listarTopN(Long comunidadeId, int limite) {
        return em.createQuery(
                "SELECT r FROM Recomendacao r WHERE r.comunidade.id = :id " +
                "ORDER BY r.quantidadeComissoes DESC", Recomendacao.class)
                .setParameter("id", comunidadeId)
                .setMaxResults(limite)
                .getResultList();
    }

    public Recomendacao buscarPorComunidadeEArtista(Long comunidadeId, Long artistaId) {
        List<Recomendacao> resultado = em.createQuery(
                "SELECT r FROM Recomendacao r WHERE r.comunidade.id = :c AND r.artista.id = :a",
                Recomendacao.class)
                .setParameter("c", comunidadeId)
                .setParameter("a", artistaId)
                .setMaxResults(1)
                .getResultList();
        return resultado.isEmpty() ? null : resultado.get(0);
    }
}