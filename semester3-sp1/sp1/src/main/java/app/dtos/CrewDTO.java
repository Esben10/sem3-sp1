package app.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CrewDTO {
    private Long id;            // Crew member ID
    private String name;        // Name of crew member
    private String job;         // Job title, e.g., Director, Producer
    private String department;  // Department, e.g., Directing, Production
    private String profilePath; // Optional profile image path
}