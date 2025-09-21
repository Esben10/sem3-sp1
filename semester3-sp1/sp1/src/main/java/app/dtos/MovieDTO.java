package app.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieDTO {
    private boolean adult;
    private String backdropPath;
    private List<Integer> genreIds;
    private int id;
    private List<GenreDTO> genres;
    private String originalLanguage;
    private String originalTitle;
    private String overview;
    private double popularity;
    private String posterPath;
    private String releaseDate; //muligvis ændre til localDate
    private String title;
    private boolean video;
    private double voteAverage;
    private int voteCount;
}
