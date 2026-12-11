package br.com.arthub.dao;

import br.com.arthub.model.Musica;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class MusicaDAO extends GenericDAO<Musica, Long> {

    @Override
    protected Class<Musica> getEntityClass() { return Musica.class; }

    public List<Musica> listarPorUsuario(Long usuarioId) {
        return em.createQuery(
                "SELECT m FROM Musica m WHERE m.usuario.id = :id ORDER BY m.titulo",
                Musica.class)
                .setParameter("id", usuarioId)
                .getResultList();
    }

    public List<Musica> buscarPorTitulo(String titulo) {
        return em.createQuery(
                "SELECT m FROM Musica m WHERE LOWER(m.titulo) LIKE :titulo", Musica.class)
                .setParameter("titulo", "%" + titulo.toLowerCase() + "%")
                .getResultList();
    }

    public List<Musica> buscarPorArtista(String artista) {
        return em.createQuery(
                "SELECT m FROM Musica m WHERE LOWER(m.artista) LIKE :artista", Musica.class)
                .setParameter("artista", "%" + artista.toLowerCase() + "%")
                .getResultList();
    }
}