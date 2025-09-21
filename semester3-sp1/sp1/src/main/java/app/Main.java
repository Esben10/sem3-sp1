package app;

import app.config.HibernateConfig;
import app.daos.MovieDAO;
import app.dtos.MovieDTO;
import app.entities.Movie;
import app.services.MovieService;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the movie site!");

        MovieService service = new MovieService();



        //service.saveAllMovies();
        //service.saveTopPeopleForAllMovies(5,5);

        //List<String> allMovieTitles = service.getAllMovieTitles();
        //System.out.println("All movie titles: " + allMovieTitles);

        //List<String> showTop10 = service.getBestRatedMoviesTitles();
        //System.out.println("The 10 best rated movies: " + showTop10);

        //List<String> showBottom10 = service.getWorstRatedMoviesTitles();
        //System.out.println("The 10 worst rated movies: " + showBottom10);

        System.out.println(service.getMoviePeopleByMovieID(1));
        System.out.println(service.fetchMovieCredits(1154956));





        //List<MovieDTO> movies = service.fetchAllMovies();
        //System.out.println("Amount of danish movies in the last five years: " + movies.size());

        //EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
        //MovieDAO movieDAO = new MovieDAO(emf);
        //List<Movie> getAllMovies = movieDAO.getAllMovies();
        // System.out.println("Movie: " + getAllMovies);

        //service.updateMovieTitle("ad",1);

        //service.updateReleaseDate(LocalDate.parse("2025-09-09"),1);

    }
}
