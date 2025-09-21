package app.services;
import app.dtos.MovieDTO;
import app.entities.Movie;

import java.time.LocalDate;

public class MovieMapper {

   /* public static Movie toEntity(MovieDTO movieDTO){
        Movie movie = new Movie();
        movie.setTmdbId((long)movieDTO.getId());
        movie.setTitle(movieDTO.getTitle());
        movie.setOverview(movieDTO.getOverview());
        movie.setReleaseDate(LocalDate.parse(movieDTO.getReleaseDate()));
        movie.setPopularity(movieDTO.getPopularity());
        return movie;
    }

    public static MovieDTO toDTO(Movie movie){
        MovieDTO movieDTO = new MovieDTO();
        movieDTO.setId(movie.getTmdbId().intValue());
        movieDTO.setTitle(movie.getTitle());
        movieDTO.setOverview(movie.getOverview());
        movieDTO.setReleaseDate(movie.getReleaseDate().toString());
        movieDTO.setPopularity(movie.getPopularity());
        return movieDTO;
    }*/
}

