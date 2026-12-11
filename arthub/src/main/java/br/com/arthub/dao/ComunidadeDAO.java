package br.com.arthub.dao;

import br.com.arthub.model.Comunidade;
import br.com.arthub.model.TipoComunidade;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class ComunidadeDAO extends GenericDAO<Comunidade, Long> {

    @Override
    protected Class<Comunidade> getEntityClass() { return Comunidade.class; }

    public List<Comunidade> listarPorTipo(TipoComunidade tipo) {
        return em.createQuery(
                "SELECT c FROM Comunidade c WHERE c.tipo = :tipo ORDER BY c.nome", Comunidade.class)
                .setParameter("tipo", tipo)
                .getResultList();
    }

    public List<Comunidade> buscarPorNome(String nome) {
        return em.createQuery(
                "SELECT c FROM Comunidade c WHERE LOWER(c.nome) LIKE :nome", Comunidade.class)
                .setParameter("nome", "%" + nome.toLowerCase() + "%")
                .getResultList();
    }

    public List<Comunidade> listarPublicas() {
        return em.createQuery(
                "SELECT c FROM Comunidade c WHERE c.somenteConvite = false ORDER BY c.nome",
                Comunidade.class)
                .getResultList();
    }
}