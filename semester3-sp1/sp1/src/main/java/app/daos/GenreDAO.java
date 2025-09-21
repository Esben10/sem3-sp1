package app.daos;

import app.config.HibernateConfig;
import app.entities.Genre;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class GenreDAO {
    private final EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();

    public void saveGenre(Genre genre) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(genre);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Genre findById(Integer id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Genre.class, id);
        } finally {
            em.close();
        }
    }
}

