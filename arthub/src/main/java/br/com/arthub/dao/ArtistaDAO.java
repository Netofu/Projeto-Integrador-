package br.com.arthub.dao;

import br.com.arthub.model.Artista;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class ArtistaDAO extends GenericDAO<Artista, Long> {

    @Override
    protected Class<Artista> getEntityClass() { return Artista.class; }

    public List<Artista> listarDisponiveis() {
        return em.createQuery(
                "SELECT a FROM Artista a WHERE a.estaDisponivel = true AND a.emHiatus = false " +
                "ORDER BY a.nomeArtistico", Artista.class)
                .getResultList();
    }

    public List<Artista> listarEmHiatus() {
        return em.createQuery(
                "SELECT a FROM Artista a WHERE a.emHiatus = true", Artista.class)
                .getResultList();
    }

    public List<Artista> buscarPorEstilo(String estilo) {
        return em.createQuery(
                "SELECT DISTINCT a FROM Artista a JOIN a.estilos e WHERE e = :estilo", Artista.class)
                .setParameter("estilo", estilo)
                .getResultList();
    }

    public List<Artista> buscarPorNicho(String nicho) {
        return em.createQuery(
                "SELECT DISTINCT a FROM Artista a JOIN a.nichos n WHERE n = :nicho", Artista.class)
                .setParameter("nicho", nicho)
                .getResultList();
    }

    public List<Artista> buscarPorNomeArtistico(String nome) {
        return em.createQuery(
                "SELECT a FROM Artista a WHERE LOWER(a.nomeArtistico) LIKE :nome", Artista.class)
                .setParameter("nome", "%" + nome.toLowerCase() + "%")
                .getResultList();
    }

    public List<Artista> listarPorComunidade(Long comunidadeId) {
        return em.createQuery(
                "SELECT a FROM Artista a JOIN a.comunidades c WHERE c.id = :id", Artista.class)
                .setParameter("id", comunidadeId)
                .getResultList();
    }
}