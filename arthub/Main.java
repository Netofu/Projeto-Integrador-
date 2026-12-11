package br.com.arthub;

import br.com.arthub.dao.UsuarioDAO;
import br.com.arthub.model.Usuario;
import br.com.arthub.util.JPAUtil;
import jakarta.persistence.EntityManager;

public class Main {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            UsuarioDAO dao = new UsuarioDAO();

            // ⚠️ DAOs usam @PersistenceContext, que só funciona em container EJB.
            // Para testar fora do container, use o EntityManager manualmente:
            em.getTransaction().begin();
            Usuario u = em.createQuery("SELECT u FROM Usuario u", Usuario.class)
                    .setMaxResults(1)
                    .getResultList()
                    .stream().findFirst().orElse(null);
            em.getTransaction().commit();

            System.out.println(u != null ? "OK: " + u.getNome() : "Nenhum usuário cadastrado.");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
            JPAUtil.close();
        }
    }
}
