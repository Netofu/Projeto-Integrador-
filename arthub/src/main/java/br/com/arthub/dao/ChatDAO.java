package br.com.arthub.dao;

import br.com.arthub.model.Chat;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class ChatDAO extends GenericDAO<Chat, Long> {

    @Override
    protected Class<Chat> getEntityClass() { return Chat.class; }

    public Chat buscarPorPar(Long artistaId, Long consumidorId) {
        List<Chat> resultado = em.createQuery(
                "SELECT c FROM Chat c WHERE c.artista.id = :a AND c.consumidor.id = :c",
                Chat.class)
                .setParameter("a", artistaId)
                .setParameter("c", consumidorId)
                .setMaxResults(1)
                .getResultList();
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public List<Chat> listarAtivosPorArtista(Long artistaId) {
        return em.createQuery(
                "SELECT c FROM Chat c WHERE c.artista.id = :id AND c.ativo = true " +
                "ORDER BY c.dataCriacao DESC", Chat.class)
                .setParameter("id", artistaId)
                .getResultList();
    }

    public List<Chat> listarAtivosPorConsumidor(Long consumidorId) {
        return em.createQuery(
                "SELECT c FROM Chat c WHERE c.consumidor.id = :id AND c.ativo = true " +
                "ORDER BY c.dataCriacao DESC", Chat.class)
                .setParameter("id", consumidorId)
                .getResultList();
    }
}