package app.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "genre")
public class Genre {

    @Id
    private Integer id; // TMDb genre ID

    private String name;

    public Genre(Integer id, String name) {
        this.id = id;
        this.name = name;
    }
}
