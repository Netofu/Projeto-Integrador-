package br.com.arthub.dao;

import br.com.arthub.model.Servico;
import jakarta.ejb.Stateless;
import java.math.BigDecimal;
import java.util.List;

@Stateless
public class ServicoDAO extends GenericDAO<Servico, Long> {

    @Override
    protected Class<Servico> getEntityClass() { return Servico.class; }

    public List<Servico> listarPorArtista(Long artistaId) {
        return em.createQuery(
                "SELECT s FROM Servico s WHERE s.artista.id = :artistaId ORDER BY s.titulo", Servico.class)
                .setParameter("artistaId", artistaId)
                .getResultList();
    }

    public List<Servico> buscarPorFaixaDePreco(BigDecimal min, BigDecimal max) {
        return em.createQuery(
                "SELECT s FROM Servico s WHERE s.preco BETWEEN :min AND :max ORDER BY s.preco", Servico.class)
                .setParameter("min", min)
                .setParameter("max", max)
                .getResultList();
    }

    public List<Servico> buscarPorTitulo(String titulo) {
        return em.createQuery(
                "SELECT s FROM Servico s WHERE LOWER(s.titulo) LIKE :titulo", Servico.class)
                .setParameter("titulo", "%" + titulo.toLowerCase() + "%")
                .getResultList();
    }
}