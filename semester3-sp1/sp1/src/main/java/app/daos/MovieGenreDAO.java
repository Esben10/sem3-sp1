package app.daos;

import app.config.HibernateConfig;
import app.entities.MovieGenre;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class MovieGenreDAO {
    private final EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();

    public void save(MovieGenre movieGenre) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(movieGenre);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}


