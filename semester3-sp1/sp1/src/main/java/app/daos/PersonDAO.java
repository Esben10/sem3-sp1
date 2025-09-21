package app.daos;

import app.config.HibernateConfig;
import app.entities.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

public class PersonDAO {

    private final EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();


    public void savePerson(Person person) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(person);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }


    public Person findByTmdbId(Long tmdbId) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Person> query = em.createQuery(
                    "SELECT p FROM Person p WHERE p.tmdbId = :tmdbId",
                    Person.class
            );
            query.setParameter("tmdbId", tmdbId);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }
}
