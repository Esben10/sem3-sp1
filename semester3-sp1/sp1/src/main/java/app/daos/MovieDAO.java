package app.daos;

import app.entities.Movie;
import app.entities.MoviePerson;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

public class MovieDAO {

    private EntityManagerFactory emf;

    public MovieDAO(EntityManagerFactory emf){
        this.emf = emf;
    }


    public Movie saveMovie(Movie movie){
        try(EntityManager em = emf.createEntityManager()){
            em.getTransaction().begin();
            em.persist(movie);
            em.getTransaction().commit();
            return movie;
        }
    }

    public Movie findMovieById(Integer id){
        try (EntityManager em = emf.createEntityManager()) {
            Movie movie = em.find(Movie.class, id);
            return movie;
        }
    }


    /*public void saveAllMovies(List<Movie> movies){
        try(EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            for (Movie movie : movies){
                em.persist(movie);
            }
            em.getTransaction().commit();
        } catch (Exception e){
            e.printStackTrace();
        }
    }*/

    public List<Movie> getAllMovies(){
        try(EntityManager em = emf.createEntityManager()){
            TypedQuery<Movie> query = em.createQuery("SELECT m FROM Movie m", Movie.class);
            return query.getResultList();
        }
    }

    public Movie updateMovie(Movie movie) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            Movie updatedMovie = em.merge(movie);
            em.getTransaction().commit();
            return updatedMovie;
        }
    }

    public Boolean deleteMovie(Integer id) {
        try(EntityManager em = emf.createEntityManager()){
            Movie movieToDelete = em.find(Movie.class, id);
            if (movieToDelete != null){
                em.getTransaction().begin();
                em.remove(movieToDelete);
                em.getTransaction().commit();
                return true;
            }
        } catch (PersistenceException e){
            return false;
        }
        return false;
    }

    public List<Movie> getBestRatedMovies(){
        try(EntityManager em = emf.createEntityManager()) {
            TypedQuery<Movie> query = em.createQuery("SELECT m FROM Movie m ORDER BY m.popularity DESC", Movie.class);
            query.setMaxResults(10);
            return query.getResultList();
        }
    }

    public List<Movie> getWorstRatedMovies(){
        try(EntityManager em = emf.createEntityManager()) {
            TypedQuery<Movie> query = em.createQuery("SELECT m FROM Movie m ORDER BY m.popularity ASC", Movie.class);
            query.setMaxResults(10);
            return query.getResultList();
        }
    }




}

