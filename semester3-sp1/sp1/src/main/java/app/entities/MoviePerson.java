package app.entities;

import app.dtos.CastDTO;
import app.dtos.CrewDTO;
import app.entities.Movie;
import app.entities.Person;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "movie_person")
public class MoviePerson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    @ManyToOne
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;

    private String role;       // "Actor" or "Director"
    private String character;  // only for actors

    @Column(name = "actor_order")
    private Integer order;     // only for actors

    // Convenience constructor for actors
    public MoviePerson(Movie movie, Person person, CastDTO cast) {
        this.movie = movie;
        this.person = person;
        this.role = "Actor";
        this.character = cast.getCharacter();
        this.order = cast.getOrder();
    }

    // Convenience constructor for crew
    public MoviePerson(Movie movie, Person person, CrewDTO crew) {
        this.movie = movie;
        this.person = person;
        this.role = crew.getJob();
    }
}
