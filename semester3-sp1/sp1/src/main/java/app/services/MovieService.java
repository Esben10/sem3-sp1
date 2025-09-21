package app.services;

import app.config.HibernateConfig;
import app.daos.*;
import app.dtos.*;
import app.entities.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import jakarta.persistence.EntityManagerFactory;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MovieService {

    EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
    private final MovieDAO movieDAO = new MovieDAO(emf);
    private final MoviePersonDAO moviePersonDAO = new MoviePersonDAO(emf);
    GenreDAO genreDAO = new GenreDAO();
    MovieGenreDAO movieGenreDAO = new MovieGenreDAO();

    String apiKey = System.getenv("api_key");


    public DiscoverMovieResponse fetchDiscoverPage(int page) {

        DiscoverMovieResponse discoverMovieResponse = null;

        ObjectMapper objectMapper = new ObjectMapper()
                .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);

        HttpClient httpClient = HttpClient.newHttpClient();

        try {

            //create a request, with api_key and filters(DK origin, da language, date window)
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(
                            "https://api.themoviedb.org/3/discover/movie" +
                                    "?api_key=" + apiKey +
                                    "&include_adult=false" +
                                    "&include_video=false" +
                                    "&language=da-DK" +
                                    "&primary_release_date.gte=2020-09-15" +
                                    "&primary_release_date.lte=2025-09-15" +
                                    "&sort_by=popularity.desc" +
                                    "&with_origin_country=DK" +
                                    "&with_original_language=da" +
                                    "&page=" + page
                    ))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            //check if request went well
            if (response.statusCode()==200){
                String json = response.body();
                discoverMovieResponse = objectMapper.readValue(json, DiscoverMovieResponse.class);
            } else {
                System.out.println("Fejl ved indlæsning af API");
                System.out.println("Fejl: " + response);
            }


        } catch (Exception e) {
            e.printStackTrace();

        }
        return discoverMovieResponse;
    }

    /*Fetch ALL movies across ALL pages and return them as one flat list of MovieDTO.
    Uses page 1 to read totalPages, then loops from 2 and appends results.*/
    public List<MovieDTO> fetchAllMovies(){

        DiscoverMovieResponse firstPage = fetchDiscoverPage(1);
        int pages = firstPage.getTotalPages();

        List<MovieDTO> movies = new ArrayList<>();
        if (firstPage.getResults() != null)
            movies.addAll(firstPage.getResults());

        for (int p = 2; p<= pages; p++){
            DiscoverMovieResponse pageResponse = fetchDiscoverPage(p);
            if (pageResponse.getResults() == null || pageResponse.getResults().isEmpty()) break;
            movies.addAll(pageResponse.getResults());
            }
        return movies;
    }


    public void saveAllMovies() {
        // fetch all movies across all pages
        List<MovieDTO> movieDTOS = fetchAllMovies();

        // convert each MovieDTO to Movie entity and save
        for (MovieDTO movieDTO : movieDTOS) {
            Movie movie = new Movie(movieDTO);
            movieDAO.saveMovie(movie);

        }
    }


    //public void updateMovieTitle(String newTitle, Integer id) {
       // Movie movieToUpdate = movieDAO.findMovieById(id);
     //   movieToUpdate.setTitle(newTitle);
     //   movieDAO.updateMovie(movieToUpdate);
   // }

    public void updateReleaseDate(LocalDate newReleaseDate, Integer id) {
        Movie movieToUpdate = movieDAO.findMovieById(id);
        movieToUpdate.setReleaseDate(newReleaseDate);
        movieDAO.updateMovie(movieToUpdate);
    }

    public List<String> getBestRatedMoviesTitles(){
        List<Movie> bestRatedMovies = movieDAO.getBestRatedMovies();

        return bestRatedMovies.stream()
                .map(Movie::getTitle)
                .collect(Collectors.toList());

    }

    public List<String> getWorstRatedMoviesTitles(){
        List<Movie> worstRatedMovies = movieDAO.getWorstRatedMovies();

        return worstRatedMovies.stream()
                .map(Movie::getTitle)
                .collect(Collectors.toList());

    }

    public List<String> getAllMovieTitles(){
        List<Movie> allMovies = movieDAO.getAllMovies();

        return allMovies.stream()
                .map(Movie::getTitle)
                .collect(Collectors.toList());

    }


    public MovieCreditsResponse fetchMovieCredits(long movieId) {

        ObjectMapper objectMapper = new ObjectMapper()
                .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);

        HttpClient httpClient = HttpClient.newHttpClient();

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(
                            "https://api.themoviedb.org/3/movie/" + movieId +
                                    "/credits?api_key=" + apiKey +
                                    "&language=da-DK"
                    ))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return objectMapper.readValue(response.body(), MovieCreditsResponse.class);
            } else {
                System.err.println("Failed to fetch credits for movie " + movieId +
                        " status: " + response.statusCode());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<String> getDirectors(long movieId) {
        MovieCreditsResponse credits = fetchMovieCredits(movieId);
        if (credits == null) return List.of();
        return credits.getCrew().stream()
                .filter(c -> "Director".equalsIgnoreCase(c.getJob()))
                .map(CrewDTO::getName)
                .toList();
    }


    public List<MoviePerson> getMoviePeopleByMovieID(Integer movieID) {

        return moviePersonDAO.getMoviePeopleByMovieID(movieID);

    }



    public void saveTopPeopleForAllMovies(int maxCast, int maxCrew) {
        PersonDAO personDAO = new PersonDAO();
        MoviePersonDAO moviePersonDAO = new MoviePersonDAO(emf);
        List<Movie> allMovies = movieDAO.getAllMovies(); // make sure this returns all movies

        for (Movie movie : allMovies) {
            MovieCreditsResponse credits = fetchMovieCredits(movie.getTmdbId());
            if (credits == null) continue;

            // Save crew members (limit if needed)
            List<CrewDTO> crewList = credits.getCrew();
            int crewCount = Math.min(maxCrew, crewList.size());
            for (int i = 0; i < crewCount; i++) {
                CrewDTO crew = crewList.get(i);
                if (crew.getName() == null) continue; // skip null names

                // Check if person exists
                Person person = personDAO.findByTmdbId(crew.getId());
                if (person == null) {
                    person = new Person(crew); // constructor from DTO
                    personDAO.savePerson(person);
                }

                MoviePerson mp = new MoviePerson(movie, person, crew);
                try {
                    moviePersonDAO.save(mp);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            // Save cast members (limit if needed)
            List<CastDTO> castList = credits.getCast();
            int castCount = Math.min(maxCast, castList.size());
            for (int i = 0; i < castCount; i++) {
                CastDTO cast = castList.get(i);
                if (cast.getName() == null) continue; // skip null names

                Person person = personDAO.findByTmdbId(cast.getId());
                if (person == null) {
                    person = new Person(cast); // constructor from DTO
                    personDAO.savePerson(person);
                }

                MoviePerson mp = new MoviePerson(movie, person, cast);
                try {
                    moviePersonDAO.save(mp);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }








}

