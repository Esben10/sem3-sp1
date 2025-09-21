package app.entities;

import app.dtos.MovieDTO;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString

public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "tmdb_id", nullable = false, unique = true)
    private Long tmdbId;
    private String title;
    @Column(columnDefinition = "TEXT")
    private String overview;
    @Column(name = "release_date")
    private LocalDate releaseDate;
    private double popularity;

    public Movie(MovieDTO movieDTO) {
        this.tmdbId = (long)movieDTO.getId();
        this.title = movieDTO.getTitle();
        this.overview = movieDTO.getOverview();
        this.releaseDate = (LocalDate.parse(movieDTO.getReleaseDate()));
        this.popularity = movieDTO.getPopularity();

    }
}
