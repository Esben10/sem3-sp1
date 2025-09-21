package app.dtos;

import java.util.List;
import lombok.Data;
@Data
public class MovieCreditsResponse {

    private Long id;                  // movie ID
    private List<CastDTO> cast;       // list of actors
    private List<CrewDTO> crew;       // list of crew members


}
