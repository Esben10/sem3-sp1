package app.entities;

import app.dtos.CastDTO;
import app.dtos.CrewDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "person")
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private Long tmdbId;

    private String name;
    private String profilePath;

    // Convenience constructors
    public Person(CastDTO cast) {
        this.tmdbId = cast.getId();
        this.name = cast.getName();
        this.profilePath = cast.getProfilePath();
    }

    public Person(CrewDTO crew) {
        this.tmdbId = crew.getId();
        this.name = crew.getName();
        this.profilePath = crew.getProfilePath();
    }
}
