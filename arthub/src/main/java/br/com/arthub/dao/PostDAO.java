package br.com.arthub.dao;

import br.com.arthub.model.Post;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class PostDAO extends GenericDAO<Post, Long> {

    @Override
    protected Class<Post> getEntityClass() { return Post.class; }

    public List<Post> listarPorComunidade(Long comunidadeId) {
        return em.createQuery(
                "SELECT p FROM Post p WHERE p.comunidade.id = :id ORDER BY p.dataPost DESC",
                Post.class)
                .setParameter("id", comunidadeId)
                .getResultList();
    }

    public List<Post> listarPorAutor(Long autorId) {
        return em.createQuery(
                "SELECT p FROM Post p WHERE p.autor.id = :id ORDER BY p.dataPost DESC",
                Post.class)
                .setParameter("id", autorId)
                .getResultList();
    }

    public List<Post> listarFeedDoUsuario(Long usuarioId) {
        return em.createQuery(
                "SELECT DISTINCT p FROM Post p " +
                "JOIN p.comunidade c " +
                "WHERE c.id IN (" +
                "  SELECT c2.id FROM Artista a JOIN a.comunidades c2 WHERE a.id = :uid" +
                "  UNION " +
                "  SELECT c3.id FROM Consumidor co JOIN co.comunidades c3 WHERE co.id = :uid" +
                ") ORDER BY p.dataPost DESC", Post.class)
                .setParameter("uid", usuarioId)
                .getResultList();
    }
}