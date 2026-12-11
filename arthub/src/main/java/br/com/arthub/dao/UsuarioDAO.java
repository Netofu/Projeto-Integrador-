package br.com.arthub.dao;

import br.com.arthub.model.Usuario;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class UsuarioDAO extends GenericDAO<Usuario, Long> {

    @Override
    protected Class<Usuario> getEntityClass() { return Usuario.class; }

    public Usuario buscarPorEmail(String email) {
        List<Usuario> resultado = em.createQuery(
                "SELECT u FROM Usuario u WHERE u.email = :email", Usuario.class)
                .setParameter("email", email)
                .setMaxResults(1)
                .getResultList();
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public List<Usuario> listarAtivos() {
        return em.createQuery(
                "SELECT u FROM Usuario u WHERE u.ativo = true ORDER BY u.nome", Usuario.class)
                .getResultList();
    }

    public boolean emailJaCadastrado(String email) {
        Long count = em.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.email = :email", Long.class)
                .setParameter("email", email)
                .getSingleResult();
        return count > 0;
    }
}