package br.com.arthub.dao;

import br.com.arthub.model.Mensagem;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class MensagemDAO extends GenericDAO<Mensagem, Long> {

    @Override
    protected Class<Mensagem> getEntityClass() { return Mensagem.class; }

    public List<Mensagem> listarPorChat(Long chatId) {
        return em.createQuery(
                "SELECT m FROM Mensagem m WHERE m.chat.id = :id ORDER BY m.dataEnvio ASC",
                Mensagem.class)
                .setParameter("id", chatId)
                .getResultList();
    }

    public List<Mensagem> listarNaoVisualizadas(Long chatId) {
        return em.createQuery(
                "SELECT m FROM Mensagem m WHERE m.chat.id = :id AND m.visualizada = false",
                Mensagem.class)
                .setParameter("id", chatId)
                .getResultList();
    }

    public int marcarComoVisualizadas(Long chatId, Long usuarioId) {
        return em.createQuery(
                "UPDATE Mensagem m SET m.visualizada = true " +
                "WHERE m.chat.id = :chatId AND m.remetente.id <> :usuarioId AND m.visualizada = false")
                .setParameter("chatId", chatId)
                .setParameter("usuarioId", usuarioId)
                .executeUpdate();
    }
}