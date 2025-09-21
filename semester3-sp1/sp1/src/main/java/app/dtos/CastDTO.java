package app.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CastDTO {
    private Long id;            // Actor ID
    private String name;        // Actor name
    private String character;   // Character played
    private Integer order;      // Billing order
    private String profilePath; // Maps TMDb's profile_path
}
