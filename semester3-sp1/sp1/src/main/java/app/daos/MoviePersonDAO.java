package app.daos;

import app.config.HibernateConfig;
import app.entities.MoviePerson;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class MoviePersonDAO {

    private EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();

    public MoviePersonDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void save(MoviePerson moviePerson) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(moviePerson);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }


    public List<MoviePerson> getMoviePeopleByMovieID(Integer movieID) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<MoviePerson> query = em.createQuery(
                    "SELECT mp FROM MoviePerson mp WHERE mp.movie.id = :movieId",
                    MoviePerson.class
            );
            query.setParameter("movieId", movieID);
            return query.getResultList();
        } finally {
            em.close();
        }
    }


    public List<MoviePerson> getMoviesByPersonID(Integer personID) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<MoviePerson> query = em.createQuery(
                    "SELECT mp FROM MoviePerson mp WHERE mp.person.id = :personId",
                    MoviePerson.class
            );
            query.setParameter("personId", personID);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}

